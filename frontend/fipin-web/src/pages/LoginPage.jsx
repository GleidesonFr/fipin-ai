import { useState, useContext } from "react";
import api from "../api/Axios";
import { AuthContext } from "../contexts/AuthContexts";
import "../styles/LoginPage.css";

const LoginPage = () => {
    const { login } = useContext(AuthContext);
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");

    const handleSubmit = async (e) => {
        e.preventDefault();
        try {
            const response = await api.post("/auth/login", { email, password });
            login(response.data.token);
        } catch (err) {
            setError("Login failed. Please check your credentials.");
        }
    };

    return (
        <div className="login-container d-flex">
            {/* Left Section with Form */}
            <div className="login-left d-flex align-items-center justify-content-center mb-3">
                <div className="login-box w-100" style={{maxWidth: 420}}>
                    {/*Logo or Name */}
                    <h1>Fipin IA</h1>
                    <p>Bem-vindo ao Fipin IA - Seu Assistente Acadêmico</p>
                    <form onSubmit={handleSubmit}>
                        <div className="mb-3">
                            <label htmlFor="email" className="form-label">
                                Email institucional
                            </label>
                            <input id="email" type="email" className="form-control" placeholder="seu@universidade.edu" value={email} onChange={(e) => setEmail(e.target.value)} required/>
                        </div>
                        <div className="mb-3">
                            <label htmlFor="password" className="form-label">Senha</label>
                            <input id="password" type="password" className="form-control" placeholder="Senha" value={password} onChange={(e) => setPassword(e.target.value)} required/>
                        </div>

                        <div className="d-flex justify-content-between align-items-center mb-3">
                        <div className="form-check">
                            <input id="remember" className="form-check-input" type="checkbox"/>
                            <label className="form-check-label" htmlFor="remember">Lembrar-me</label>
                        </div>
                        <a href="#" className="small">Esqueceu a senha?</a>
                        </div>
                        <button type="submit" className="btn fipin-btn w-100 mb-2">Entrar</button>
                    </form>
                    <p className="small text-center mt-3">
                        Não tem uma conta? <a href="#">Criar agora</a>
                    </p>
                </div>
            </div>
            {/* Right: hero / illustration */}
            <div className="login-right d-none d-md-flex align-items-center justify-content-center">
                <div className="hero-overlay">
                    <h2>Aprimore seus estudos</h2>
                    <p className="hero-sub">Sincronize com SIGAA, acompanhe suas notas e receba recomendações.</p>
                </div>
            </div>
        </div>
    );
};

export default LoginPage;