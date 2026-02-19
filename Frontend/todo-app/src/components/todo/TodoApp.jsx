import { Navigate, Route, Routes } from "react-router-dom";
import "./TodoApp.css";
import LogoutComponent from "./LogoutComponent";
import HeaderComponent from "./HeaderComponent";
import ListTodosComponent from "./ListTodosComponent";
import ErrorComponent from "./ErrorComponent";
import WelcomeComponent from "./WelcomeComponent";
import LoginComponent from "./LoginComponent";
import TodoComponent from "./TodoComponent";
import { useAuth } from "./security/AuthContext";


export default function TodoApp() {
  function AuthenticatedRoute({ children }) {
    const authcontext = useAuth();
    if (authcontext.isAuthenticated) {
      return children;
    }
    return <Navigate to="/" />;
  }

  return (
    <>
      <div className="TodoApp">
        <HeaderComponent />
        <Routes>
          <Route path="/" element={<LoginComponent />} />
          <Route path="/login" element={<LoginComponent />} />

          <Route
            path="/welcome/:username"
            element={
              <AuthenticatedRoute>
                <WelcomeComponent />
              </AuthenticatedRoute>
            }
          />

          <Route
            path="/todos"
            element={
              <AuthenticatedRoute>
                <ListTodosComponent />
              </AuthenticatedRoute>
            }
          />

           <Route
            path="/todo/:id"
            element={
              <AuthenticatedRoute>
                <TodoComponent />
              </AuthenticatedRoute>
            }
          />

          <Route path="/logout" element={<LogoutComponent />} />

          <Route path="*" element={<ErrorComponent />} />
        </Routes>
      </div>
    </>
  );
}
