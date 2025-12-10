<template>
    <div class="qs-layout">
      <el-form v-if="show" :model="selectMultiForm" ref="selectMultiForm" label-width="100px" class="demo-dynamic">
        <el-form-item prop="title" label="Title[Multiple Selection]" :rules="{
          required: true, message: 'Title cannot be empty', trigger: 'blur'
        }">
          <el-input style="width: 68%" v-model="selectMultiForm.title"></el-input>
        </el-form-item>
        <el-form-item
          v-for="(option, index) in selectMultiForm.options"
          :label="'Options' + (index + 1)"
          :key="option.key"
          :prop="'options[' + index + ']'"
          :rules="{
            required: true, message: 'Option cannot be empty', trigger: 'blur'
          }"
        >
          <el-input style="width: 50%" size="small" v-model="selectMultiForm.options[index]"></el-input>
          &nbsp;&nbsp;
          <el-button size="small" @click="removeOption(option)"><i style="font-weight: bolder;" class="el-icon-minus"></i>
          </el-button>
          <el-button size="small" @click="addOption"><i style="font-weight: bolder;" class="el-icon-plus"></i></el-button>
        </el-form-item>
        <el-form-item>
          <el-button size="small" type="primary" @click="finishForm('selectMultiForm')">Finish</el-button>
          <el-button size="small" type="danger" @click="deleteForm('selectMultiForm')">Delete</el-button>
        </el-form-item>
      </el-form>
      <div v-if="!show" class="sr-show" @mouseenter="changePop" @mouseleave="popup = false">
  
        <div class="sr-left">
          <div class="sr-title"><span>{{qsIndex}}.&nbsp;{{selectMultiForm.title}}</span></div>
          <el-checkbox-group class="sr-group" v-model="ans">
            <div class="sr-option"  v-for="(option,index) in selectMultiForm.options" :key="index">
              <el-checkbox :key="index" :label="option">{{option}}</el-checkbox>
            </div>
          </el-checkbox-group>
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
      name: "select-multi",
      props: ['qsIndex','qsKey','qsCount','qsEdit','paperId', 'popStop','qsPre','qsData','qsModel', 'modelId'],
      data() {
        return {
          popup: false,
          show: true,
          ans: [],
          selectMultiForm: {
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
          this.selectMultiForm.qs_id = qs_id
          this.selectMultiForm.title = qs_title
          this.selectMultiForm.options = qs_option
        })
      }

      if (this.qsEdit === 'true') {
        this.show = false
        this.$axios({
          method: 'get',
          url: '/qs/info/' + this.paperId + '/' + this.qsIndex,
        }).then(({data}) => {
          const {qs_id,qs_title,qs_option} = data
          this.selectMultiForm.qs_id = qs_id
          this.selectMultiForm.title = qs_title
          this.selectMultiForm.options = qs_option
        })
      }

      if(this.qsPre === 'true') {
        this.show = false
        this.selectMultiForm.qs_id = this.qsData.qs_id
        this.selectMultiForm.title = this.qsData.qs_title
        this.selectMultiForm.options = this.qsData.qs_option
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
  
              let sm = {
                qs_id: this.qs_id,
                qs_order: this.qsIndex,   // Question order
                qs_number: this.qsKey,    // Question No.
                qs_title: this.selectMultiForm.title,
                qs_type: this.QS_TYPE.SELECT_MULTI.value,
                qs_option: this.selectMultiForm.options
              }
              this.$emit('add2Paper', sm)
            } else {
              return false
            }
          })
        },
        deleteForm(formName) {
          this.$emit('delForm')
        },
        removeOption(item) {
          let index = this.selectMultiForm.options.indexOf(item)
          let total = this.selectMultiForm.options.length
          if (total > 2) {
            this.selectMultiForm.options.splice(index, 1)
          } else {
            this.$message({
              message: 'Multiple-choice questions have at least two options',
              type: 'warning'
            });
          }
        },
        addOption() {
          this.selectMultiForm.options.push('');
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
    }
  
    .sr-option {
      padding-bottom: 10px;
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
  