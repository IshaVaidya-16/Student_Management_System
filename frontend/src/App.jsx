
import { useEffect, useState } from 'react'
import './App.css'
import StudentTable from './StudentTable'
import AddStudent from './AddStudent'

function App() {
  const [studentCount, setStudentCount] = useState(0)
  const [departmentCount, setDepartmentCount] = useState(0)
  const [courseCount, setCourseCount] = useState(0)
  const [activeMenu, setActiveMenu] = useState('Dashboard')

  // Department listing states
  const [departments, setDepartments] = useState([])
  const [departmentLoading, setDepartmentLoading] = useState(true)
  const [departmentError, setDepartmentError] = useState('')

  // Course listing states
  const [courses, setCourses] = useState([])
  const [courseLoading, setCourseLoading] = useState(true)
  const [courseError, setCourseError] = useState('')

  // Fetch dashboard statistics
  const fetchDashboardStats = async () => {
    try {
      const [studentsRes, departmentsRes, coursesRes] =
        await Promise.all([
          fetch('http://localhost:8080/students'),
          fetch('http://localhost:8080/departments'),
          fetch('http://localhost:8080/courses')
        ])

      if (!studentsRes.ok || !departmentsRes.ok || !coursesRes.ok) {
        throw new Error('Failed to load statistics')
      }

      const students = await studentsRes.json()
      const departments = await departmentsRes.json()
      const courses = await coursesRes.json()

      setStudentCount(students.length)
      setDepartmentCount(departments.length)
      setCourseCount(courses.length)

    } catch (error) {
      console.error(error.message)
    }
  }

  // Fetch department records
  const fetchDepartments = async () => {
    try {
      setDepartmentLoading(true)
      setDepartmentError('')

      const response = await fetch(
        'http://localhost:8080/departments'
      )

      if (!response.ok) {
        throw new Error('Failed to load departments')
      }

      const data = await response.json()
      setDepartments(data)

    } catch (error) {
      setDepartmentError(error.message)
    } finally {
      setDepartmentLoading(false)
    }
  }

  // Fetch course records
  const fetchCourses = async () => {
    try {
      setCourseLoading(true)
      setCourseError('')

      const response = await fetch(
        'http://localhost:8080/courses'
      )

      if (!response.ok) {
        throw new Error('Failed to load courses')
      }

      const data = await response.json()
      setCourses(data)

    } catch (error) {
      setCourseError(error.message)
    } finally {
      setCourseLoading(false)
    }
  }

  // Load dashboard statistics
  useEffect(() => {
    fetchDashboardStats()
  }, [])

  // Load departments
  useEffect(() => {
    fetchDepartments()
  }, [])

  // Load courses
  useEffect(() => {
    fetchCourses()
  }, [])

  // Sidebar navigation
  const handleNavigation = (menu) => {
    setActiveMenu(menu)

    if (menu === 'Dashboard') {
      window.scrollTo({
        top: 0,
        behavior: 'smooth'
      })
    } else {
      const section = document.getElementById(menu.toLowerCase())

      section?.scrollIntoView({
        behavior: 'smooth',
        block: 'start'
      })
    }
  }

  return (
    <div className="app-container">

      <aside className="sidebar">
        <h2>SMS</h2>

        <nav>
          {['Dashboard', 'Students', 'Departments', 'Courses'].map(menu => (
            <p
              key={menu}
              className={activeMenu === menu ? 'active-menu' : ''}
              onClick={() => handleNavigation(menu)}
            >
              {menu}
            </p>
          ))}
        </nav>
      </aside>

      <main className="main-content">

        <header className="top-header">
          <h2>Student Management System</h2>
        </header>

        <section className="dashboard" id="dashboard">

          <h1>Dashboard</h1>

          {/* Dashboard Statistics */}
          <div className="stats-container">

            <div className="stat-card">
              <h3>Total Students</h3>
              <p>{studentCount}</p>
            </div>

            <div className="stat-card">
              <h3>Departments</h3>
              <p>{departmentCount}</p>
            </div>

            <div className="stat-card">
              <h3>Courses</h3>
              <p>{courseCount}</p>
            </div>

          </div>

          {/* Department Section */}
          <div id="departments">

            <AddStudent onStudentAdded={fetchDashboardStats} />

            <div className="department-section">

              <h2>Department List</h2>

              {departmentLoading && (
                <p>Loading departments...</p>
              )}

              {departmentError && (
                <p>{departmentError}</p>
              )}

              {!departmentLoading && !departmentError && (

                <table>
                  <thead>
                    <tr>
                      <th>ID</th>
                      <th>Department Name</th>
                      <th>Description</th>
                    </tr>
                  </thead>

                  <tbody>
                    {departments.map(department => (
                      <tr key={department.id}>
                        <td>{department.id}</td>
                        <td>{department.deptName}</td>
                        <td>{department.description}</td>
                      </tr>
                    ))}
                  </tbody>
                </table>

              )}

            </div>

          </div>

          {/* Student Section */}
          <div id="students">
            <StudentTable />
          </div>

          {/* Course Section */}
          <div id="courses" className="course-section">

            <h2>Course List</h2>

            {courseLoading && (
              <p>Loading courses...</p>
            )}

            {courseError && (
              <p>{courseError}</p>
            )}

            {!courseLoading && !courseError && (

              <table>
                <thead>
                  <tr>
                    <th>ID</th>
                    <th>Course Name</th>
                    <th>Duration</th>
                    <th>Fees</th>
                  </tr>
                </thead>

                <tbody>
                  {courses.map(course => (
                    <tr key={course.id}>
                      <td>{course.id}</td>
                      <td>{course.courseName}</td>
                      <td>{course.duration}</td>
                      <td>{course.fees}</td>
                    </tr>
                  ))}
                </tbody>
              </table>

            )}

          </div>

        </section>

      </main>

    </div>
  )
}

export default App
