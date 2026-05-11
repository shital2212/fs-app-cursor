import axios from "axios";
import type { Task, TaskFormData } from "../types/task";

const api = axios.create({
  baseURL: "http://localhost:8080/api",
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
