import { Link, useNavigate, } from "react-router-dom";
import {useAuth } from "./security/AuthContext";
import { useEffect } from "react";

export default function HeaderComponent() {

     const navigate=useNavigate()

    //using central state value
    // const authContext=useContext(AuthContext)  // instead of this
    const authContext =useAuth()
    const isAuthenticated = authContext.isAuthenticated
    // console.log(authContext);
    const username=authContext.username

    function logout(){
        useEffect(()=>{
           setTimeout(()=>authContext.logout())
        },3000)
        navigate('/logout')
    }


  return (
    <>
            <header className="border-bottom border-light border-5 mb-5 p-2">
            <div className="container">
                <div className="row">
                    <nav className="navbar navbar-expand-lg">
                        <a className="navbar-brand ms-2 fs-2 fw-bold text-black" href="/">TaskiFy</a>
                        <div className="collapse navbar-collapse">
                            <ul className="navbar-nav">
                                <li className="nav-item fs-5">
                                     { isAuthenticated && <Link className="nav-link" to={`/welcome/${username}`}>Home</Link> }
                                </li>
                                <li className="nav-item fs-5">
                                    {isAuthenticated && <Link className="nav-link" to="/todos">Todos</Link> }
                                </li>
                            </ul>
                        </div>
                        <ul className="navbar-nav">
                            <li className="nav-item fs-5">
                                {!isAuthenticated &&  <Link className="nav-link" to="/login">Login</Link>}
                            </li>
                            <li className="nav-item fs-5">
                                {isAuthenticated && <Link className="nav-link" to="/logout" onClick={logout}>Logout</Link>}
                            </li>
                        </ul>
                    </nav>
                </div>
            </div>
        </header>
    </>
  );
}