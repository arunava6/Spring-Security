import React, { useContext, useState } from 'react'
import '../Styles/Login.css'
import { appContext } from '../Context/AppContext'
import { useNavigate } from 'react-router-dom'
import {login} from "../Services/AuthService.js";

const Login = () => {

    const { authFunc } = useContext(appContext);
    const navigate=useNavigate()
    const [formData, setFormData] = useState({
        email: '',
        password: ''
    })

    const handleChange = (e) => {
        setFormData({
            ...formData,
            [e.target.name]: e.target.value
        })
    }

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            let response = await login(formData)
            if (response.status === 200) {
                sessionStorage.setItem("jwtToken", response.data.token)
                authFunc(response.data.token)
                alert("logged in successful")
                navigate("/")
            } else {
                alert("error in login")
            }
        } catch (error) {
            alert("Server Error")
        }
    }

    return (
        <div className="login-container">
            <h2>Login</h2>

            <form onSubmit={handleSubmit} className="login-form">

                <input
                    type="email"
                    name="email"
                    placeholder="Enter Email"
                    value={formData.email}
                    onChange={handleChange}
                    required
                />

                <input
                    type="password"
                    name="password"
                    placeholder="Enter Password"
                    value={formData.password}
                    onChange={handleChange}
                    required
                />

                <button type="submit">Login</button>

            </form>

            {/* Google OAuth */}
            <a href="http://localhost:8080/oauth2/authorization/google">
                <button className="google-btn">
                    Login with Google
                </button>
            </a>
        </div>
    )
}

export default Login