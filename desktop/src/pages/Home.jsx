import styles from "./Home.module.css"
import { useNavigate } from "react-router-dom";

function Home(){

    const navigate = useNavigate();

    return(
        <main className="main">
            <div className={styles.auth}>
                <h2>Get Started</h2>
                <button className={styles.loginButton} onClick={() => navigate('/login')}>Login</button>
                <button className={styles.registerButton} onClick={() => navigate('/register')}>Create an Account</button>
            </div>
        </main>
    )
}

export default Home;