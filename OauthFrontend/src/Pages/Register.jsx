import React, { useContext, useState } from 'react'
import '../Styles/Register.css'
import { signup } from '../Services/AuthService'
import { useNavigate } from 'react-router-dom'

const Register = () => {

    const navigate = useNavigate();
    const [formData, setFormData] = useState({
        name: '',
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
        e.preventDefault()
        try {
            let response = await signup(formData)
            if (response.status === 201) {
                alert("User register successfully")
                navigate("/login")
            } else {
                alert("error in register")
            }
        } catch (error) {
            alert("Server Error")
            console.log("Server error");
        }
    }


    return (
        <div className="register-container">
            <h2>Register</h2>

            <form onSubmit={handleSubmit} className="register-form">

                <input
                    type="text"
                    name="name"
                    placeholder="Enter Name"
                    value={formData.name}
                    onChange={handleChange}
                    required
                />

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

                <button type="submit">Register</button>
            </form>

            <a href="http://localhost:8080/oauth2/authorization/google">
                <button className="google-btn">
                    Continue with Google
                </button>
            </a>
        </div>
    )
}

export default Register