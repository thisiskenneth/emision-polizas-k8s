import axios from "axios";

export const clienteApi = axios.create({
  baseURL: import.meta.env.VITE_CLIENTE_API_URL || "http://localhost:30081",
});

export const planApi = axios.create({
  baseURL: import.meta.env.VITE_PLAN_API_URL || "http://localhost:30082",
});

export const polizaApi = axios.create({
  baseURL: import.meta.env.VITE_POLIZA_API_URL || "http://localhost:30083",
});
