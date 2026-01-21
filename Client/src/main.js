import { createApp } from 'vue'
import App from './App.vue'
import router from './router'

import 'bootstrap/dist/css/bootstrap.min.css'
import 'bootstrap/dist/js/bootstrap.bundle.min.js'

// Import Font Awesome core
import { library } from '@fortawesome/fontawesome-svg-core'

// Import specific icon packs (scegli quelli che ti servono)
import { fas } from '@fortawesome/free-solid-svg-icons'
import { far } from '@fortawesome/free-regular-svg-icons'
import { fab } from '@fortawesome/free-brands-svg-icons'

// Import Font Awesome component
import { FontAwesomeIcon } from '@fortawesome/vue-fontawesome'

// Aggiungi le icone alla libreria
library.add(fas, far, fab)

const app = createApp(App)

app.use(router)

// Registra il componente globalmente
app.component('font-awesome-icon', FontAwesomeIcon)

app.mount('#app')
