<template>
    <div style="background: #e9eef3">
      <!--Page Header-->
      <el-row class="edit-top">
        <el-col :span="17" :offset="2" class="e-t-title">
          <el-page-header @back="goBack" content="Edit Questionnaire"></el-page-header>
        </el-col>
        <el-col :span="5">
          <el-button @click="finishEdit" type="success" size="small">
            <span class="e-t-btn-text"><i class="el-icon-finished"></i>&nbsp;Finished Editing</span>
          </el-button>
        </el-col>
      </el-row>
  
      <!--Page body-->
      <el-row :gutter="18">
        <!--List of topics-->
        <el-col :span="4" :offset="1">
          <ul class="edit-left">
            <li>
              <div class="e-l-title"><span>Choice Questions</span></div>
              <ul class="e-l-qs">
                <li><a @click="addSelectByRadio"><i class="el-icon-mouse"></i>&nbsp;Single Choice</a></li>
                <li><a @click="addSelectByMulti"><i class="el-icon-files"></i>&nbsp;Multiple Choice</a></li>
                <li><a @click="addSelectByDrop"><i class="el-icon-d-caret"></i>&nbsp;Drop-down Choice</a></li>
              </ul>
            </li>
            <el-divider></el-divider>
            <li>
              <div class="e-l-title"><span>Fill Questions</span></div>
              <ul class="e-l-qs">
                <li><a @click="addFillBySingle"><i class="el-icon-tickets"></i>&nbsp;Single Line</a></li>
                <li><a @click="addFillByMulti"><i class="el-icon-document-copy"></i>&nbsp;Multiple Line</a></li>
                <li><a @click="addFillByRegion"><i class="el-icon-map-location"></i>&nbsp;Region</a></li>
                <li><a @click="addFillByDate"><i class="el-icon-date"></i>&nbsp;Date</a></li>
              </ul>
            </li>
            <el-divider></el-divider>
            <li>
              <div class="e-l-title"><span>Personal Info</span></div>
              <ul class="e-l-qs">
                <li><a @click="addName"><i class="el-icon-user"></i>&nbsp;Name</a></li>
                <li><a @click="addNumber"><i class="el-icon-s-custom"></i>&nbsp;Number</a></li>
                <li><a @click="addGender"><i class="el-icon-male"></i>&nbsp;Gender</a></li>
                <li><a @click="addBirthday"><i class="el-icon-date"></i>&nbsp;Birthday</a></li>
                <li><a @click="addOrigin"><i class="el-icon-place"></i>&nbsp;Origin</a></li>
                <li><a @click="addPhone"><i class="el-icon-phone-outline"></i>&nbsp;Phone</a></li>
                <li><a @click="addEmail"><i class="el-icon-message"></i>&nbsp;Email</a></li>
              </ul>
            </li>
          </ul>
        </el-col>
  
        <!--Questionnaire main editing area-->
        <el-col v-loading="loading" :span="14">
          <div class="edit-main">
            <!--Questionnaire Title-->
            <div class="edit-main-title" @click="editTitle">
              <span>{{paper.title}}</span>
            </div>
            <el-divider></el-divider>
  
            <!--Questionnaire Content-->
            <div class="edit-main-content">
              <!--If there is no problem, a plus sign will be displayed.-->
              <div v-if="paper.qs_count === 0" class="emc-no-qs">
                <span><i class="el-icon-plus"></i></span>
              </div>
              <!--Traverse the components and add them to the questionnaire-->
              <div v-for="(qs,index) in qsList" :key="qs.key">
                <component
                  :is="qs.name"
                  :qsIndex="index+1"
                  :qsKey="qs.key"
                  :qsCount="qsList.length"
                  :qsData="paper.content[index]"
                  :qsEdit="$route.params.edit"
                  :paperId="$route.params.paperId"
                  :qsModel="$route.params.model"
                  :modelId="$route.params.modelId"
                  :qsPre="$route.params.pre"
                  ref="forms"
                  @delForm="delForm(qs.key)"
                  @add2Paper="addContent"
                  @qsMoveUP="moveUp([index+1,qs.key])"
                  @qsMoveDown="moveDown([index+1,qs.key])">
                </component>
            </div>
            </div>
            <el-divider></el-divider>
  
            <!--Conclusion of the questionnaire-->
            <div class="edit-main-footer" @click="editFooter">
              <span>{{paper.footer}}</span>
            </div>
  
            <!--Select the start and end time of the questionnaire-->
            <div class="edit-main-time">
              <div class="block">
                <el-date-picker
                  v-model="paper.start_time"
                  type="datetime"
                  placeholder="Select start time">
                </el-date-picker>
              </div>
              &nbsp;&nbsp;&nbsp;
              <span><i class="el-icon-d-arrow-right"></i></span>
              &nbsp;&nbsp;&nbsp;
              <div class="block">
                <el-date-picker
                  v-model="paper.end_time"
                  type="datetime"
                  placeholder="Select end time">
                </el-date-picker>
              </div>
            </div>
          </div>
        </el-col>
  
        <!--Questionnaire Outline-->
        <el-col :span="4">
          <div class="edit-right">
            <div class="e-l-title"><span>Questionnaire Outline</span></div>
            <div class="e-l-content">
              <div class="e-l-item" v-for="(qs,index) in curQsList" :key="index">
                <div>{{qs.qs_order}}.{{qs.qs_title}}<span style="font-weight: lighter; font-size: small">[{{getQsDesc(qs.qs_type)}}]</span></div>
              </div>
            </div>
          </div>
        </el-col>
      </el-row>

      <el-dialog
        title="Prompt"
        :visible.sync="dialogVisible"
        width="30%">
        <span>Please make sure that your questionnaire has been edited</span>
        <span slot="footer" class="dialog-footer">
          <el-button size="small" @click="dialogVisible = false">Cancel</el-button>
          <el-button size="small" type="primary" @click="savePaper">Save</el-button>
        </span>
      </el-dialog>
  
    </div>
  </template>
  
  <script>
    import SelectRadio from "../components/select-radio";
    import SelectMulti from "../components/select-multi";
    import SelectDrop from "../components/select-drop";
    import FillSingle from "../components/fill-single";
    import FillMulti from "../components/fill-multi";
    import FillDate from "../components/fill-date";
    import FillRegion from "../components/fill-region";
    import NameStr from "../components/shortcut/name";
    import Number from "../components/shortcut/number";
    import Birthday from "../components/shortcut/birthday";
    import Origin from "../components/shortcut/origin";
    import Phone from "../components/shortcut/phone";
    import Email from "../components/shortcut/email";
    import Gender from "../components/shortcut/gender";
    import moment from 'moment'

    export default {
      name: "paper-edit",
      components: {
        Gender, Email, Phone, Origin, Birthday, Number, NameStr,
        FillRegion, FillDate, FillMulti, FillSingle, SelectDrop, SelectRadio, SelectMulti
      },
      data() {
        return {
          loading: true,
          dialogVisible: false,
          qsList: [],   // List of questions (key, name)
          qs_key: 0,    // Question number (unique)
          paper: {
            paper_id: '',
            qs_count: 0,  // The number of questions in the questionnaire
            title: 'Questionnaire Title',
            content: [],
            footer: 'Thank you for participating in the questionnaire survey and wish you a happy life(●\'◡\'●)',
            start_time: '',
            end_time: ''
          }
        }
      },
      created() {

        if(this.$route.params.model === 'true') {
          let modelId = this.$route.params.modelId
          
          this.$axios({
            method: 'get',
            url: '/model/info/' + modelId
          }).then(({data}) => {
            console.log(data)
            this.createQsList(data)

            this.paper = data
            this.paper.start_time = ''
            this.paper.end_time = ''
          })
        }

        
        if (this.$route.params.edit === 'true') {
          let paperId = this.$route.params.paperId
          this.$axios({
            method: 'get',
            url: '/paper/info/' + paperId,
          }).then(({data}) => {
            
            this.createQsList(data)

            this.paper = data
            this.paper.start_time = data.start_time
            this.paper.end_time = data.end_time
          })
        }

        this.loading = false
      },
      computed: {
        curQsList() {
          return this.paper.content.sort((a, b) => a.qs_order - b.qs_order)
        }
      },
      methods: {
        goBack() {
          this.$router.push('/paper')
        },

        createQsList(data) {
          for (let i in data.content) {
            if (data.content[i].qs_type === this.QS_TYPE.SELECT_RADIO.value) this.addSelectByRadio()
            else if (data.content[i].qs_type === this.QS_TYPE.SELECT_MULTI.value) this.addSelectByMulti()
            else if (data.content[i].qs_type === this.QS_TYPE.SELECT_DROP.value) this.addSelectByDrop()
            else if (data.content[i].qs_type === this.QS_TYPE.FILL_SINGLE.value) this.addFillBySingle()
            else if (data.content[i].qs_type === this.QS_TYPE.FILL_MULTI.value) this.addFillByMulti()
            else if (data.content[i].qs_type === this.QS_TYPE.FILL_REGION.value) this.addFillByRegion()
            else if (data.content[i].qs_type === this.QS_TYPE.FILL_DATE.value) this.addFillByDate()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_NAME.value) this.addName()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_NUMBER.value) this.addNumber()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_PHONE.value) this.addPhone()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_EMAIL.value) this.addEmail()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_ORIGIN.value) this.addOrigin()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_BIRTHDAY.value) this.addBirthday()
            else if (data.content[i].qs_type === this.QS_TYPE.SHORTCUT_GENDER.value) this.addGender()
          }
        },

        savePaper() {
          this.dialogVisible = false
          this.paper.start_time = moment(this.paper.start_time).format('YYYY-MM-DD HH:mm:ss')
          this.paper.end_time = moment(this.paper.end_time).format('YYYY-MM-DD HH:mm:ss')
          console.log(this.paper)
          this.$axios({
            method: 'post',
            url: '/paper/save',
            data: this.paper
          }).then(() => {
            this.$router.push({name: 'paper'})
          })
        },

        needValidate(str, arr) {
          for (let a in arr)
            if (arr[a] === str) return true
          return false
        },

        finishEdit() {
          if (this.qsList.length === 0) {
            this.$message.warning("The questionnaire is empty and cannot be submitted")
            return false
          }

          const validateArray = ['SelectRadio', 'SelectMulti', 'SelectDrop', 'FillSingle', 'FillMulti', 'FillRegion', 'FillDate']
          for (let qs in this.qsList) {
            if (this.needValidate(this.qsList[qs].name, validateArray)) {
              if (this.$refs['forms'][qs].show) {
                this.$message.warning("The question has not been set up yet, please set it up first")
                return false
              }
            }
          }

          if (this.paper.start_time === '' || this.paper.end_time === '' || this.paper.start_time === undefined || this.paper.end_time === undefined) {
            this.$message.warning("Please select the start and end time of the questionnaire")
            return false
          }

          this.dialogVisible = true
        },


        // Returns the description numerically according to the question type
        getQsDesc(type) {
          const qst =  this.QS_TYPE;
          if(type === qst.SELECT_RADIO.value) return qst.SELECT_RADIO.desc
          else if(type === qst.SELECT_MULTI.value) return qst.SELECT_MULTI.desc
          else if(type === qst.SELECT_DROP.value) return qst.SELECT_DROP.desc
          else if(type === qst.FILL_SINGLE.value) return qst.FILL_SINGLE.desc
          else if(type === qst.FILL_MULTI.value) return qst.FILL_MULTI.desc
          else if(type === qst.FILL_REGION.value) return qst.FILL_REGION.desc
          else if(type === qst.FILL_DATE.value) return qst.FILL_DATE.desc
          else return 'Template Question'
        },

        // Add a title
        editTitle() {
          this.$prompt('Please enter a title', '', {
            confirmButtonText: 'Ok',
            cancelButtonText: 'Cancel',
            inputValue: this.paper.title,
            inputPattern: /\S+/,
            inputErrorMessage: 'Title cannot be empty'
          }).then(({value}) => {
            this.paper.title = value
          }).catch(() => {});
        },

        // Add/Edit Question
        addContent(data) {
          for (let index in this.paper.content) {
            if (this.paper.content[index].qs_number === data.qs_number) {
              this.paper.content[index].qs_order = data.qs_order
              this.paper.content[index].qs_title = data.qs_title
              this.paper.content[index].qs_type = data.qs_type
              this.paper.content[index].qs_option = data.qs_option
              return false
            }
          }
          this.paper.content.push(data)
        },

        // Add closing remarks
        editFooter() {
          this.$prompt('Please enter the closing remarks', '', {
            confirmButtonText: 'Ok',
            cancelButtonText: 'Cancel',
            inputType: 'textarea',
            inputValue: this.paper.footer,
            inputPattern: /\S+/,
            inputErrorMessage: 'Ending cannot be empty'
          }).then(({value}) => {
            this.paper.footer = value
          }).catch(() => {

          });
        },

        // Delete a question
        delForm(key) {

          for (let i in this.qsList)
            if (this.qsList[i].key === key) {
              this.qsList.splice(i, 1)
              this.paper.qs_count--
            }

          for (let i in this.paper.content)
            if (this.paper.content[i].qs_number === key)
              this.paper.content.splice(i, 1)

          let order = 0
          for (let i in this.qsList)
            for (let j in this.paper.content) {
              if (this.qsList[i].key === this.paper.content[j].qs_number)
                this.paper.content[j].qs_order = ++order
            }
        },

        // Swap elements of an array of objects
        swapArray(o, n) {
          let key = this.qsList[o].key
          let name = this.qsList[o].name
          this.qsList[o].key = this.qsList[n].key
          this.qsList[o].name = this.qsList[n].name
          this.qsList[n].key = key
          this.qsList[n].name = name
        },

        // Move Up
        moveUp(data) {
          let order = data[0]
          let number = data[1]

          this.swapArray(order - 1, order - 2)

          for (let i in this.paper.content)
            if (this.paper.content[i].qs_order === order - 1) this.paper.content[i].qs_order = order
          for (let i in this.paper.content)
            if (this.paper.content[i].qs_number === number) this.paper.content[i].qs_order = order - 1
        },

        // Move Down
        moveDown(data) {
          let order = data[0]
          let number = data[1]

          this.swapArray(order - 1, order)

          for (let i in this.paper.content)
            if (this.paper.content[i].qs_order === order + 1) this.paper.content[i].qs_order = order
          for (let i in this.paper.content)
            if (this.paper.content[i].qs_number === number) this.paper.content[i].qs_order = order + 1
        },
  
        // Add various components to the questionnaire
        // Single choice
        addSelectByRadio() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'SelectRadio'
          })
        },
        // Multiple choice
        addSelectByMulti() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'SelectMulti'
          })
        },
        // Drop-down choice
        addSelectByDrop() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'SelectDrop'
          })
        },
        // Single-line text
        addFillBySingle() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'FillSingle'
          })
        },
        // Multi-line text
        addFillByMulti() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'FillMulti'
          })
        },
        // Region
        addFillByRegion() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'FillRegion'
          })
        },
        // Date
        addFillByDate() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'FillDate'
          })
        },
        // Name
        addName() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'NameStr'
          })
        },
        // Number
        addNumber() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'Number'
          })
        },
        // Gender
        addGender() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'Gender'
          })
        },
        // Birthday
        addBirthday() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'Birthday'
          })
        },
        // Origin
        addOrigin() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'Origin'
          })
        },
        // Phone
        addPhone() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'Phone'
          })
        },
        // Email
        addEmail() {
          this.paper.qs_count++
          this.qs_key++
          this.qsList.push({
            key: this.qs_key,
            name: 'Email'
          })
        },
      }
    }
  </script>
  
  <style lang="scss" scoped>
    .el-row {
      margin: 0;
      padding: 0;
      width: 100%;
    }
  
    ul, li, a {
      margin: 0;
      padding: 0;
      list-style: none;
      text-decoration: none;
    }
  
    .el-divider--horizontal {
      margin: 10px 0;
    }
  
    .el-page-header {
      height: 60px;
      line-height: 60px;
  
      ::v-deep .el-page-header__content {
        font-weight: bolder;
        color: #d3dce6;
      }
    }
  
    .edit-top {
      height: 60px;
      line-height: 60px;
      margin-bottom: 20px;
      background: #1e649f;
      color: #d3dce6;
  
      .e-t-btn-text {
        i {
          font-size: 14px;
        }
  
        font-size: 14px;
      }
    }
  
    .edit-left {
      box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2), 0 6px 20px 0 rgba(0, 0, 0, 0.19);
      background: #f7f7f7;
      .e-l-title {
        text-align: center;
        padding: 10px 0;
  
        span {
          font-weight: bolder;
        }
      }
  
      .e-l-qs {
        margin: 0 10px;
  
        li {
          border-radius: 3px;
          padding: 2px 0;
  
          a, a:active, a:visited {
            display: block;
            color: #333333;
            border-radius: 10px;
            padding: 2px;
          }
  
          a:hover {
            i {
              font-weight: bold;
            }
  
            font-weight: bold;
            background-color: cornflowerblue;
            color: #d3dce6;
            cursor: pointer;
          }
        }
      }
    }
  
    .edit-main {
      box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2), 0 6px 20px 0 rgba(0, 0, 0, 0.19);
      height: calc(100vh - 80px);
      overflow: auto;
      overflow-x: hidden;
      background: #f7f7f7;
  
      .edit-main-title {
        text-align: center;
        padding: 10px 0;
  
        span {
          font-weight: bolder;
          font-size: larger;
        }
      }
  
      .edit-main-title:hover {
        background: #f7f7f7;
        cursor: pointer;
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
        padding: 10px 0;
        margin-bottom: 20px;
      }
  
      .edit-main-footer:hover {
        background: #f7f7f7;
        cursor: pointer;
      }
  
      .edit-main-time {
        display: flex;
        justify-content: center;
        height: 40px;
        line-height: 40px;
        margin-top: 10px;
        margin-bottom: 50px;
      }
    }
  
    .edit-right {
      box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2), 0 6px 20px 0 rgba(0, 0, 0, 0.19);
      height: 570px;
      overflow: auto;
      overflow-x: hidden;
      background: #f7f7f7;
  
      .e-l-title {
        text-align: center;
        padding: 10px 0;
  
        span {
          font-weight: bolder;
        }
      }
  
      .e-l-content {
        margin: 0 5px;
  
        .e-l-item {
          padding: 5px 0;
        }
      }
    }
  </style>
  