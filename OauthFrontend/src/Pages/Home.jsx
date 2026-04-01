import React, { useContext } from "react";
import { appContext } from "../Context/AppContext";
import { useNavigate } from "react-router-dom";

const Home = () => {

    const { authFunc } = useContext(appContext)
    const navigate = useNavigate()

    return (
        <div style={{ textAlign: "center", marginTop: "100px" }}>
            <h1>Welcome 🎉</h1>
            <p>You are successfully authenticated</p>

            <br /><br />

            <button onClick={() => {
                sessionStorage.removeItem("jwtToken");
                authFunc(null)
                navigate("/login")
            }}>
                Logout
            </button>
        </div>
    );
};

export default Home;