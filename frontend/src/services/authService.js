import api from "./api";

const register = async (name, email, password) => {
  const response = await api.post("/auth/register", {
    name,
    email,
    password,
  });

  return response.data;
};

const login = async (email, password) => {
  const response = await api.post("/auth/login", {
    email,
    password,
  });

  if (response.data.token) {
    localStorage.setItem("codepath_token", response.data.token);
  }

  return response.data;
};

const logout = () => {
  localStorage.removeItem("codepath_token");
};

const authService = {
  register,
  login,
  logout,
};

export default authService;