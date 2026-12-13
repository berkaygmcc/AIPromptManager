import { useNavigate } from "react-router-dom";
import {useEffect, useState} from "react";
import styles from "./NewPrompt.module.css";

function NewPrompt(){

    const navigate = useNavigate();

    const [message, setMessage] = useState("");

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

    async function handleCreate(event){
        event.preventDefault();

        const newPrompt = {
            aiModelId: Number(selectedAiModelId),
            categoryId: Number(selectedCategoryId),
            title: title,
            description: description,
            content: content,
            successRate: Number(successRate)
        }

        try{
            const response = await fetch("http://localhost:8080/api/prompts", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                credentials: "include",
                body: JSON.stringify(newPrompt)
            });

            if(response.status == 401){
                navigate("/login");
                return;
            }

            if(response.ok){
                navigate("/dashboard");
            }
            else{
                setMessage("Could not create prompt.");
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

    useEffect(() => {
        getDropdownData();
    }, []);

    useEffect(() => {
        if(selectedProvider != ""){
            setSelectedAiModelId("");
            setModels([]);
            getModelsByProvider(selectedProvider);
        }
    }, [selectedProvider]);

    return(
        <div className={styles.promptDetails}>
            <div className={styles.promptDetailsHeader}>
                <button className={styles.backButton} type="button" onClick={handleBackToDashboard}>
                    <img src="/backicon.svg" alt="Back to Dashboard" />
                </button>
            </div>

            <div className={styles.promptCardDetails}>

                <div className={styles.titleSection}>
                    <h1 className={styles.promptTitle}>New Prompt</h1>
                    <p className={styles.promptDescription}>Create a new prompt for your collection.</p>
                </div>

                {message !== "" ? <p className={styles.message}>{message}</p> : null}

                <form className={styles.editSection} onSubmit={handleCreate}>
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

                                <option value="" disabled>Select provider</option>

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

                                <option value="" disabled>Select model</option>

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

                                <option value="" disabled>Select category</option>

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
                            Create prompt
                        </button>
                    </div>
                </form>
            </div>
        </div>
    )


}

export default NewPrompt;