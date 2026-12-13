import styles from "./PromptDetails.module.css"
import { useParams } from "react-router-dom";
import { useNavigate } from "react-router-dom";
import {useEffect, useState} from "react";

function PromptDetails(){

    const { id } = useParams(); // useParams() URL içindeki parametreyi alır

    const [prompt, setPrompt] = useState(null);
    const [message, setMessage] = useState("");
    const [editState, setEditState] = useState(false);

    const [providers, setProviders] = useState([]);
    const [models, setModels] = useState([]);
    const [categories, setCategories] = useState([]);

    const [selectedProvider, setSelectedProvider] = useState("");
    const [selectedAiModelId, setSelectedAiModelId] = useState("");
    const [selectedCategoryId, setSelectedCategoryId] = useState("");

    const [title, setTitle] = useState("");
    const [description, setDescription] = useState("");
    const [content, setContent] = useState("");
    const [successRate, setSuccessRate] = useState("");


    const navigate = useNavigate();

    async function getPrompts(){
        try{
            const response = await fetch("http://localhost:8080/api/prompts/" + id, {
                credentials: "include"
            });

            if(response.status == 401){
                navigate("/login");
                return;
            }
            if(response.status == 404){
                setMessage("Prompt not found.");
                return;
            }

            if(response.ok){
                const data = await response.json();
                setPrompt(data);
                setTitle(data.title);
                setDescription(data.description);
                setContent(data.content);
                setSuccessRate(data.successRate);

                setSelectedProvider(data.provider);
                setSelectedAiModelId(data.aiModelId);
                setSelectedCategoryId(data.categoryId);
            }
            else{
                setMessage("Could not load prompt.");
            }
        }
        catch(error){
            setMessage("Could not connect to the server.");
        }
    }

    async function handleDelete(){

        const confirmDelete = window.confirm("Are you sure you want to delete this prompt?");

        if(confirmDelete == false){
            return;
        }

        try{

            const response = await fetch("http://localhost:8080/api/prompts/" + id, {
                method: "DELETE",
                credentials: "include"
            });

            if(response.status == 401){
                navigate("/login");
                return;
            }

            if(response.status == 404){
                setMessage("Prompt not found.");
                return;
            }

            if(response.ok){
                navigate("/dashboard");
            }
            else{
                setMessage("Could not delete prompt.");
            }


        }
        catch(error){
            setMessage("Could not connect to the server.");
        }

    }

    async function getModelsByProvider(provider){
        try{
            const modelsResponse = await fetch("http://localhost:8080/api/ai-models/providers/" + provider, {
                credentials: "include"
            });

            if(modelsResponse.status == 401){
                navigate("/login");
                return;
            }

            if(modelsResponse.ok){

                const modelsData = await modelsResponse.json();

                setModels(modelsData);

                if(prompt != null && provider == prompt.provider){
                    setSelectedAiModelId(prompt.aiModelId);
                }
                else{
                    setSelectedAiModelId("");
                }

            }
            else{
                setMessage("Could not load data.");
            }
        }
        catch(error){
            setMessage("Could not connect to the server.");
        }
    }

    async function getDropdownData(){
        try{
            const providersResponse = await fetch("http://localhost:8080/api/ai-models/providers", {
                credentials: "include"
            });

            const categoriesResponse = await fetch("http://localhost:8080/api/categories", {
                credentials: "include"
            });

            if(providersResponse.status == 401 || categoriesResponse.status == 401){
                navigate("/login");
            }

            if(providersResponse.ok && categoriesResponse.ok){
                const providersData = await providersResponse.json();
                const categoriesData = await categoriesResponse.json();

                setProviders(providersData);
                setCategories(categoriesData);
            }
            else{
                setMessage("Could not load data.");
            }
        }
        catch(error){
            setMessage("Could not connect to the server.");
        }
    }

    async function handleBackToDashboard(){
        const confirmLeave = window.confirm("Are you sure you want to leave? Unsaved changes will be lost.");
        if(confirmLeave == true){
            navigate("/dashboard");
        }
    }

    async function handleUpdate(event){
        event.preventDefault();

        const updatedPrompt = {
            aiModelId: Number(selectedAiModelId),
            categoryId: Number(selectedCategoryId),
            title: title,
            description: description,
            content: content,
            successRate: Number(successRate)
        };

        console.log(updatedPrompt);

        try{
            const response = await fetch("http://localhost:8080/api/prompts/" + id, {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json"
                },
                credentials: "include",
                body: JSON.stringify(updatedPrompt)
            });


            if(response.status == 401){
                navigate("/login");
                return;
            }

            if(response.status == 404){
                setMessage("Prompt not found.");
                return;
            }

            if(response.ok){
                setMessage("");
                await getPrompts();
                setEditState(false);
            }
            else{
                setMessage("Could not update prompt.");
            }
        }
        catch(error){
            setMessage("Could not connect to the server.");
        }

    }

    useEffect(() =>{
        getPrompts();
        getDropdownData();
    }, [id, navigate]);

    useEffect(() =>{
        if(selectedProvider != ""){
            setSelectedAiModelId("");
            setModels([]);
            getModelsByProvider(selectedProvider);
        }
    }, [selectedProvider]);

    if(prompt == null){
        return (
            <div className={styles.promptDetails}>
                {message !== "" ? <p className={styles.message}>{message}</p> : null}
            </div>
        );
    }

    return(
        editState == false ?
            (
                <div className={styles.promptDetails}>
                    <div className={styles.promptDetailsHeader}>
                        <button className={styles.backButton} type="button" onClick={() => navigate("/dashboard")}>
                            <img src="/backicon.svg" alt="Back to Dashboard" />
                        </button>

                        <div className={styles.actionButtons}>
                            <button className={styles.editButton} type="button" onClick={() => setEditState(true)}>
                                <img src="/editicon.svg" alt="Edit" />
                            </button>
                            <button className={styles.deleteButton} type="button" onClick={handleDelete}>
                                <img src="/deleteicon.svg" alt="Delete" />
                            </button>
                        </div>
                    </div>

                    <div className={styles.promptCardDetails}>

                        <div className={styles.titleSection}>
                            <h1 className={styles.promptTitle}>{prompt.title}</h1>
                            <p className={styles.promptDescription}>{prompt.description}</p>
                        </div>

                        {message !== "" ? <p className={styles.message}>{message}</p> : null}

                        <div className={styles.infoSection}>
                            <div>
                                <span>Provider</span>
                                <span>{prompt.provider}</span>
                            </div>

                            <div>
                                <span>Model</span>
                                <span>{prompt.modelName}</span>
                            </div>

                            <div>
                                <span>Category</span>
                                <span>{prompt.category}</span>
                            </div>

                            <div>
                                <span>Success Rate</span>
                                <span>%{prompt.successRate}</span>
                            </div>
                        </div>

                        <div className={styles.contentSection}>
                            <h2>Prompt Content</h2>
                            <div className={styles.promptContent}>
                                {prompt.content}
                            </div>
                        </div>

                        <div className={styles.dateSection}>
                    <span>
                        Created: {new Date(prompt.createdAt).toLocaleString()}
                    </span>

                            <span>
                        Updated: {new Date(prompt.updatedAt).toLocaleString()}
                    </span>
                        </div>
                    </div>
                </div>
            ) : (
                <div className={styles.promptDetails}>
                    <div className={styles.promptDetailsHeader}>
                        <button className={styles.backButton} type="button" onClick={handleBackToDashboard}>
                            <img src="/backicon.svg" alt="Back to Dashboard" />
                        </button>

                        <div className={styles.actionButtons}>
                            <button className={styles.editButton} type="button" onClick={() => setEditState(false)}>
                                <img src="/editicon.svg" alt="Edit" />
                            </button>
                            <button className={styles.deleteButton} type="button" onClick={handleDelete}>
                                <img src="/deleteicon.svg" alt="Delete" />
                            </button>
                        </div>
                    </div>

                    <div className={styles.promptCardDetails}>

                        <div className={styles.titleSection}>
                            <h1 className={styles.promptTitle}>Edit Prompt</h1>
                            <p className={styles.promptDescription}>Update your prompt information.</p>
                        </div>

                        {message !== "" ? <p className={styles.message}>{message}</p> : null}

                        <form className={styles.editSection} onSubmit={handleUpdate}>
                            <div>
                                <label>Title</label>
                                <input type="text" value={title} onChange={(event) => setTitle(event.target.value)} required/>
                            </div>

                            <div>
                                <label>Description</label>
                                <textarea spellCheck="false" value={description} onChange={(event) => setDescription(event.target.value)} />
                            </div>

                            <div className={styles.editSectionRow}>
                                <div>
                                    <label>Provider</label>
                                    <select value={selectedProvider} onChange={(event) => setSelectedProvider(event.target.value)} required>
                                        {
                                            providers.map((provider) => (

                                                <option key={provider} value={provider}>
                                                    {provider}
                                                </option>
                                            ))
                                        }
                                    </select>
                                </div>

                                <div>
                                    <label>AI Model</label>
                                    <select value={selectedAiModelId}  onChange={(event) => setSelectedAiModelId(event.target.value)} required>
                                        {
                                            models.map((model) => (
                                                <option key={model.id} value={model.id}>
                                                    {model.modelName}
                                                </option>
                                            ))
                                        }
                                    </select>
                                </div>
                            </div>

                            <div className={styles.editSectionRow}>
                                <div>
                                    <label>Category</label>
                                    <select value={selectedCategoryId} onChange={(event) => setSelectedCategoryId(event.target.value)}>
                                        {
                                            categories.map((category) => (
                                                <option key={category.id} value={category.id}>
                                                    {category.name}
                                                </option>
                                            ))
                                        }
                                    </select>
                                </div>

                                <div>
                                    <label>Success Rate</label>
                                    <input type="number" min="0" max="100" step="0.01" value={successRate} onChange={(event) => setSuccessRate(event.target.value)}  required/>
                                </div>
                            </div>

                            <div>
                                <label>Prompt Content</label>
                                <textarea spellCheck="false" className={styles.contentInput} value={content} onChange={(event) => setContent(event.target.value)} required/>
                            </div>

                            <div className={styles.saveButton}>
                                <button type="submit">
                                    Save Changes
                                </button>
                            </div>
                        </form>
                    </div>
                </div>
            )
    )
}

export default PromptDetails;