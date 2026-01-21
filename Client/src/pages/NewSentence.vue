<script setup>
import { ref, onMounted } from 'vue'

const sentence = ref('')
const genres = ref([])
const selectedGenre = ref(null)
const successMessage = ref('')

onMounted(async () => {
  const res = await fetch('http://localhost:8080/user/api/genres')
  genres.value = await res.json()
})

async function createSentence(){
    const response = await fetch("http://localhost:8080/user/api/sentences", {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify({ text: sentence.value, userId: 1, genreId: selectedGenre.value }),
    });
    
    if(response.ok){
        successMessage.value = 'Frase creata correttamente'

        sentence.value = ''
        selectedGenre.value = null
    }
}

</script>

<template>
    <div class="container text-center mt-5">
        <h1 class="mt-5 mb-5">Nuova Frase</h1>
        <div class="form-group">
            <div>
                <textarea class="form-control" placeholder="Scrivi qua la tua frase" id="Textarea" v-model="sentence"></textarea>
            </div>
            <select class="form-select mt-3 mb-5" v-model="selectedGenre">
                <option disabled :value="null">Seleziona un Genere</option>
                <option v-for="genre in genres" :key="genre.id" :value="genre.id">{{ genre.name }}</option>
            </select>
            <div v-if="successMessage" class="alert alert-success mb-3">
                {{ successMessage }}
            </div>
            <div class="pb-5">
                <button @click="createSentence" class="btn btn-primary" :disabled="!sentence || !selectedGenre">Submit</button>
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