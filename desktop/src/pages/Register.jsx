import styles from "./Register.module.css"
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Link } from "react-router-dom";


function Register(){

    const [username, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");
    const [message, setMessage] = useState("");

    async function handleRegister(event){

        event.preventDefault();

        if(password != confirmPassword){
            setMessage("Passwords do not match.");
            return;
        }

        try{
            const response = await fetch("http://localhost:8080/api/users/register", {
               method: "POST",
               headers:{
                   "Content-Type": "application/json"
               },
                body: JSON.stringify({
                    username: username,
                    email: email,
                    password: password
                })
            });

            if(response.ok){
                navigate("/login");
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
            <div className={styles.register}>
                <h2>Register</h2>

                <form onSubmit={handleRegister}>
                    <input type="text" placeholder="Username" value={username} onChange={(event) => setUsername(event.target.value)} />
                    <input type="email" placeholder="Email" value={email} onChange={(event) => setEmail(event.target.value)} />
                    <input type="password" placeholder="Password" value={password} onChange={(event) => setPassword(event.target.value)} />
                    <input type="password" placeholder="Confirm Password" value={confirmPassword} onChange={(event) => setConfirmPassword(event.target.value)} />
                    { message !== "" ? <p className={styles.message}>{message}</p> : null }
                    <button type="submit">Register</button>
                </form>

                <p>
                    Already have an account? <a href="/login">Login</a>
                </p>
            </div>
        </div>
    )
}

export default Register;