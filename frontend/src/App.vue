
<script setup>
import { ref, onMounted } from 'vue'
import axios from 'axios'

const API_URL = 'http://localhost:8081/api/users'

const users = ref([])
const name = ref('')
const email = ref('')
const age = ref('')
const error = ref('')
const success = ref('')

async function loadUsers() {
  try {
    const response = await axios.get(API_URL)
    users.value = response.data
  } catch {
    error.value = 'Could not load users. Check that Spring Boot is running.'
  }
}

async function addUser() {
  error.value = ''
  success.value = ''

  if (
  !name.value.trim() ||
  !email.value.trim() ||
  age.value === '' ||
  age.value === null
) {
  error.value = 'Please complete all fields.'
  return
}

  if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email.value)) {
    error.value = 'Please enter a valid email address.'
    return
  }

  if (!Number.isInteger(Number(age.value)) || Number(age.value) < 1) {
    error.value = 'Age must be a positive whole number.'
    return
  }

  try {
    await axios.post(API_URL, {
      name: name.value.trim(),
      email: email.value.trim(),
      age: Number(age.value)
    })

    name.value = ''
    email.value = ''
    age.value = ''
    success.value = 'User added successfully!'
    await loadUsers()
  } catch {
    error.value = 'Could not add user. Please try again.'
  }
}

onMounted(loadUsers)
</script>

<template>
  <main>
    <h1>User Management System</h1>

    <form @submit.prevent="addUser">
      <input v-model="name" placeholder="Full Name" />
      <input v-model="email" type="email" placeholder="Email Address" />
      <input v-model="age" type="number" placeholder="Age" />
      <button type="submit">Add User</button>
    </form>

    <p v-if="error" class="error">{{ error }}</p>
    <p v-if="success" class="success">{{ success }}</p>

    <h2>Users List</h2>
    <button @click="loadUsers">Refresh Users</button>

    <table>
      <thead>
        <tr>
          <th>ID</th>
          <th>Name</th>
          <th>Email</th>
          <th>Age</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="user in users" :key="user.id">
          <td>{{ user.id }}</td>
          <td>{{ user.name }}</td>
          <td>{{ user.email }}</td>
          <td>{{ user.age }}</td>
        </tr>
      </tbody>
    </table>
  </main>
</template>

<style>
body {
  font-family: Arial, sans-serif;
  background: #f3f5f8;
  padding: 30px;
}
main {
  max-width: 900px;
  margin: auto;
}
form {
  display: flex;
  gap: 10px;
  flex-wrap: wrap;
}
input, button {
  padding: 12px;
  border: 1px solid #ccc;
  border-radius: 5px;
}
button {
  background: #315d9b;
  color: white;
  cursor: pointer;
}
.error { color: red; }
.success { color: green; }
table {
  width: 100%;
  margin-top: 20px;
  background: white;
  border-collapse: collapse;
}
th, td {
  padding: 12px;
  border-bottom: 1px solid #ddd;
  text-align: left;
}
</style>
