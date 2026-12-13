import styles from "./Login.module.css"
import { useState } from "react";
import { useNavigate } from "react-router-dom";

function Login(){

    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [message, setMessage] = useState("");

    async function handleLogin(event){

        event.preventDefault();

        try{

            const response = await fetch("http://localhost:8080/api/users/login", {
               method: "POST",
               headers: {
                   "Content-Type": "application/json"
               },
               credentials: "include",
               body: JSON.stringify({
                    email: email,
                    password: password
                })
            });

            if(response.ok){
                navigate("/dashboard");
            }
            else{
                const data = await response.json();
                setMessage(data.detail);
            }

        }
        catch(error){
            setMessage("Could not connect to the server.");
        }
    }

    const navigate = useNavigate();

    return(
        <div className="main">
            <div className={styles.login}>
                <h2>Login</h2>

                <form onSubmit={handleLogin}>
                    <input type="email" placeholder="email" value={email} onChange={(event) => setEmail(event.target.value)} required/>
                    <input type="password" placeholder="password" value={password} onChange={(event) => setPassword(event.target.value)} required/>
                    { message !== "" ? <p className={styles.message}>{message}</p> : null }
                    <button type="submit">Login</button>
                </form>

                <p>
                    Don't have an account? <a href="/register">Register</a>
                </p>
            </div>
        </div>
    )
}

export default Login;