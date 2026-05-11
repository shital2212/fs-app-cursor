import { http } from "./http";
import type { Task, TaskFormData } from "../types/task";

export const taskApi = {
  getTasks: async (completed?: string, search?: string) => {
    const params: Record<string, string | boolean> = {};
    if (completed === "true" || completed === "false") {
      params.completed = completed === "true";
    }
    if (search) {
      params.search = search;
    }
    const response = await http.get<Task[]>("/tasks", { params });
    return response.data;
  },
  getTask: async (id: number) => {
    const response = await http.get<Task>(`/tasks/${id}`);
    return response.data;
  },
  createTask: async (payload: TaskFormData) => {
    const response = await http.post<Task>("/tasks", payload);
    return response.data;
  },
  updateTask: async (id: number, payload: TaskFormData) => {
    const response = await http.put<Task>(`/tasks/${id}`, payload);
    return response.data;
  },
  completeTask: async (id: number) => {
    const response = await http.patch<Task>(`/tasks/${id}/complete`);
    return response.data;
  },
  deleteTask: async (id: number) => {
    await http.delete(`/tasks/${id}`);
  },
};
