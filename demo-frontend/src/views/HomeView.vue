<script setup lang="ts">
import { onMounted, ref } from "vue";
import { message } from "ant-design-vue";
import { UserService, type User } from "../generated/services/UserService";

const loading = ref(false);
const users = ref<User[]>([]);

const loadUsers = async () => {
  loading.value = true;
  try {
    users.value = await UserService.listUsers();
  } catch (error) {
    message.error((error as Error).message || "加载用户失败");
  } finally {
    loading.value = false;
  }
};

onMounted(loadUsers);
</script>

<template>
  <a-card title="用户列表（OpenAPI Client 调用示例）">
    <a-button type="primary" :loading="loading" @click="loadUsers">刷新</a-button>
    <a-table
      style="margin-top: 16px"
      :data-source="users"
      :pagination="false"
      row-key="id"
    >
      <a-table-column title="ID" data-index="id" key="id" />
      <a-table-column title="用户名" data-index="username" key="username" />
      <a-table-column title="创建时间" data-index="createTime" key="createTime" />
    </a-table>
  </a-card>
</template>
