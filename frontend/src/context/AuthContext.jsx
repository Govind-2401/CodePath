import { createContext, useContext, useState } from "react";
import authService from "../services/authService";

const AuthContext = createContext();

export const AuthProvider = ({ children }) => {
    const [token, setToken] = useState(
        localStorage.getItem("codepath_token")
    );

    const login = async (email, password) => {
        const response = await authService.login(email, password);
        setToken(response.token);
        return response;
    };

    const register = async (name, email, password) => {
        return await authService.register(name, email, password);
    };

    const logout = () => {
        authService.logout();
        setToken(null);
    };

    const isAuthenticated = Boolean(token);

    return (
        <AuthContext.Provider
            value={{
                token,
                isAuthenticated,
                login,
                register,
                logout,
            }}
        >
            {children}
        </AuthContext.Provider>
    );
};

export const useAuth = () => useContext(AuthContext);