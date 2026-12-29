
import { useEffect, useState } from 'react'

function AddStudent({ onStudentAdded }) {
  const [departments, setDepartments] = useState([])
  const [courses, setCourses] = useState([])

  const [formData, setFormData] = useState({
    name: '',
    email: '',
    age: '',
    dept: '',
    course: ''
  })

  const [message, setMessage] = useState('')
  const [error, setError] = useState('')
  const [submitting, setSubmitting] = useState(false)

  useEffect(() => {
    fetch('http://localhost:8080/departments')
      .then(response => {
        if (!response.ok) throw new Error('Failed to load departments')
        return response.json()
      })
      .then(data => setDepartments(data))
      .catch(error => setError(error.message))

    fetch('http://localhost:8080/courses')
      .then(response => {
        if (!response.ok) throw new Error('Failed to load courses')
        return response.json()
      })
      .then(data => setCourses(data))
      .catch(error => setError(error.message))
  }, [])

  const handleChange = (e) => {
    setFormData({
      ...formData,
      [e.target.name]: e.target.value
    })
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setMessage('')
    setError('')

    // Validate student name
    if (formData.name.trim().length < 3) {
      setError('Name must contain at least 3 characters.')
      return
    }

    // Validate email
    const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/

    if (!emailPattern.test(formData.email.trim())) {
      setError('Please enter a valid email address.')
      return
    }

    // Validate age
    const age = Number(formData.age)

    if (!Number.isInteger(age) || age < 18 || age > 100) {
      setError('Age must be a whole number between 18 and 100.')
      return
    }

    // Validate department and course
    if (!formData.dept || !formData.course) {
      setError('Please select a department and course.')
      return
    }

    setSubmitting(true)

    try {
      const response = await fetch('http://localhost:8080/students', {
        method: 'POST',
        headers: {
          'Content-Type': 'application/json'
        },
        body: JSON.stringify({
          ...formData,
          name: formData.name.trim(),
          email: formData.email.trim(),
          age: age
        })
      })

      const data = await response.json()

      if (!response.ok) {
        throw new Error(
          typeof data === 'object'
            ? Object.values(data).join(', ')
            : 'Failed to add student'
        )
      }

      setMessage('Student added successfully!')

      setFormData({
        name: '',
        email: '',
        age: '',
        dept: '',
        course: ''
      })

      onStudentAdded()

    } catch (error) {
      setError(error.message)
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <div className="add-student-container">
      <h2>Add New Student</h2>

      <form onSubmit={handleSubmit}>

        <input
          type="text"
          name="name"
          placeholder="Student Name"
          value={formData.name}
          onChange={handleChange}
          minLength="3"
          maxLength="50"
          pattern=".*\S.*"
          title="Name must contain at least 3 characters"
          required
        />

        <input
          type="email"
          name="email"
          placeholder="Email"
          maxLength="100"
          value={formData.email}
          onChange={handleChange}
          required
        />

        <input
          type="number"
          name="age"
          placeholder="Age"
          min="18"
          max="100"
          step="1"
          value={formData.age}
          onChange={handleChange}
          required
        />

        <select
          name="dept"
          value={formData.dept}
          onChange={handleChange}
          required
        >
          <option value="">Select Department</option>

          {departments.map(dept => (
            <option key={dept.id} value={dept.deptName}>
              {dept.deptName}
            </option>
          ))}
        </select>

        <select
          name="course"
          value={formData.course}
          onChange={handleChange}
          required
        >
          <option value="">Select Course</option>

          {courses.map(course => (
            <option key={course.id} value={course.courseName}>
              {course.courseName}
            </option>
          ))}
        </select>

        <button type="submit" disabled={submitting}>
          {submitting ? 'Adding Student...' : 'Add Student'}
        </button>

      </form>

      {message && <p className="success-message">{message}</p>}
      {error && <p className="error-message">{error}</p>}
    </div>
  )
}

export default AddStudent
