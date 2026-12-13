import styles from "./Dashboard.module.css"
import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";


function Dashboard(){

    const [username, setUsername] = useState("");
    const [prompts, setPrompts] = useState([]);
    const [message, setMessage] = useState("");

    const navigate = useNavigate();

    async function getUser(){

        try{
            const response = await fetch("http://localhost:8080/api/users/me", {
                credentials: "include"
            });

            if(response.ok){
                const user = await response.json();
                setUsername(user.username);
            }
            else{
                navigate("/login");
            }
        }
        catch (error) {
            setMessage("Could not connect to the server.");
        }
    }

    async function handleLogout(){

        try{
            const response = await fetch("http://localhost:8080/api/users/logout", {
                method: "POST",
                credentials: "include"
            });

            if(response.ok){
                navigate("/login");
            }
            else{
                setMessage("Logout failed.");
            }
        }
        catch (error) {
            setMessage("Could not connect to the server.");
        }
    }

    async function getPrompts(){
        try{

            const response = await fetch("http://localhost:8080/api/prompts", {
                credentials: "include"
            });

            if(response.status == 401){
                navigate("/login");
                return;
            }

            if(response.ok){
                const data = await response.json();
                setPrompts(data);
            }
            else{
                setMessage("Could not load prompts.");
            }
        }
        catch (error) {
            setMessage("Could not connect to the server.");
        }
    }

    useEffect(() =>{
        getUser();
        getPrompts();
    }, []);

    return(
        <div className={styles.dashboard}>
            <div className={styles.sidebar}>
                <div className={styles.sidebarTop}>
                    <div className={styles.profile}>
                        <div className={styles.profileIcon}>
                            <img src="/usericon.svg" alt="User" />
                        </div>

                        <span className={styles.username}>
                            {username}
                        </span>
                    </div>

                    <div className={styles.sidebarDivider}></div>
                    <nav className={styles.navigation}>
                        <div className={styles.activeNavigation}>My Prompts</div>
                    </nav>
                </div>

                <button className={styles.logoutButton} type="button" onClick={handleLogout}>
                    Logout
                </button>
            </div>



            <div className={styles.content}>
                <div className={styles.contentHeader}>
                    <div>
                        <h1 className={styles.contentHeaderTitle}>My Prompts</h1>
                        <p className={styles.contentHeaderDescription}>Manage your saved AI prompts.</p>
                    </div>
                    <button className={styles.newPromptButton} type="button" onClick={() => navigate("/dashboard/prompts/new")}>New Prompt</button>
                </div>

                {message !== "" ? <p className={styles.message}>{message}</p> : null}

                <div className={styles.promptList}>
                    {
                        prompts.map((prompt) => (
                            <div className={styles.promptCard} key={prompt.id}>
                                <div className={styles.promptCardHeader}>
                                    <h2 className={styles.promptTitle} onClick={() => navigate("/dashboard/prompts/" + prompt.id)}>{prompt.title}</h2>
                                </div>

                                <p className={styles.promptDescription}>{prompt.description}</p>

                                <div className={styles.promptInfo}>
                                    <span>{prompt.provider}</span>
                                    <span>{prompt.modelName}</span>
                                    <span>{prompt.category}</span>
                                </div>
                            </div>
                        ))
                    }
                </div>
            </div>
        </div>
    )
}

export default Dashboard;