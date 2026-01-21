<script setup>
import { ref, onMounted } from 'vue'
const sentence = ref({})

async function saveSentence(){
    const response = await fetch("http://localhost:8080/user/api/saveSentence", {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(sentence.value)
    })
}

onMounted(async () => {
    const res = await fetch('http://localhost:8080/user/api/home')
    sentence.value = await res.json()
})
</script>

<template>
    <div class="container text-center mt-5">
        <h1 class="mt-5 mb-5">Home</h1>
        <div>
            <h5>Genere: {{ sentence.genre?.name }}</h5>
            <p>{{ sentence.text }}</p>
        </div>
        <div class="d-flex justify-content-around mt-5 pb-5">
            <button @click="saveSentence" class="btn btn-primary">Save</button>
            <button class="btn btn-primary">Reroll</button>
            <button class="btn btn-primary">Report</button>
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
</style>