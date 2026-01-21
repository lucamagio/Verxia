<script setup>
    import { ref } from 'vue'

    const email = ref('')
    const username = ref('')
    const password = ref('')
    const successMessage = ref('')

    async function newUser(){

    const body = {
        email: email.value,
        username: username.value,
        password: password.value
    }
    
    const response = await fetch("http://localhost:8080/api/signUp", {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify( body ),
    });

    if(response.ok){
        successMessage.value = 'Utente creato correttamente'

        email.value = ''
        username.value = ''
        password.value = ''
    }
}
    
</script>
    
    <template>
        <div class="container text-center mt-5">
            <h1 class="mt-5 mb-5">Sign Up</h1>
            <div class="form-group">
                <div class="mb-3">
                    <label for="InputEmail" class="form-label">Email</label>
                    <input v-model="email" type="email" class="form-control" id="InputEmail">
                </div>
                <div class="mb-3">
                    <label for="InputUsername" class="form-label">Username</label>
                    <input v-model="username" type="text" class="form-control" id="InputUsername">
                </div>
                <div class="mb-3">
                    <label for="InputPassword" class="form-label">Password</label>
                    <input v-model="password" type="password" class="form-control" id="InputPassword">
                </div>
                <div v-if="successMessage" class="alert alert-success mb-3">
                    {{ successMessage }}
                </div>
                <div class="pb-5">
                    <button @click="newUser" class="btn btn-primary" :disabled="!email || !username || !email">Confirm</button>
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