import { Link, useParams } from "react-router-dom";
// import axios from "axios";
import { useState } from "react";
import { retrieveHelloWorldPathVariable } from "./api/HelloWorldApiService";

export default function WelcomeComponent() {
  // const params=useParams()
  // console.log(params.username);
  const { username } = useParams();
  // console.log(username);

  const [message, setMessage] = useState(null);

  function callHelloWorldRestApi() {
     retrieveHelloWorldPathVariable()
      .then((response) => setMessage(response.data))
      .catch(() => setMessage("Something went wrong"));
  }

  return (
    <>
      <div>
        <h1>Welcome to TaskiFy</h1>
        <div className="Welcome">Welcome {username}</div>
        <div>
          {/* it loads entire page */}
          {/* Manage Your todos. <a href="/todos">Go Here</a> */}
          Manage Your todos. <Link to="/todos">Go Here</Link>
        </div>
        <div>
          <button
            className="btn btn-success m-5"
            onClick={callHelloWorldRestApi}
          >
            Hello Greet
          </button>
        </div>
        <div className="text-info">{message}</div>
      </div>
    </>
  );
}
