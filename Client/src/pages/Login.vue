<script setup>
import { ref } from 'vue'

const username = ref('')
const password = ref('')

const body = {
    username: username.value,
    password: password.value
}

//const response = await fetch("http://localhost:8080/api/login", {
//    method: "POST",
//   headers: {"Content-Type": "application/json"},
//   body:JSON.stringify(body),
//});
    
</script>
    
<template>
    <div class="container text-center mt-5">
        <h1 class="mt-5 mb-5">Sign Up</h1>
        <div class="form-group">
            <div>
                <div class="mb-3 row">
                    <div class="mb-3 col-6">
                        <label for="InputUsername" class="form-label">Username</label>
                        <input v-model="username" type="text" class="form-control" id="InputUsername">
                    </div>
                    <div class="mb-3 col-6">
                        <label for="InputPassword" class="form-label">Password</label>
                        <input v-model="password" type="password" class="form-control" id="InputPassword">
                    </div>
                </div>
                <div class="pb-5">
                    <button @click="newUser" class="btn btn-primary" :disabled="!username || !password">Confirm</button>
                </div>
            </div>
        </div>
    </div>
</template>

<style scoped>
    .container{
        border: 1px solid black;
        border-radius: 8px;
        background-color: rgb(230, 249, 255);
        max-width: 600px;
    }
    .form{
        max-width: 500px;
        margin: 0 auto;
    }
</style>