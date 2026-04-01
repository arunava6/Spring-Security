import './App.css'
import { Navigate, Route, Routes } from 'react-router-dom'
import Register from './Pages/Register'
import Login from './Pages/Login'
import OAuthSuccess from './Pages/OAuthSuccess'
import Home from './Pages/Home'

function App() {

  const ProtectedRoute = ({ children }) => {
    const token = sessionStorage.getItem("jwtToken")
    if (!token) {
      return <Navigate to="/login" />
    }
    return children
  }

  return (
    <>
      <Routes>
        <Route path='/register' element={<Register />} />
        <Route path='/login' element={<Login />} />
        <Route path="/oauth-success" element={<OAuthSuccess />} />

        <Route path='/' element={
          <ProtectedRoute>
            <Home />
          </ProtectedRoute>
        } />
        
      </Routes>
    </>
  )
}

export default App
