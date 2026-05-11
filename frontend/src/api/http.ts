import axios from "axios";
import { clearSession, getToken } from "../auth/tokenStorage";

export const http = axios.create({
  baseURL: (import.meta.env.VITE_API_BASE_URL as string | undefined) || "/api",
  headers: {
    "Content-Type": "application/json",
  },
});

http.interceptors.request.use((config) => {
  const token = getToken();
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

http.interceptors.response.use(
  (response) => response,
  (error) => {
    const url = (error.config?.url as string | undefined) ?? "";
    const isAuthLoginOrRegister = url.includes("/auth/login") || url.includes("/auth/register");
    if (error.response?.status === 401 && !isAuthLoginOrRegister) {
      clearSession();
      window.dispatchEvent(new Event("auth:logout"));
    }
    return Promise.reject(error);
  }
);
