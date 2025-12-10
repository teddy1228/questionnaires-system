// The Vue build version to load with the `import` command
// (runtime-only or standalone) has been set in webpack.base.conf with an alias.
import Vue from 'vue'
import App from './App'
import router from './router'
import ElementUI from "element-ui"
import {Message} from "element-ui"
import 'element-ui/lib/theme-chalk/index.css'
import locale from 'element-ui/lib/locale/lang/en'
import VueParticles from 'vue-particles'
import ConstVal from './util/const-val'
import axios from "axios"
import qs from "qs"

Vue.config.productionTip = false

Vue.use(ElementUI, { locale })
Vue.use(VueParticles)
Vue.prototype.QS_TYPE = ConstVal;
Vue.prototype.$qs = qs;
Vue.prototype.$axios = axios;

axios.defaults.baseURL = ConstVal.DEV_URL + ConstVal.DEV_PORT;
axios.defaults.headers.post['Content-Type'] = 'application/x-www-form-urlencoded';

// Request interceptor
axios.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem("token") || ''
    if (token) config.headers.Authorization = token
    return config
  },
  (error) => Promise.reject(error)
)

// Response interceptor
axios.interceptors.response.use(
  ({data}) => {
    const {msg,code} = data
    if(code === 200) {
      if(msg !== 'success') Message.success(msg)
    } else if (code === 401) {
      Message.error(msg)
      router.push({name: 'login-register'})
    }
    return data
  },
  (error) => {
    return Promise.reject(error)
  }
)

/* eslint-disable no-new */
new Vue({
  el: '#app',
  router,
  components: { App },
  template: '<App/>'
})
