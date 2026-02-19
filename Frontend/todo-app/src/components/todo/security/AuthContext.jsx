import { createContext, useContext, useState } from "react";
import {
  executeBasicAuthenticationService,
  executeJwtAuthenticationService,
} from "../api/AuthenticationApiService";
import { apiClient } from "../api/ApiClient";

//1. Create a Context
const AuthContext = createContext();

// create central auth to all components
export const useAuth = () => useContext(AuthContext);

//2. Share the created context with other components
export default function AuthProvider({ children }) {
  // Put Some State in the context
  const [number, setNumber] = useState(0);

  const [isAuthenticated, setAuthenticated] = useState(false);
  //give username to central use context
  const [username, setUsername] = useState(null);

  const [token, setToken] = useState(null);

  // function login(username,password){
  //    if (username === "deepak" && password === "dummy") {
  //     setAuthenticated(true)
  //     setUsername(username)
  //     return true
  //   } else {
  //     setAuthenticated(false)
  //     setUsername(null)
  //     return false
  //   }
  // }

  // //Basic auth
  // async function login(username, password) {
  //   const baToken = "Basic " + window.btoa(username + ":" + password);

  //   try {
  //     const response = await executeBasicAuthenticationService(baToken);

  //     if (response.status == 200) {
  //       setAuthenticated(true);
  //       setUsername(username);
  //       setToken(baToken);
  //       apiClient.interceptors.request.use(
  //         (config)=>{
  //           console.log('intercepting and adding a token');
  //           config.headers.Authorization=baToken
  //           return config
  //         }
  //       )
  //       return true;
  //     } else {
  //       logout()
  //       return false;
  //     }
  //   } catch (err) {
  //      logout()
  //     return false;
  //   }
  // }

  async function login(username, password) {
    try {
      const response = await executeJwtAuthenticationService(username,password);
      if (response.status == 200) {
        const jwtToken ='Bearer '+ response.data.token
        setAuthenticated(true);
        setUsername(username);
        setToken(jwtToken);
        apiClient.interceptors.request.use((config) => {
          console.log("intercepting and adding a token");
          config.headers.Authorization = jwtToken;
          return config;
        });
        return true;
      } else {
        logout();
        return false;
      }
    } catch (err) {
      logout();
      return false;
    }
  }

  function logout() {
    setAuthenticated(false);
    setToken(null);
    setUsername(null);
  }

  const valueToShared = { isAuthenticated, login, logout, username, token };
  return (
    <>
      <AuthContext.Provider value={valueToShared}>
        {children}
      </AuthContext.Provider>
    </>
  );
}
