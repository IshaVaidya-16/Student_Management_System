
import { useEffect, useState } from 'react'

function StudentTable() {
  const [students, setStudents] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')
  const [editingStudent, setEditingStudent] = useState(null)
  const [saving, setSaving] = useState(false)

  // Search and filter states
  const [searchTerm, setSearchTerm] = useState('')
  const [selectedDept, setSelectedDept] = useState('')
  const [selectedCourse, setSelectedCourse] = useState('')

  // Pagination state
  const [currentPage, setCurrentPage] = useState(1)
  const studentsPerPage = 5

  // Fetch students from Spring Boot
  const fetchStudents = () => {
    setLoading(true)
    setError('')

    fetch('http://localhost:8080/students')
      .then((response) => {
        if (!response.ok) {
          throw new Error('Failed to fetch students')
        }
        return response.json()
      })
      .then((data) => {
        setStudents(data)
        setLoading(false)
      })
      .catch((error) => {
        setError(error.message)
        setLoading(false)
      })
  }

  // Fetch students when component loads
  useEffect(() => {
    fetchStudents()
  }, [])

  // Search and filter students
  const filteredStudents = students.filter((student) => {
    const matchesName = student.name
      .toLowerCase()
      .includes(searchTerm.toLowerCase())

    const matchesDept =
      selectedDept === '' || student.dept === selectedDept

    const matchesCourse =
      selectedCourse === '' || student.course === selectedCourse

    return matchesName && matchesDept && matchesCourse
  })

  // Pagination calculations
  const totalPages = Math.ceil(
    filteredStudents.length / studentsPerPage
  )

  const validPage = Math.min(
    currentPage,
    Math.max(totalPages, 1)
  )

  const indexOfLastStudent = validPage * studentsPerPage
  const indexOfFirstStudent = indexOfLastStudent - studentsPerPage

  const currentStudents = filteredStudents.slice(
    indexOfFirstStudent,
    indexOfLastStudent
  )

  // Edit student
  const handleEdit = (student) => {
    setEditingStudent({ ...student })
    setError('')
  }

  // Delete student
  const handleDelete = async (id) => {
    const confirmed = window.confirm(
      'Are you sure you want to delete this student?'
    )

    if (!confirmed) return

    try {
      const response = await fetch(
        `http://localhost:8080/students/${id}`,
        {
          method: 'DELETE'
        }
      )

      if (!response.ok) {
        throw new Error('Failed to delete student')
      }

      setEditingStudent(null)
      fetchStudents()

    } catch (error) {
      setError(error.message)
    }
  }

  // Handle edit form changes
  const handleChange = (e) => {
    setEditingStudent({
      ...editingStudent,
      [e.target.name]: e.target.value
    })
  }

  // Update student
  const handleUpdate = async (e) => {
    e.preventDefault()
    setError('')

    // Validate student name
    if (editingStudent.name.trim().length < 3) {
      setError('Name must contain at least 3 characters.')
      return
    }

    if (editingStudent.name.trim().length > 50) {
      setError('Name cannot exceed 50 characters.')
      return
    }

    // Validate email
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/

    if (!emailPattern.test(editingStudent.email.trim())) {
      setError('Please enter a valid email address.')
      return
    }

    if (editingStudent.email.trim().length > 100) {
      setError('Email cannot exceed 100 characters.')
      return
    }

    // Validate age
    const age = Number(editingStudent.age)

    if (!Number.isInteger(age) || age < 18 || age > 100) {
      setError('Age must be a whole number between 18 and 100.')
      return
    }

    // Validate department and course
    if (
      !editingStudent.dept.trim() ||
      !editingStudent.course.trim()
    ) {
      setError('Department and course are required.')
      return
    }

    setSaving(true)

    try {
      const response = await fetch(
        `http://localhost:8080/students/${editingStudent.id}`,
        {
          method: 'PUT',
          headers: {
            'Content-Type': 'application/json'
          },
          body: JSON.stringify({
            ...editingStudent,
            name: editingStudent.name.trim(),
            email: editingStudent.email.trim(),
            age: age
          })
        }
      )

      if (!response.ok) {
        throw new Error('Failed to update student')
      }

      setEditingStudent(null)
      fetchStudents()

    } catch (error) {
      setError(error.message)
    } finally {
      setSaving(false)
    }
  }

  return (
    <div className="student-table-container">

      <h2>Student List</h2>

      {/* Search students by name */}
      <input
        type="text"
        placeholder="Search students by name..."
        value={searchTerm}
        onChange={(e) => {
          setSearchTerm(e.target.value)
          setCurrentPage(1)
        }}
      />

      {/* Filter by department */}
      <select
        value={selectedDept}
        onChange={(e) => {
          setSelectedDept(e.target.value)
          setCurrentPage(1)
        }}
      >
        <option value="">All Departments</option>
        <option value="Computer Science">Computer Science</option>
        <option value="Mechanical">Mechanical</option>
        <option value="Civil">Civil</option>
        <option value="Electronics">Electronics</option>
      </select>

      {/* Filter by course */}
      <select
        value={selectedCourse}
        onChange={(e) => {
          setSelectedCourse(e.target.value)
          setCurrentPage(1)
        }}
      >
        <option value="">All Courses</option>
        <option value="Java Full Stack">Java Full Stack</option>
        <option value="Python Programming">Python Programming</option>
        <option value="Web Development">Web Development</option>
        <option value="Data Science">Data Science</option>
        <option value="Cloud Computing">Cloud Computing</option>
      </select>

      {/* Refresh button */}
      <button onClick={fetchStudents}>
        Refresh Students
      </button>

      {loading && (
        <div className="loading-message">
          <p>⏳ Loading students, please wait...</p>
        </div>
      )}

      {error && <p className="error-message">{error}</p>}

      {!loading && !error && (
        <>
          <table className="student-table">

            <thead>
              <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Age</th>
                <th>Department</th>
                <th>Course</th>
                <th>Action</th>
              </tr>
            </thead>

            <tbody>
              {currentStudents.map((student) => (
                <tr key={student.id}>
                  <td>{student.id}</td>
                  <td>{student.name}</td>
                  <td>{student.email}</td>
                  <td>{student.age}</td>
                  <td>{student.dept}</td>
                  <td>{student.course}</td>

                  <td>
                    <button
                      className="edit-btn"
                      onClick={() => handleEdit(student)}
                    >
                      Edit
                    </button>

                    <button
                      className="delete-btn"
                      onClick={() => handleDelete(student.id)}
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))}
            </tbody>

          </table>

          {filteredStudents.length === 0 && (
            <p>No matching students found.</p>
          )}

          {/* Pagination controls */}
          {filteredStudents.length > 0 && (
            <div className="pagination">

              <button
                onClick={() => setCurrentPage(validPage - 1)}
                disabled={validPage === 1}
              >
                Previous
              </button>

              <span>
                Page {validPage} of {totalPages}
              </span>

              <button
                onClick={() => setCurrentPage(validPage + 1)}
                disabled={validPage === totalPages}
              >
                Next
              </button>

            </div>
          )}
        </>
      )}

      {/* Edit student form */}
      {editingStudent && (
        <div className="edit-form">

          <h2>Edit Student – {editingStudent.name}</h2>

          <form onSubmit={handleUpdate}>

            <input
              name="name"
              type="text"
              value={editingStudent.name}
              onChange={handleChange}
              placeholder="Name"
              minLength="3"
              maxLength="50"
              pattern=".*\S.*"
              required
            />

            <input
              name="email"
              type="email"
              value={editingStudent.email}
              onChange={handleChange}
              placeholder="Email"
              maxLength="100"
              required
            />

            <input
              name="age"
              type="number"
              min="18"
              max="100"
              step="1"
              value={editingStudent.age}
              onChange={handleChange}
              required
            />

            <input
              name="dept"
              value={editingStudent.dept}
              onChange={handleChange}
              placeholder="Department"
              required
            />

            <input
              name="course"
              value={editingStudent.course}
              onChange={handleChange}
              placeholder="Course"
              required
            />

            <button type="submit" disabled={saving}>
              {saving ? 'Updating...' : 'Update Student'}
            </button>

            <button
              type="button"
              onClick={() => {
                setEditingStudent(null)
                setError('')
              }}
            >
              Cancel
            </button>

          </form>
        </div>
      )}

    </div>
  )
}

export default StudentTable
