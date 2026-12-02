import { createApp } from 'vue'
import App from './App.vue'
import './styles/index.css'
import { i18n } from './i18n/index.js'


createApp(App).use(i18n).mount('#app')
