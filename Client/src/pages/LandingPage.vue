<script setup>

</script>

<template>
  <div class="container text-center">
    <div class="container">
        <div class="mb-5 pt-5 d-flex justify-content-center">
            <img src="../img/logo.png" alt="logo" id="logo">
        </div>
        <div id="parti" class="pb-5 d-flex justify-content-between flex-wrap">
            <img class="numeroParte" src="../img/list.jpg" alt="list">
            <img class="numeroParte" src="../img/part_5.jpg" alt="function1">
            <img class="numeroParte" src="../img/part_4.jpg" alt="function2">
            <img class="numeroParte" src="../img/part_1.jpg" alt="function3">
            <img class="numeroParte" src="../img/part_2.jpg" alt="function4">
            <img class="numeroParte" src="../img/part_3.jpg" alt="function5">
        </div>
    </div>
  </div>
  <footer class="bg-dark text-light text-center"> Copyright © 2025 </footer>
</template>

<style scoped>
    #logo{
        max-width: 350px;
    }

    #parti{
        gap: 2px;
    }

    .numeroParte{
        max-width: 200px;
        width: 100%;
        height: auto;
        margin: 5px;
    }

    footer{
        height: 50px;
    }
</style>