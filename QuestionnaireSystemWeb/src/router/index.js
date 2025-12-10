import Vue from 'vue'
import Router from 'vue-router'

const Index = () => import('../pages/index')
const Home = () => import('../pages/home')
const Model = () => import('../pages/model')
const Paper = () => import('../pages/paper')
const LoginRegister = () => import('../pages/login-register')
const PaperEdit = () => import('../pages/paper-edit')
const PaperView = () => import('../pages/paper-view')
const PaperFill = () => import('../pages/paper-fill')
const PaperAnalyse = () => import('../pages/paper-analyse')



Vue.use(Router)

const routes = [
  {
    path: '/',
    name: 'index',
    component: Index,
    children: [
      {
        path: '',
        name: 'home',
        component: Home,
      },
      {
        path: 'model',
        name: 'model',
        component: Model,
      },
      {
        path: 'paper',
        name: 'paper',
        component: Paper,
        meta: {authRequired: true}
      },
    ]
  },
  {
    path: '/login-register',
    name: 'login-register',
    component: LoginRegister
  },
  {
    path: '/paper/edit',
    name: 'paper-edit',
    component: PaperEdit,
    meta: {authRequired: true}
  },
  {
    path: '/paper/view',
    name: 'paper-view',
    component: PaperView,
  },
  {
    path: '/paper/fill/:id',
    name: 'paper-fill',
    component: PaperFill,
    props: true
  },
  {
    path: '/paper/analyse',
    name: 'paper-analyse',
    component: PaperAnalyse,
    meta: {authRequired: true},
  },
]

const router = new Router({
  mode: 'history',
  routes
})

router.beforeEach((to, from, next) => {
  const token = localStorage.getItem("token")
  if (to.meta['authRequired'] && !token) next({name: 'login-register'})
  else next()
})

export default router
