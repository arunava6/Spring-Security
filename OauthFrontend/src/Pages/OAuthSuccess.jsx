import { useEffect } from "react";
import { useNavigate } from "react-router-dom";

const OAuthSuccess = () => {

  const navigate = useNavigate();

  useEffect(() => {
    const params = new URLSearchParams(window.location.search);
    const token = params.get("token");

    if (token) {
      sessionStorage.setItem("jwtToken", token);
      navigate("/");
    } else {
      navigate("/login");
    }
  }, []);

  return <h2>Logging in...</h2>;
};
export default OAuthSuccess;