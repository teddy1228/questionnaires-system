<template>
    <div class="qs-layout">
      <el-form v-if="show" :model="fillRegionForm" ref="fillRegionForm" label-width="100px" class="demo-dynamic">
        <el-form-item prop="title" label="Title[Region]" :rules="{
          required: true, message: 'Title cannot be empty', trigger: 'blur'
        }">
          <el-input style="width: 68%" v-model="fillRegionForm.title"></el-input>
        </el-form-item>
  
        <el-form-item>
          <el-button size="small" type="primary" @click="finishForm('fillRegionForm')">Finish</el-button>
          <el-button size="small" type="danger" @click="deleteForm('fillRegionForm')">Delete</el-button>
        </el-form-item>
      </el-form>
  
      <div v-if="!show" class="sr-show" @mouseenter="changePop" @mouseleave="popup = false">
  
        <div class="sr-left">
          <div class="sr-title"><span>{{qsIndex}}.&nbsp;{{fillRegionForm.title}}</span></div>
          <el-cascader
            :options="options"
            v-model="ans"
            @change="handleChange">
          </el-cascader>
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
    import { regionData, CodeToText  } from 'element-china-area-data'
    export default {
      name: "fill-map",
      props: ['qsIndex','qsKey','qsCount','qsEdit','paperId', 'popStop','qsPre','qsData','qsModel', 'modelId'],
      data() {
        return {
          popup: false,
          show: true,
          ans: '',
          options: regionData,
          fillRegionForm: {
            qs_id: '',
            options: [],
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
          this.fillRegionForm.qs_id = qs_id
          this.fillRegionForm.title = qs_title
          this.fillRegionForm.options = qs_option
        })
      }

      if (this.qsEdit === 'true') {
        this.show = false
        this.$axios({
          method: 'get',
          url: '/qs/info/' + this.paperId + '/' + this.qsIndex,
        }).then(({data}) => {
          const {qs_id,qs_title,qs_option} = data
          this.fillRegionForm.qs_id = qs_id
          this.fillRegionForm.title = qs_title
          this.fillRegionForm.options = qs_option
        })
      }

      if(this.qsPre === 'true') {
        this.show = false
        this.fillRegionForm.qs_id = this.qsData.qs_id
        this.fillRegionForm.title = this.qsData.qs_title
        this.fillRegionForm.options = this.qsData.qs_option
      }

      },
      methods: {
        handleChange() {
          this.ans = `${CodeToText[this.ans[0]]}/${CodeToText[this.ans[1]]}/${CodeToText[this.ans[2]]}`
        },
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

              let fr = {
                qs_id: this.qs_id,
                qs_order: this.qsIndex,   // Question order
                qs_number: this.qsKey,    // Question No.
                qs_title: this.fillRegionForm.title,
                qs_type: this.QS_TYPE.FILL_REGION.value,
                qs_option: this.fillRegionForm.options
              }
              this.$emit('add2Paper', fr)
            } else {
              return false
            }
          })
  
        },
        deleteForm(formName) {
          this.$emit('delForm')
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
  