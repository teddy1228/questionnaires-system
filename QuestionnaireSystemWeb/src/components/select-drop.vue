<template>
    <div class="qs-layout">
      <el-form v-if="show" :model="selectDropForm" ref="selectDropForm" label-width="100px" class="demo-dynamic">
        <el-form-item prop="title" label="Title[Drop Down]" :rules="{
          required: true, message: 'Title cannot be empty', trigger: 'blur'
        }">
          <el-input style="width: 68%" v-model="selectDropForm.title"></el-input>
        </el-form-item>
        <el-form-item
          v-for="(option, index) in selectDropForm.options"
          :label="'Options' + (index + 1)"
          :key="option.key"
          :prop="'options[' + index + ']'"
          :rules="{
            required: true, message: 'Option cannot be empty', trigger: 'blur'
          }"
        >
          <el-input style="width: 50%" size="small" v-model="selectDropForm.options[index]"></el-input>
          &nbsp;&nbsp;
          <el-button size="small" @click="removeOption(option)"><i style="font-weight: bolder;" class="el-icon-minus"></i>
          </el-button>
          <el-button size="small" @click="addOption"><i style="font-weight: bolder;" class="el-icon-plus"></i></el-button>
        </el-form-item>
        <el-form-item>
          <el-button size="small" type="primary" @click="finishForm('selectDropForm')">Finish</el-button>
          <el-button size="small" type="danger" @click="deleteForm('selectDropForm')">Delete</el-button>
        </el-form-item>
      </el-form>
      <div v-if="!show" class="sr-show" @mouseenter="changePop" @mouseleave="popup = false">
  
        <div class="sr-left">
          <div class="sr-title"><span>{{qsIndex}}.&nbsp;{{selectDropForm.title}}</span></div>
          <el-select v-model="ans" placeholder="Please select">
            <el-option
              v-for="(option,index) in selectDropForm.options"
              :key="index"
              :label="option"
              :value="option">
            </el-option>
          </el-select>
        </div>
  
        <div class="sr-btn" v-show="popup">
          <div>
            <el-button type="primary" size="mini" @click="changeEdit">Edit</el-button>
            <el-button size="mini" :disabled="qsIndex <= 1"  @click="moveUp">Up</el-button>
            <el-button size="mini" :disabled="qsIndex >= qsCount" @click="moveDown">Down</el-button>
          </div>
        </div>
      </div>
      <el-divider></el-divider>
    </div>
  </template>
  
  <script>
    export default {
      name: "select-drop",
      props: ['qsIndex','qsKey','qsCount','qsEdit','paperId', 'popStop','qsPre','qsData','qsModel', 'modelId'],
      data() {
        return {
          popup: false,
          show: true,
          ans: '',
          selectDropForm: {
            qs_id: '',
            options: ['',''],
            title: ''
          }
        }
      },
      created() {
        if(this.qsModel === 'true') {
        this.show = false
        this.$axios({
          method: 'get',
          url: '/model/qs/info/' + this.modelId + '/' + this.qsIndex,
        }).then(({data}) => {
          const {qs_id,qs_title,qs_option} = data
          this.selectDropForm.qs_id = qs_id
          this.selectDropForm.title = qs_title
          this.selectDropForm.options = qs_option
        })
      }

      if (this.qsEdit === 'true') {
        this.show = false
        this.$axios({
          method: 'get',
          url: '/qs/info/' + this.paperId + '/' + this.qsIndex,
        }).then(({data}) => {
          const {qs_id,qs_title,qs_option} = data
          this.selectDropForm.qs_id = qs_id
          this.selectDropForm.title = qs_title
          this.selectDropForm.options = qs_option
        })
      }

      if(this.qsPre === 'true') {
        this.show = false
        this.selectDropForm.qs_id = this.qsData.qs_id
        this.selectDropForm.title = this.qsData.qs_title
        this.selectDropForm.options = this.qsData.qs_option
      }
      },
      methods: {
        changePop() {
          if(this.popStop) this.popup = false
          else this.popup = true
        },
        changeEdit() {
          this.show = true
        },
        moveUp() {
          this.$emit('qsMoveUP')
        },
        moveDown() {
          this.$emit('qsMoveDown')
        },
        finishForm(formName) {
          this.$refs[formName].validate((valid) => {
            if (valid) {
              this.popup = false
              this.show = false
  
              let sd = {
                qs_id: this.qs_id,
                qs_order: this.qsIndex,   // Question order
                qs_number: this.qsKey,    // Question No.
                qs_title: this.selectDropForm.title,
                qs_type: this.QS_TYPE.SELECT_DROP.value,
                qs_option: this.selectDropForm.options
              }
              this.$emit('add2Paper', sd)
            } else {
              return false
            }
          })
        },
        deleteForm(formName) {
          this.$emit('delForm')
        },
        removeOption(item) {
          let index = this.selectDropForm.options.indexOf(item)
          let total = this.selectDropForm.options.length
          if (total > 2) {
            this.selectDropForm.options.splice(index, 1)
          } else {
            this.$message({
              message: 'The drop-down question has at least two options.',
              type: 'warning'
            });
          }
        },
        addOption() {
          this.selectDropForm.options.push('');
        }
      }
    }
  </script>
  
  <style scoped>
    .qs-layout {
      padding: 0 30px;
    }
  
    .sr-show {
      display: flex;
      justify-content: space-between;
    }
  
    .sr-title {
      font-weight: bold;
      padding: 10px 0;
    }
  
    .sr-group {
      padding-left: 10px;
      margin-bottom: 5px;
    }
  
    .sr-option {
      padding-bottom: 5px;
    }
    .sr-left {
      width: 70%;
    }
  
    .sr-btn {
      width: 30%;
      flex-direction: column;
      display: flex;
      justify-content: center;
    }
  </style>
  