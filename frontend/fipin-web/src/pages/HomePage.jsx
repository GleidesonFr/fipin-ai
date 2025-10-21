import { useContext } from "react";
import { AuthContext } from "../contexts/AuthContexts";

const HomePage = () => {
    const { logout } = useContext(AuthContext);

    return (
        <div>
            <h2> Bem-vindo ao Fipin!</h2>
            <button onClick={logout}>Logout</button>
        </div>
    );
}

export default HomePage;