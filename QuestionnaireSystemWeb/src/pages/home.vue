<template>
  <div>
    <div class="home-title">
      <div class="ht-1"><span>Efficient and convenient questionnaire system</span></div>
      <div class="ht-2"><span>Built-in a variety of questionnaire templates, concise and beautiful questionnaire editing page, complete and clear questionnaire collection statistics function, you deserve it</span></div>
      <el-button type="primary" style="width: 15%;height: 50px;background: #067bef;"
                 @click="$router.push({name: 'paper'})"><span style="font-size: larger">Get started&nbsp;&nbsp;<i
        style="font-weight: bolder" class="el-icon-right"></i></span>
      </el-button>
    </div>
    <div class="home-main">
      <el-image fit="contain" :src="img1"></el-image>
      <div class="hm-txt">
        <div class="hm-txt-1"><span>Tons of templates out of the box</span></div>
        <div class="hm-txt-2"><span>All users can create their own questionnaires as templates for others to use<br>All templates are free and open to all users</span></div>
        <div>
          <el-button type="info"
                     style="justify-content:center; margin-top: 20px;width: 50%;height: 50px;background: white;color: cornflowerblue"
                     @click="$router.push({name: 'model'})"><span style="font-size: larger">Browse templates&nbsp;&nbsp;<i
            style="font-weight: bolder" class="el-icon-right"></i></span>
          </el-button>
        </div>
      </div>
    </div>
    <div class="home-main">
      <div class="hm-txt">
        <div class="hm-txt-1"><span>A variety of question types are up to you</span></div>
        <div class="hm-txt-2"><span>There are two basic types of questions: multiple-choice and fill-in-the-blank<br>As well as a variety of personal information quick question types, no editing required, plug and play</span></div>
      </div>
      <el-image fit="contain" :src="img3"></el-image>
    </div>
    <div class="home-main">
      <el-image :src="img2"></el-image>
      <div class="hm-txt">
        <div class="hm-txt-1"><span>Intuitive operation and abundant functions</span></div>
        <div class="hm-txt-2"><span>You can manage your own questionnaires as you please<br>Preview, edit, publish, delete, and more</span></div>
      </div>
    </div>
    <div class="home-main">
      <div class="hm-txt">
        <div class="hm-txt-1"><span>All the data at a glance</span></div>
        <div class="hm-txt-2"><span>Provide a variety of statistical methods for different question types<br>There are tables for fill-in-the-blank and charts for selection, etc</span></div>
      </div>
      <el-carousel height="" style="width: 50%" :interval="2000" arrow="always">
        <el-carousel-item v-for="(item,index) in imgList" :key="index">
          <el-image fit="contain" :src="item.img"></el-image>
        </el-carousel-item>
      </el-carousel>
    </div>
    <div class="home-footer">
      <span class="hf-txt">The number of users of the platform has been reached<span class="hf-num">{{userCount}}</span>person-times<br>Total number of surveys<span class="hf-num">{{paperCount}}</span>We sincerely look forward to your joining!</span>
    </div>
  </div>
</template>

<script>
  export default {
    name: "home",
    data() {
      return {
        img1: require('../assets/2.png'),
        img2: require('../assets/1.png'),
        img3: require('../assets/6.png'),
        imgList: [
          {img: require('../assets/4.png')},
          {img: require('../assets/5.png')},
          {img: require('../assets/3.png')}
        ],
        userCount: '',
        paperCount: ''
      }
    },
    created() {
      this.$axios({
        method: 'get',
        url: '/user/count'
      }).then(({data}) => {
        this.userCount = data
      })

      this.$axios({
        method: 'get',
        url: '/paper/count'
      }).then(({data}) => {
        this.paperCount = data
      })

    }
  }
</script>

<style lang="scss" scoped>
  .home-title {
    padding-top: 5%;

    .ht-1 {
      font-size: 50px;
      font-weight: 700;
      padding-bottom: 20px;
      color: #303133;
    }

    .ht-2 {
      font-size: 25px;
      font-weight: 500;
      color: #99a9bf;
      padding-bottom: 40px;
    }
  }

  .home-main {
    width: 100%;
    /* height: 420px;
     line-height: 420px;*/
    display: flex;
    justify-content: space-around;
    margin-top: 100px;

    .hm-txt {

      display: flex;
      flex-direction: column;
      justify-content: center;

      .hm-txt-1 {
        font-weight: 600;
        font-size: 40px;
        padding-bottom: 20px;
      }

      .hm-txt-2 {
        font-size: 20px;
        font-weight: 500;
        color: #99a9bf;
      }

    }
  }

  .home-footer {
    margin-top: 100px;
    margin-bottom: 70px;
    height: 200px;
    //background: #1e649f;
    .hf-txt {
      color: #1e649f;
      font-size: 50px;
      font-weight: 600;
    }
    .hf-num {
      padding: 0 10px;
      color: #dd6161;
      font-size: 60px;
      font-weight: 700;
    }
  }
</style>
