import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { useAuth } from "./security/AuthContext";


export default function LoginComponent() {
  const [username, setUsername] = useState("deepak");
  const [password, setPassword] = useState("palla");
  // const [showSuccessMessage, setShowSuccessMessage] = useState(false);
  const [showErrorMessage, setShowErrorMessage] = useState(false);

  const navigate = useNavigate();

  const authContext=useAuth();

  function handleUsernameChange(event) {
    setUsername(event.target.value);
  }

  function handlePasswordChange(event) {
    setPassword(event.target.value);
  }

  async function handleSubmit() {
    if (await authContext.login(username,password)) {
      // authContext.setAuthenticated(true)
      // console.log("Success");
      // setShowSuccessMessage(true);
      // setShowErrorMessage(false);
      navigate(`/welcome/${username}`);
    } else {
      // authContext.setAuthenticated(false)
      // console.log("Failed");
      setShowErrorMessage(true);
      // setShowSuccessMessage(false);
    }
  }

  return (
    <>
      <div className="Login">
        <h1>Time to Login!</h1>
        {/* {showSuccessMessage && (
          <div className="successMessage">Authenticated Successfully</div>
        )} */}
        {showErrorMessage && (
          <div className="errorMessage">
            Authentication Failed. Please check your credentials
          </div>
        )}

        <div className="LoginForm">
          <div>
            <label>User Name</label>
            <input
              type="text"
              name="username"
              value={username}
              onChange={handleUsernameChange}
            />
          </div>
          <div>
            <label>Password</label>
            <input
              type="password"
              name="password"
              value={password}
              onChange={handlePasswordChange}
            />
          </div>
          <div>
            <button type="button" name="login" onClick={handleSubmit}>
              Login
            </button>
          </div>
        </div>
      </div>
    </>
  );
}