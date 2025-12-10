<template>
    <div>
      <el-row class="edit-top">
        <el-image
          class="logo"
          style="height: 50px;width: 100px"
          fit="fill"
          :src="logo">
        </el-image>
        <span>Fill Questionnaire</span>
        <el-button class="btn" type="success" :disabled="flag" @click="postPaper">Submit</el-button>
      </el-row>
  
      <el-row>
        <el-col v-loading="loading" :span="14" :offset="5">
          <div v-if="!submit" class="edit-main">
            
            <div class="edit-main-title">
              <span>{{paper.title}}</span>
            </div>
            <el-divider></el-divider>
  
            <div class="edit-main-content">
              
              <div v-for="(qs,index) in qsList" :key="qs.key">
                <component
                  :is="qs.name"
                  :popStop="true"
                  :qsIndex="index+1"
                  :qsKey="qs.key"
                  :qsData="paper.content[index]"
                  :qsPre="'true'"
                  :qsCount="qsList.length"
                  ref="qs">
                </component>
              </div>
            </div>
            <el-divider></el-divider>
  
            <div class="edit-main-footer">
              <span>{{paper.footer}}</span>
            </div>
          </div>
  
          <div v-if="submit" class="edit-submit">
            <div class="edit-txt"><span>Your questionnaire has been submitted successfully!</span></div>
            <div class="edit-btn">
              <el-button @click="$router.push('/')" type="success" style="width: 200px;height: 50px;">
              <span style="font-size: larger">Return to the home&nbsp;&nbsp;<i
                style="font-weight: bolder" class="el-icon-right"></i>
              </span>
              </el-button>
            </div>
          </div>
        </el-col>
      </el-row>
    </div>
  </template>
  
  <script>
    import Gender from "../components/shortcut/gender";
    import Email from "../components/shortcut/email";
    import Phone from "../components/shortcut/phone";
    import Origin from "../components/shortcut/origin";
    import Birthday from "../components/shortcut/birthday";
    import Number from "../components/shortcut/number";
    import NameStr from "../components/shortcut/name";
    import FillRegion from "../components/fill-region";
    import FillDate from "../components/fill-date";
    import FillMulti from "../components/fill-multi";
    import FillSingle from "../components/fill-single";
    import SelectDrop from "../components/select-drop";
    import SelectRadio from "../components/select-radio";
    import SelectMulti from "../components/select-multi";
  
    export default {
      name: "paper-fill",
      props: ['id'],
      components: {
        Gender, Email, Phone, Origin, Birthday, Number, NameStr,
        FillRegion, FillDate, FillMulti, FillSingle, SelectDrop, SelectRadio, SelectMulti
      },
      data() {
        return {
          submit: false,
          logo: require('../assets/logo.png'),
          loading: true,
          flag: false,
          qsList: [],
          paper: {
            paper_id: '',
            qs_count: 0, 
            title: 'Questionnaire Title',
            content: [],
            footer: 'Thank you for participating in the questionnaire survey and wish you a happy life(●\'◡\'●)',
            start_time: '',
            end_time: ''
          },
          answer: [/*{
            qs_id: '',
            qs_type: '',
            qs_option: []
          }*/]
        }
      },
      created() {
        this.paper = ''
        this.qsList = []
        this.$axios({
          method: 'get',
          url: '/paper/info/fill/' + this.id,
        }).then((res) => {
          const {code,msg,data} = res
  
          if(code === 500) {
            this.$message.error(msg)
            this.submit = true
            this.flag = true
          }
          else {
            const {content} = data
            for (let i in content) {
              if (content[i].qs_type === this.QS_TYPE.SELECT_RADIO.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'SelectRadio'
              })
              if (content[i].qs_type === this.QS_TYPE.SELECT_MULTI.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'SelectMulti'
              })
              if (content[i].qs_type === this.QS_TYPE.SELECT_DROP.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'SelectDrop'
              })
              if (content[i].qs_type === this.QS_TYPE.FILL_SINGLE.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'FillSingle'
              })
              if (content[i].qs_type === this.QS_TYPE.FILL_MULTI.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'FillMulti'
              })
              if (content[i].qs_type === this.QS_TYPE.FILL_DATE.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'FillDate'
              })
              if (content[i].qs_type === this.QS_TYPE.FILL_REGION.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'FillRegion'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_NAME.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'NameStr'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_NUMBER.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'Number'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_GENDER.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'Gender'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_BIRTHDAY.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'Birthday'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_ORIGIN.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'Origin'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_PHONE.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'Phone'
              })
              if (content[i].qs_type === this.QS_TYPE.SHORTCUT_EMAIL.value) this.qsList.push({
                key: content[i].qs_order,
                name: 'Email'
              })
            }
            this.paper = data
          }
        })
        this.loading = false
      },
      methods: {
        validFill() {
          for (let i in this.qsList)
            if (this.$refs['qs'][i].ans === '' || this.$refs['qs'][i].ans === undefined)
              return false
          return true
        },
        postPaper() {
          if (!this.validFill()) {
            this.$message.warning("Please fill out the full questionnaire!")
            return false
          }
          for (let i in this.qsList) {
            let ans = {
              qs_id: this.paper.content[i].qs_id,
              qs_type: this.paper.content[i].qs_type,
              qs_option: JSON.stringify(this.$refs['qs'][i].ans)
            }
            this.answer.push(ans)
          }
          console.log(this.answer)
          this.$axios({
            method: 'post',
            url: '/paper/save/answer/' + this.id,
            data: this.answer
          }).then(() => {
            this.flag = true
            this.submit = true
          })
        }
  
      }
    }
  </script>
  
  <style lang="scss" scoped>
    .el-row {
      margin: 0;
      padding: 0;
      width: 100%;
    }
  
    ul, li, a, h1, h2, h3 {
      margin: 0;
      padding: 0;
      list-style: none;
      text-decoration: none;
    }
  
    .el-divider--horizontal {
      margin: 10px 0;
    }
  
    .edit-top {
      height: 60px;
      line-height: 60px;
      margin-bottom: 20px;
      background: #1e649f;
      color: #d3dce6;
      text-align: center;
  
      .logo {
        float: left;
        margin-top: 5px;
        margin-left: 30px;
      }
  
      span {
        font-size: larger;
        font-weight: bolder;
      }
  
      .btn {
        float: right;
        margin-top: 10px;
        margin-right: 50px;
      }
    }
  
    .edit-main {
      box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2), 0 6px 20px 0 rgba(0, 0, 0, 0.19);
      height: calc(100vh - 80px);
      overflow: auto;
      overflow-x: hidden;
  
      .edit-main-title {
        text-align: center;
        padding: 20px 0;
  
        span {
          font-weight: bolder;
          font-size: larger;
        }
      }
  
      .edit-main-content {
        .emc-no-qs {
          margin: auto;
          width: 400px;
          height: 40px;
          line-height: 40px;
          border: 1px dashed;
          text-align: center;
  
          span i {
            font-size: larger;
            font-weight: bolder;
          }
        }
      }
  
      .edit-main-footer {
        text-align: center;
        padding: 20px 0;
        margin-bottom: 30px;
      }
    }
  
    .edit-submit {
  
      .edit-txt {
        text-align: center;
        margin: 100px 0;
  
        span {
          font-size: 40px;
          font-weight: 500;
        }
      }
  
      .edit-btn {
        text-align: center;
      }
    }
  </style>
  