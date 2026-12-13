import './App.css'
import Navbar from "./components/Navbar.jsx";
import Home from "./pages/Home.jsx";
import Login from "./pages/Login.jsx";
import Register from "./pages/Register.jsx";
import Dashboard from "./pages/Dashboard.jsx";
import PromptDetails from "./pages/PromptDetails.jsx";
import NewPrompt from "./pages/NewPrompt.jsx";
import Footer from "./components/Footer.jsx";
import { BrowserRouter, Routes, Route } from 'react-router-dom';

function App(){
  return (
      <BrowserRouter>
		<div className="container">
            <Navbar />

            <Routes>
                <Route path="/" element={<Home />} />
                <Route path="/login" element={<Login />} />
                <Route path="/register" element={<Register />} />
                <Route path="/dashboard" element={<Dashboard />} />
                <Route path="/dashboard/prompts/:id" element={<PromptDetails />} />
                <Route path="/dashboard/prompts/new" element={<NewPrompt />} />
            </Routes>

            <Footer />
        </div>
      </BrowserRouter>
  )
}
export default App
