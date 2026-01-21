<script setup>
import { ref } from 'vue'

defineOptions({
    name: 'Navbar'
})

</script>

<template>
    <header>
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <div class="container-fluid">
        <div id="navbarNav">
          <ul class="navbar-nav me-5">
            <li class="nav-item">
              <router-link to="/" class="btn btn-dark ms-5">Welcome</router-link>
            </li>
            <li class="nav-item">
              <router-link to="/home" class="btn btn-dark" >Home</router-link>
            </li>
            <li class="nav-item">
              <router-link to="/newSentence" class="btn btn-dark">Sentence</router-link>
            </li>
          </ul>
        </div>
      </div>
    </nav>
    </header>
</template>
