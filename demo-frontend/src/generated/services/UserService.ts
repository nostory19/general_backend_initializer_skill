import request from "../../utils/request";

export interface User {
  id: number;
  username: string;
  createTime: string;
}

export const UserService = {
  listUsers() {
    return request.get<any, User[]>("/users");
  }
};
