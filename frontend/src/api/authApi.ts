import { http } from "./http";

export type AuthResponse = {
  accessToken: string;
  tokenType: string;
  username: string;
};

export const authApi = {
  login: async (username: string, password: string) => {
    const response = await http.post<AuthResponse>("/auth/login", { username, password });
    return response.data;
  },

  register: async (username: string, password: string) => {
    const response = await http.post<AuthResponse>("/auth/register", { username, password });
    return response.data;
  },
};
