import { createRouter, createWebHistory } from "vue-router";
import LandingPage from "@/pages/LandingPage.vue";
import NewSentence from "@/pages/NewSentence.vue";
import Home from "@/pages/Home.vue";
import SignUp from "@/pages/SignUp.vue";
import Login from "@/pages/Login.vue";

const routes = [
    {path: '/', name: 'landingPage', component: LandingPage},
    {path: '/newSentence', name: 'newSentence', component: NewSentence},
    {path: '/home', name: 'home', component: Home},
    {path: '/signUp', name:'signUp', component: SignUp},
    {path: '/login', name: 'login', component: Login}
]

const router = createRouter({
    history: createWebHistory(),
    routes
})

export default router