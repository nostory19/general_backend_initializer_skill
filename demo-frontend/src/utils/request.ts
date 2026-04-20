import axios, { type AxiosResponse } from "axios";
import type { BaseResponse } from "../types/api";

const request = axios.create({
  baseURL: "/api",
  timeout: 10000
});

request.interceptors.request.use((config) => {
  const token = localStorage.getItem("token");
  if (token) {
    config.headers.Authorization = `Bearer ${token}`;
  }
  return config;
});

request.interceptors.response.use(
  <T>(response: AxiosResponse<BaseResponse<T>>) => {
    const res = response.data;
    if (res.code === 0) {
      return res.data;
    }
    return Promise.reject(new Error(res.message || "请求失败"));
  },
  (error) => Promise.reject(error)
);

export default request;
