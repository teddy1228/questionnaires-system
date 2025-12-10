<template>
    <div style="background: #e9eef3">
      
      <el-row class="edit-top">
        <el-col :span="16" :offset="2" class="e-t-title">
          <el-page-header @back="goBack" content="Preview Questionnaire"></el-page-header>
        </el-col>
      </el-row>
  
      <el-row>
        
        <el-col v-loading="loading" :span="14" :offset="5">
  
          <div class="edit-main">
            
            <div class="edit-main-title">
              <span>{{paperInfo.title}}</span>
            </div>
            <el-divider></el-divider>
  
            
            <div class="edit-main-content">
             
              <div v-for="(qs,index) in preQsList" :key="qs.key">
                <component
                  :is="qs.name"
                  :popStop="true"
                  :qsIndex="index+1"
                  :qsKey="qs.key"
                  :qsData="paperInfo.content[index]"
                  :qsPre="$route.params.pre"
                  :qsCount="preQsList.length">
                </component>
              </div>
            </div>
            <el-divider></el-divider>
  
            <div class="edit-main-footer">
              <span>{{paperInfo.footer}}</span>
            </div>
  
          </div>
        </el-col>
      </el-row>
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
  
    export default {
      name: "paper-view",
      components: {
        Gender, Email, Phone, Origin, Birthday, Number, NameStr,
        FillRegion, FillDate, FillMulti, FillSingle, SelectDrop, SelectRadio, SelectMulti
      },
      data() {
        return {
          loading: true,
          goBackFlag: true,
          preQsList: [],
          paperInfo: {
            paper_id: '',
            qs_count: 0,  
            title: 'Questionnaire Title',
            content: [],
            footer: 'Thank you for participating in the questionnaire survey and wish you a happy life(●\'◡\'●)',
            start_time: '',
            end_time: ''
          }
        }
      },
      created() {
  
        this.paperInfo = this.$route.params.paperInfo;
        this.preQsList = this.$route.params.preQsList;
        this.paperInfo.content.sort(function (a, b) { return a.qs_order - b.qs_order; })
  
        console.log(this.paperInfo.content)
        console.log(this.preQsList)
        this.loading = false
      },
      methods: {
        goBack() {
            this.$router.go(-1)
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
  
    ul, li, a {
      margin: 0;
      padding: 0;
      list-style: none;
      text-decoration: none;
    }
  
    ::v-deep .el-divider--horizontal {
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
      }
    }
  
  </style>
  