<template>
  <div>
    <el-row :gutter="20">

      <!--Left navigation-->
      <el-col :span="6" class="left-all">
        <div class="left-all-div">
          <el-button type="primary" style="width: 250px;height: 50px" @click="$router.push({name: 'paper-edit'})">
          <span class="left-word">
            <i class="el-icon-plus"></i>&nbsp;&nbsp;Create Questionnaire
          </span>
          </el-button>
          <div class="left-nav">
            <ul>
              <li><a @click="searchPaperByStatus(0)"><i class="myi el-icon-tickets"></i>&nbsp;All Questionnaires</a></li>
              <li><a @click="searchPaperByStatus(1)"><i class="myi el-icon-document-checked"></i>&nbsp;Questionnaire Published</a></li>
              <li><a @click="searchPaperByStatus(2)"><i class="myi el-icon-edit-outline"></i>&nbsp;Draft Box</a></li>
              <li><a @click="searchPaperByStatus(3)"><i class="myi el-icon-delete"></i>&nbsp;Recycle Bin</a></li>
            </ul>
          </div>
        </div>
      </el-col>

      <!--Questionnaire list on the right-->
      <el-col :span="17" class="main-all">
        <div class="main-top">
          <h2>Questionnaire List</h2>
          <el-input
            style="width: 300px"
            placeholder="Search Questionnaire"
            v-model="search_text" 
            @keyup.enter.native="searchPaperByTitle(0)">
            <i slot="prefix" @click="searchPaperByTitle(0)" class="el-input__icon el-icon-search"></i>
            <i v-if="search_text!==''" slot="suffix" @click="searchPaperByTitle(1)" 
            class="el-input__icon el-icon-circle-close"></i>
          </el-input>
        </div>
        <div v-loading="loading" class="main-content">
          <div v-if="papers.length === 0" align="center">
            <el-empty description="No Questionnaire Yet!"></el-empty>
          </div>
          <el-card v-for="(paper,index) in paperList" :key="index" shadow="hover" class="box-card"
                   :body-style="{padding: '12px'}">
            <div class="card-top">
              <el-tooltip content="Preview Questionnaire" placement="left" effect="light">
                <span style="text-align:left;font-weight: 500;font-size: 16px;cursor: pointer;width: 350px;overflow: hidden;">
                  <a @click="prePaper(paper.id)">{{paper.paperTitle}}</a></span>
              </el-tooltip>
              <span style="font-size: small">
                <span>QID: {{paper.id}}</span>
                <el-divider direction="vertical"></el-divider>
                <span>Number: {{paper.ansPapers}}</span>
                <el-divider direction="vertical"></el-divider>
                <span>CreateAt: {{paper.createTime}}</span>
                <el-divider direction="vertical"></el-divider>

                <el-tag v-if="paper.paperStatus==1" type="success" size="mini">Published</el-tag>
                <el-tag v-if="paper.paperStatus==0" type="warning" size="mini">Unpublished</el-tag>
                <el-tag v-if="paper.paperStatus==2" type="danger" size="mini">Over</el-tag>
              </span>
            </div>
            <el-divider></el-divider>
            <div class="card-content">
              <div>
                <el-dropdown @command="sendPaper" trigger="click">
                <span class="el-dropdown-link">
                  Send<i class="el-icon-arrow-down el-icon--right"></i>
                </span>
                  <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item :command="beforeSendPaper(paper.paperStatus, paper.id, '1')">Link</el-dropdown-item>
                    <el-dropdown-item :command="beforeSendPaper(paper.paperStatus, paper.id, '2')">QR code
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </el-dropdown>
                <el-divider direction="vertical"></el-divider>
                <el-dropdown @command="PaperHandle" trigger="click">
                <span class="el-dropdown-link">
                  Operational<i class="el-icon-arrow-down el-icon--right"></i>
                </span>
                  <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item :command="beforeDataHandle(paper.paperStatus, paper.id, paper.ansPapers, '2')">Create as template
                    </el-dropdown-item>
                    <el-dropdown-item :command="beforeDataHandle(paper.paperStatus, paper.id, paper.ansPapers, '1')">Export to Word
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </el-dropdown>
                <el-divider direction="vertical"></el-divider>
                <el-dropdown @command="DataHandle" trigger="click">
                <span class="el-dropdown-link">
                  Browse the answers<i class="el-icon-arrow-down el-icon--right"></i>
                </span>
                  <el-dropdown-menu slot="dropdown">
                    <el-dropdown-item :command="beforeDataHandle(paper.paperStatus, paper.id, paper.ansPapers, '1')">
                      Export to Excel
                    </el-dropdown-item>
                    <el-dropdown-item :command="beforeDataHandle(paper.paperStatus, paper.id, paper.ansPapers, '2')">
                      Statistics
                    </el-dropdown-item>
                  </el-dropdown-menu>
                </el-dropdown>
              </div>
              <div>
                <el-button @click="stopPaper(paper.id)" v-if="QS_TYPE.IS_PUBLIC.value===paper.paperStatus"
                 type="warning" size="mini">Stop
                </el-button>
                <el-button @click="beforePublicPaper(paper.id, paper.paperStatus)" v-else 
                  type="primary" size="mini">Release
                </el-button>
                <el-button @click="editPaper(paper.id, paper.paperStatus)" type="success" size="mini">Edit</el-button>
                <el-button @click="deletePaper(paper.id)" type="danger" size="mini">Delete</el-button>
              </div>
            </div>
          </el-card>
        </div>
      </el-col>
    </el-row>

    <el-dialog
      title="Questionnaire Link"
      :visible.sync="LinkDialogVisible"
      width="30%"
      append-to-body
      center>
      <div style="display: flex;justify-content: center">
        <span>{{paperLink}}</span>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="warning" size="mini" id="linkBtn" :data-clipboard-text="paperLink"
                   @click="copyAndClose">copyAndClose</el-button>
      </span>
    </el-dialog>

    <el-dialog
      title="QR code"
      :visible.sync="QRCodeDialogVisible"
      width="30%"
      append-to-body
      center>
      <div style="display: flex;justify-content: center">
        <span id="qrCode" ref="qrCodeUrl"></span>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="warning" size="mini" @click="QRCodeDialogVisible = false">Close</el-button>
      </span>
    </el-dialog>

    <el-dialog
      title="Create as template"
      :visible.sync="dialogFormVisible"
      width="45%"
      append-to-body>
      <el-form ref="modelForm" :rules="rules" :model="modelForm">
        <el-form-item label="Questionnaire description" prop="desc">
          <el-input
            label-width="20%"
            style="width: 80%"
            type="textarea"
            :autosize="{ minRows: 3, maxRows: 10}"
            v-model="modelForm.desc">
          </el-input>
        </el-form-item>
        <el-form-item label="Questionnaire tag" prop="tags">
          <el-select
            label-width="20%"
            style="width: 80%"
            v-model="modelForm.tags"
            multiple
            filterable
            allow-create
            default-first-option
            placeholder="Please select the Questionnaire tag">
            <el-option
              v-for="item in tagOpts"
              :key="item.value"
              :label="item.label"
              :value="item.value">
            </el-option>
          </el-select>
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button @click="dialogFormVisible = false">Cancel</el-button>
        <el-button type="primary" @click="createPaper2Model('modelForm')">Ok</el-button>
      </div>
    </el-dialog>

    <el-dialog
      title="Update Questionnaire Deadline"
      :visible.sync="DateDialogVisible"
      width="30%"
      append-to-body
      center>
      <div style="padding-bottom: 20px;color: #dd6161;text-align: center;"><span>Your survey deadline has expired, please update the deadline before publishing</span></div>
      <div style="display: flex;justify-content: center">
        <el-date-picker
          v-model="updateEndTime"
          type="datetime"
          value-format="yyyy-MM-dd HH:mm:ss"
          :picker-options="pickerOption"
          placeholder="Select a due date time">
        </el-date-picker>
      </div>
      <span slot="footer" class="dialog-footer">
        <el-button type="success" size="small" @click="submitAndPublic">Submit and publish</el-button>
      </span>
    </el-dialog>

  </div>
</template>

<script>
  import QRCode from 'qrcodejs2'
  import Clipboard from "clipboard"

  export default {
    name: "paper",
    components: {},
    data() {
      return {
        loading: false,
        DateDialogVisible: false,
        dialogFormVisible: false,
        LinkDialogVisible: false,
        QRCodeDialogVisible: false,
        curPaperId: '',  // Questionnaire ID currently to be modified
        search_text: '',
        updateEndTime: '',
        modelForm: {
          paperId: '',
          user: '',
          desc: '',
          tags: []
        },
        tagOpts: [/*{value: 'v', label: 'v'}*/],
        rules: {
          desc: [
            {required: true, message: 'Please enter a description of the questionnaire', trigger: 'blur'}
          ],
          tags: [
            {required: true, message: 'Please select the Questionnaire tab', trigger: 'change'}
          ]
        },
        papers: [],
      }
    },
    created() {
      this.$axios({
        method: 'get',
        url: '/paper/list/' + localStorage.getItem("id"),
      }).then(({data}) => {
        this.papers = data || []
        this.loading = false
      })
    },
    computed: {
      paperList() {
        return this.papers.sort((a, b) => {
          return a.paperStatus - b.paperStatus
        })
      }
    },
    methods: {

      createPaper2Model(formName) {

        this.$refs[formName].validate((valid) => {
          if (valid) {

            console.log(this.modelForm)

            this.dialogFormVisible = false
            this.$axios({
              method: 'post',
              url: '/model/create',
              data: this.modelForm
            }).then(() => {
              this.$refs['modelForm'].resetFields()
            })
          } else {
            return false
          }
        })

      },

      submitAndPublic() {

        if (this.updateEndTime === '' || this.updateEndTime === undefined) {
          this.$message.warning("Please select the deadline")
          return false
        }

        this.$axios({
          method: 'put',
          url: "/paper/update/end/" + this.curPaperId,
          params: {
            endTime: this.updateEndTime
          }
        }).then(() => {
          this.DateDialogVisible = false
          this.updateEndTime = ''
          this.publicPaper(this.curPaperId)
        })
      },

      beforeSendPaper(status, paperId, command) {
        return {
          'paperId': paperId,
          'status': status,
          'command': command
        }
      },

      sendPaper(command) {
        if (command.status === this.QS_TYPE.UN_PUBLIC.value) {
          this.$message.warning("The questionnaire is not published and cannot be sent")
          return false
        }
        if (command.status === this.QS_TYPE.IS_STOP.value) {
          this.$message.warning("The questionnaire is closed and cannot be sent")
          return false
        }
        this.paperLink = `${this.QS_TYPE.DEV_URL}:8080/paper/fill/${command.paperId}`
        // this.paperLink = `${this.QS_TYPE.PRO_URL}/paper/fill/${command.paperId}`
        switch (command.command) {
          case '1':
            this.LinkDialogVisible = true
            break
          case '2': {
            this.$nextTick(() => {
              document.getElementById("qrCode").innerHTML = "";
              new QRCode(this.$refs.qrCodeUrl, {
                text: this.paperLink,
                width: 100,
                height: 100,
                colorDark: "black",
                colorLight: "white",
              });
            })
            this.QRCodeDialogVisible = true
            break
          }
        }
      },

      copyAndClose() {
        let clipboard = new Clipboard("#linkBtn");

        clipboard.on("success", (e) => {
          this.$message.success('Copy success');
          clipboard.destroy();
        });
        this.LinkDialogVisible = false
      },

      beforeDataHandle(status, paperId, ansPapers, command) {
        return {
          'status': status,
          'paperId': paperId,
          'ansPapers': ansPapers,
          'command': command
        }
      },

      DataHandle(command) {
        if (command.status === this.QS_TYPE.UN_PUBLIC.value) {
          this.$message.warning("The questionnaire is not published and cannot be viewed")
          return false
        }

        if (command.ansPapers === 0) {
          this.$message.warning("No one has answered the questionnaire yet")
          return false
        }

        switch (command.command) {
          case '1': {
            this.$axios({
              method: 'get',
              url: '/file/excel/out/' + command.paperId,
              responseType: 'blob'
            }).then((res) => {
              let url = window.URL.createObjectURL(new Blob([res]));
              let link = document.createElement('a');
              link.style.display = 'none';
              link.href = url;
              link.download = command.paperId + "_data.xlsx"
              document.body.appendChild(link)
              link.click()
              URL.revokeObjectURL(link.href)
              document.body.removeChild(link)
            })
            break
          }
          case '2': {
            this.$router.push({
              name: 'paper-analyse',
              params: {
                id: command.paperId
              }
            })
            break
          }
        }
      },

      PaperHandle(command) {
        switch (command.command) {
          case '1': {
            this.$axios({
              method: 'get',
              url: '/file/word/out/' + command.paperId,
              responseType: 'blob'
            }).then((res) => {
              let url = window.URL.createObjectURL(new Blob([res]));
              let link = document.createElement('a');
              link.style.display = 'none';
              link.href = url;
              link.download = command.paperId + "_model.docx"
              document.body.appendChild(link)
              link.click()
              URL.revokeObjectURL(link.href) 
              document.body.removeChild(link)
            })
            break
          }
          case '2': {
            this.dialogFormVisible = true
            this.modelForm.paperId = command.paperId
            this.modelForm.user = localStorage.getItem("user")
            break
          }
        }
      },

      publicPaper(paperId) {
        this.$axios({
          method: 'put',
          url: '/paper/update/status/' + paperId,
          params: {
            status: this.QS_TYPE.IS_PUBLIC.value
          }
        }).then(() => {
          this.$axios({
            method: 'get',
            url: '/paper/list/' + localStorage.getItem("id"),
          }).then(({data}) => {
            this.papers = data || []
          })
        })
      },

      beforePublicPaper(paperId, status) {
        this.$axios({
          method: 'get',
          url: '/paper/get/end/flag/' + paperId
        }).then(({data}) => {
          if (data === true) {
            this.DateDialogVisible = true
            this.curPaperId = paperId
          } else {
            this.publicPaper(paperId)
          }
        })
      },
      stopPaper(paperId) {
        this.$axios({
          method: 'put',
          url: '/paper/update/status/' + paperId,
          params: {
            status: this.QS_TYPE.IS_STOP.value
          }
        }).then(() => {
          this.$axios({
            method: 'get',
            url: '/paper/list/' + localStorage.getItem("id"),
          }).then(({data}) => {
            this.papers = data || []
          })
        })
      },

      editPaper(paperId, status) {
        console.log(status)

        if (status === this.QS_TYPE.IS_PUBLIC.value) {
          this.$message.warning("The questionnaire has been published and cannot be edited")
          return false
        }

        if (status === this.QS_TYPE.IS_STOP.value) {
          this.$message.warning("The questionnaire is closed and cannot be edited")
          return false
        }

        this.$router.push({
          name: 'paper-edit',
          params: {'edit': 'true', 'paperId': paperId}
        })
      },

      deletePaper(paperId) {
        this.$confirm('This operation will permanently delete all data for the questionnaire, should you continue?', 'Prompt', {
          confirmButtonText: 'OK',
          cancelButtonText: 'Cancel',
          type: 'warning'
        }).then(() => {
          this.$axios({
            method: 'delete',
            url: '/paper/del/' + paperId
          }).then(() => {
            this.$axios({
              method: 'get',
              url: '/paper/list/' + localStorage.getItem("id"),
            }).then(({data}) => {
              this.papers = data || []
            })
          })

        }).catch(() => {
          this.$message.info('Cancel deletion')
        });
      },
      
      searchPaperByStatus(flag) {
        switch (flag) {
          case 0: {
            this.$axios({
              method: 'get',
              url: '/paper/list/' + localStorage.getItem("id"),
            }).then(({data}) => {
              this.papers = data || []
            })
            break
          }
          case 1: {
            this.$axios({
              method: 'get',
              url: '/paper/list/status/' + localStorage.getItem("id"),
              params: {
                status: this.QS_TYPE.IS_PUBLIC.value
              }
            }).then(({data}) => {
              this.papers = data || []
            })
            break
          }
          case 2: {
            this.$axios({
              method: 'get',
              url: '/paper/list/status/' + localStorage.getItem("id"),
              params: {
                status: this.QS_TYPE.UN_PUBLIC.value
              }
            }).then(({data}) => {
              this.papers = data || []
            })
            break
          }
          case 3: {
            this.$axios({
              method: 'get',
              url: '/paper/list/status/' + localStorage.getItem("id"),
              params: {
                status: this.QS_TYPE.IS_STOP.value
              }
            }).then(({data}) => {
              this.papers = data || []
            })
            break
          }
        }
      },

      searchPaperByTitle(flag) {
        if (flag) {
          this.search_text = ''
          this.$axios({
            method: 'get',
            url: '/paper/list/' + localStorage.getItem("id"),
          }).then(({data}) => {
            this.papers = data || []
          })
        } else {
          this.$axios({
            method: 'get',
            url: '/paper/list/title/' + localStorage.getItem("id"),
            params: {
              cond: this.search_text
            }
          }).then(({data}) => {
            this.papers = data || []
          })
        }
      },

      prePaper(paperId) {
        this.$axios({
          method: 'get',
          url: '/paper/info/' + paperId,
        }).then(({data}) => {
          const {content} = data
          let qsList = []
          for (let i in content) {
            if (content[i].qs_type === this.QS_TYPE.SELECT_RADIO.value) qsList.push({
              key: content[i].qs_order,
              name: 'SelectRadio'
            })
            if (content[i].qs_type === this.QS_TYPE.SELECT_MULTI.value) qsList.push({
              key: content[i].qs_order,
              name: 'SelectMulti'
            })
            if (content[i].qs_type === this.QS_TYPE.SELECT_DROP.value) qsList.push({
              key: content[i].qs_order,
              name: 'SelectDrop'
            })
            if (content[i].qs_type === this.QS_TYPE.FILL_SINGLE.value) qsList.push({
              key: content[i].qs_order,
              name: 'FillSingle'
            })
            if (content[i].qs_type === this.QS_TYPE.FILL_MULTI.value) qsList.push({
              key: content[i].qs_order,
              name: 'FillMulti'
            })
            if (content[i].qs_type === this.QS_TYPE.FILL_DATE.value) qsList.push({
              key: content[i].qs_order,
              name: 'FillDate'
            })
            if (content[i].qs_type === this.QS_TYPE.FILL_REGION.value) qsList.push({
              key: content[i].qs_order,
              name: 'FillRegion'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_NAME.value) qsList.push({
              key: content[i].qs_order,
              name: 'NameStr'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_NUMBER.value) qsList.push({
              key: content[i].qs_order,
              name: 'Number'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_GENDER.value) qsList.push({
              key: content[i].qs_order,
              name: 'Gender'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_BIRTHDAY.value) qsList.push({
              key: content[i].qs_order,
              name: 'Birthday'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_ORIGIN.value) qsList.push({
              key: content[i].qs_order,
              name: 'Origin'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_PHONE.value) qsList.push({
              key: content[i].qs_order,
              name: 'Phone'
            })
            if (content[i].qs_type === this.QS_TYPE.SHORTCUT_EMAIL.value) qsList.push({
              key: content[i].qs_order,
              name: 'Email'
            })
          }
          this.$router.push({
            name: 'paper-view',
            params: {paperInfo: data, preQsList: qsList, pre: 'true'}
          })
        })
      },
    }
  }
</script>

<style lang="scss" scoped>
  .el-dropdown-link {
    cursor: pointer;
  }

  .left-word {
    i {
      font-weight: bolder;
    }

    font-weight: bolder;
    font-size: larger;
  }

  .left-nav {
    margin-top: 20px;

    ul {
      list-style: none;
      margin: 0 auto;
      padding: 0;
      width: 250px;

      li {
        text-align: left;
        cursor: pointer;

        a, a:visited {
          background-color: #f7f7f7; 
          border: 1px #E9EEF3 solid; 
          color: #333333; 
          display: block; 
          line-height: 40px; 
          padding: 4px 20px; 
          text-decoration: none; 
          white-space: nowrap;
        }
      }
    }
  }

  .left-nav ul li a:hover {
    background-color: #f0f0f0; 
    font-weight: bold;
    text-decoration: none; 
    .myi {
      font-weight: bold;
    }
  }


  .main-top {
    h2 {
      margin: 0;
      padding: 0;
    }

    display: flex;
    justify-content: space-between;
    margin-bottom: 20px;
    height: 50px;
    line-height: 50px;
  }

  .el-divider--horizontal {
    margin: 12px 0;
  }

  .main-content {
    .box-card {
      margin-bottom: 15px;

      .card-top {
        display: flex;
        justify-content: space-between;
        height: 32px;
        line-height: 32px;

        a, a:active, a:visited {
          text-decoration: none;
          color: #333333;
        }

        a:hover {
          color: #1e649f;
        }
      }

      .card-content {
        display: flex;
        justify-content: space-between;
        height: 30px;
        line-height: 30px;
      }
    }
  }
</style>
