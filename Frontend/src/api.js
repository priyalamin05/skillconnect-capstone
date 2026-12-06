import axios from 'axios'
export const authApi = axios.create({ baseURL: 'http://localhost:8083/api/auth' })
export const courseApi = axios.create({ baseURL: 'http://localhost:8081/api/courses' })
export const enrollmentApi = axios.create({ baseURL: 'http://localhost:8082/api/enrollments' })
export const errorMessage = (e) => e?.response?.data?.message || e?.response?.data || 'Something went wrong. Please try again.'
