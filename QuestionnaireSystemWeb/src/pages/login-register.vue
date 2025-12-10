<template>
  <div class="lr">
    <vue-particles
      class="login-background"
      color="#97D0F2"
      :particleOpacity="0.7"
      :particlesNumber="50"
      shapeType="circle"
      :particleSize="4"
      linesColor="#97D0F2"
      :linesWidth="1"
      :lineLinked="true"
      :lineOpacity="0.4"
      :linesDistance="150"
      :moveSpeed="3"
      :hoverEffect="true"
      hoverMode="grab"
      :clickEffect="true"
      clickMode="push">
    </vue-particles>
    <el-tabs class="lr-tab" type="border-card">
      <el-tab-pane label="Log In">
        <el-form :model="loginForm" :rules="rules" ref="loginForm">
          <h2 align="center" style="padding-bottom: 15px;">Login in</h2>
          <el-form-item prop="account">
            <el-input type="text" v-model="loginForm.account" placeholder="Username/Student ID/Staff ID"
                      prefix-icon="el-icon-user-solid"/>
          </el-form-item>
          <el-form-item prop="password">
            <el-input type="password" v-model="loginForm.password" placeholder="Password" prefix-icon="el-icon-key"
                      show-password/>
          </el-form-item>
          <el-form-item style="float: right">
            <el-button type="success" @click="login('loginForm')">LogIn</el-button>
          </el-form-item>
        </el-form>
      </el-tab-pane>
      <el-tab-pane label="Sign Up">
        <el-form :model="registerForm" :rules="rules" ref="registerForm">
          <h2 align="center" style="padding-bottom: 15px;">Sign Up</h2>
          <el-form-item prop="user">
            <el-input type="text" v-model="registerForm.user" placeholder="Username" prefix-icon="el-icon-user-solid"/>
          </el-form-item>
          <el-form-item prop="pwd">
            <el-input type="password" v-model="registerForm.pwd" placeholder="Password" prefix-icon="el-icon-key"
                      show-password/>
          </el-form-item>
          <el-form-item prop="pwd2">
            <el-input type="password" v-model="registerForm.pwd2" placeholder="Password" prefix-icon="el-icon-key"
                      show-password/>
          </el-form-item>
          <el-form-item style="float: right">
            <el-button type="primary" @click="register('registerForm')">SignUp</el-button>
          </el-form-item>
        </el-form>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script>
  export default {
    name: "login-register",
    data() {
      let validatePwd = (rule, value, callback) => {
        if (value === '') {
          callback(new Error('Please enter the password'))
        } else {
          if (this.registerForm.pwd2 !== '') {
            this.$refs.registerForm.validateField('pwd2');
          }
          callback()
        }
      }
      let validatePwd2 = (rule, value, callback) => {
        if (value === '') {
          callback(new Error('Please enter the password again'))
        } else if (value !== this.registerForm.pwd) {
          callback(new Error('The two passwords do not match'))
        } else {
          callback()
        }
      }
      return {
        loginForm: {
          account: '',
          password: '',
        },
        registerForm: {
          user: '',
          pwd: '',
          pwd2: ''
        },
        rules: {
          account: [
            {required: true, message: 'Please enter the username/student ID/staff ID', trigger: 'blur'},
          ],
          password: [
            {required: true, message: 'Please enter the password', trigger: 'blur'},
          ],
          user: [
            {required: true, message: 'Please enter the username', trigger: 'blur'},
          ],
          pwd: [
            {validator: validatePwd, trigger: 'blur'},
          ],
          pwd2: [
            {validator: validatePwd2, trigger: 'blur'},
          ],
        }
      }
    },
    methods: {
      login(FormName) {
        const _this = this
        this.$refs[FormName].validate((valid) => {
          if (valid) {
            this.$axios({
              method: 'post',
              url: '/user/login',
              data: _this.$qs.stringify(_this.loginForm),
            }).then((data) => {
              const {msg, code} = data
              if (code === 200) {
                const {token, user, id} = data
                localStorage.setItem("token", token)
                localStorage.setItem('user', user)
                localStorage.setItem('id', id)
                this.$router.push({name: 'home'})
              } else {
                this.$message.error(msg)
              }
            })
          } 
        })
      },
      register(FormName) {
        const _this = this
        this.$refs[FormName].validate((valid) => {
          if (valid) {
            this.$axios({
              method: 'post',
              url: '/user/register',
              data: _this.$qs.stringify((_this.registerForm))
            }).then(({data}) => {
              const {msg, code} = data
              if (code === 200) {
                this.$message.success(msg)
                this.$router.push({name: 'login-register'})
              } else {
                this.$message.error(msg)
              }
            })
          }
        })
      }
    }
  }
</script>

<style lang="scss" scoped>
  .login-background {
    background: linear-gradient(-180deg, #dcf2e6 0%, #ffffff 100%);
    width: 100%;
    height: 100%;
    z-index: -1;
    position: absolute;
  }

  .lr-tab {
    z-index: 1;
    position: absolute;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    width: 30%;
  }
</style>
