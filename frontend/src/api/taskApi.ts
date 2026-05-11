import axios from "axios";
import type { Task, TaskFormData } from "../types/task";

// Same-origin `/api` in Docker (nginx -> backend) and in dev (Vite proxy -> backend)
const baseURL = (import.meta.env.VITE_API_BASE_URL as string | undefined) || "/api";

const api = axios.create({
  baseURL,
  headers: {
    "Content-Type": "application/json",
  },
});

export const taskApi = {
  getTasks: async (completed?: string, search?: string) => {
    const params: Record<string, string | boolean> = {};
    if (completed === "true" || completed === "false") {
      params.completed = completed === "true";
    }
    if (search) {
      params.search = search;
    }
    const response = await api.get<Task[]>("/tasks", { params });
    return response.data;
  },
  getTask: async (id: number) => {
    const response = await api.get<Task>(`/tasks/${id}`);
    return response.data;
  },
  createTask: async (payload: TaskFormData) => {
    const response = await api.post<Task>("/tasks", payload);
    return response.data;
  },
  updateTask: async (id: number, payload: TaskFormData) => {
    const response = await api.put<Task>(`/tasks/${id}`, payload);
    return response.data;
  },
  completeTask: async (id: number) => {
    const response = await api.patch<Task>(`/tasks/${id}/complete`);
    return response.data;
  },
  deleteTask: async (id: number) => {
    await api.delete(`/tasks/${id}`);
  },
};
