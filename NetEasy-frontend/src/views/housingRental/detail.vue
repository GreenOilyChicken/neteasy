<template>
  <div class="appContainer">
    <div class="divider"></div>
    <el-breadcrumb separator=">">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/property-rent' }"
        >房屋租赁</el-breadcrumb-item
      >
      <el-breadcrumb-item>详情</el-breadcrumb-item>
    </el-breadcrumb>
    <div style="display: flex; justify-content: space-between">
      <div class="detailLeft">
        <h1
          style="
            word-break: break-word;
            text-align: left;
            font-size: 28px;
            font-weight: bold;
            color: rgb(38, 38, 38);
            margin-bottom: 0px;
            padding: 10px 10px 15px 0px;
          "
        >
          {{ housingRental.title }}
        </h1>
        <div class="detailInfo">
          <div>
            <span>发布：{{ housingRental.createTime }}</span>
            <span>更新：{{ housingRental.updateTime }}</span>
            <span
              ><el-icon><View /></el-icon> {{ housingRental.viewCount }}</span
            >
            <span
              ><el-icon><ChatDotSquare /></el-icon>
              {{ housingRental.commentCount }}</span
            >
          </div>
          <span style="font-size: 18px; color: #555; cursor: pointer"
            ><el-icon><Star /></el-icon> 收藏</span
          >
        </div>
        <div class="detailContent">
          <el-image
            style="width: 100%; height: 500px"
            :src="housingRental.cover"
            fit="cover"
            :preview-src-list="housingRental.banner"
          ></el-image>
          <div class="detailData">
            <div class="header">
              <img class="avatar" :src="housingRental.userAvatar" alt="" />
              <div class="userInfo">
                <a style="font-size: 14px; color: rgb(66, 130, 217)">{{
                  housingRental.createByName
                }}</a>
                <div>
                  <span style="font-weight: 400"
                    >注册时间： {{ housingRental.registerTime }}</span
                  >
                </div>
              </div>
              <el-button
                style="
                  background-color: #5581dc;
                  color: #fff;
                  padding: 0 30px;
                  float: right;
                  border-radius: 0;
                "
                >私信</el-button
              >
            </div>
            <hr
              style="
                width: 709px;
                margin: 12px 30px;
                color: rgb(221, 221, 221);
                border: 0;
                border-top: 1px solid rgba(0, 0, 0, 0.1);
              "
            />
            <div class="detailForm">
              <div class="detailFormItem">
                <div class="label">所在地区:</div>
                <div class="value">
                  {{
                    housingRental.suburb +
                    ' ' +
                    (housingRental.city == 'Sydney' ? '悉尼 NSW' : '墨尔本 VIC')
                  }}
                </div>
              </div>
              <div class="detailFormItem">
                <div class="label">详细地址:</div>
                <div class="value">{{ housingRental.address }}</div>
              </div>
              <div class="detailFormItem">
                <div class="label">来源:</div>
                <div class="value">{{ housingRental.source }}</div>
              </div>
              <div
                class="detailFormItem"
                v-if="housingRental.isInCity !== null"
              >
                <div class="label">房源是否在City:</div>
                <div class="value">{{ housingRental.isInCity }}</div>
              </div>
              <div class="detailFormItem">
                <div class="label">房源类型:</div>
                <div class="value">{{ housingRental.propertyType }}</div>
              </div>
              <div class="detailFormItem">
                <div class="label">出租方式:</div>
                <div class="value">{{ housingRental.rentalType }}</div>
              </div>
              <div class="detailFormItem">
                <div class="label">可入住时间:</div>
                <div class="value">{{ housingRental.availableDate }}</div>
              </div>
              <div
                class="detailFormItem"
                v-if="housingRental.genderRequirement !== null"
              >
                <div class="label">性别要求:</div>
                <div class="value">{{ housingRental.genderRequirement }}</div>
              </div>
              <div
                class="detailFormItem"
                v-if="housingRental.supportingFacility.length > 0"
              >
                <div class="label">配套设施:</div>
                <div class="value">
                  <span
                    v-for="item in housingRental.supportingFacility"
                    :key="item"
                    >{{ item }}&nbsp;
                  </span>
                </div>
              </div>
              <div
                class="detailFormItem"
                v-if="housingRental.surroundingFacility.length > 0"
              >
                <div class="label">周边设施:</div>
                <div class="value">
                  <span
                    v-for="item in housingRental.surroundingFacility"
                    :key="item"
                    >{{ item }}&nbsp;
                  </span>
                </div>
              </div>
              <div
                class="detailFormItem"
                v-if="housingRental.petPolicy !== null"
              >
                <div class="label">是否能养宠物:</div>
                <div class="value">{{ housingRental.petPolicy }}</div>
              </div>
              <div class="detailFormItem">
                <div class="label">户型:</div>
                <div class="value">
                  {{
                    `${housingRental.bedrooms}室 ${housingRental.bathrooms}卫 ${housingRental.carport}车库`
                  }}
                </div>
              </div>
              <div class="detailFormItem">
                <div class="label">房屋租金:</div>
                <div class="value" style="font-weight: bold; color: #dc3545">
                  {{
                    housingRental.rent == 0
                      ? '面议'
                      : `$${housingRental.rent}/week`
                  }}
                </div>
              </div>
              <div class="detailFormItem">
                <div class="label">姓名:</div>
                <div class="value">
                  {{ housingRental.contactPerson }}
                </div>
              </div>
              <div class="detailFormItem">
                <div class="label">电话:</div>
                <div class="value">
                  {{ housingRental.phoneNumber }}&nbsp;&nbsp;&nbsp;&nbsp;
                  <span
                    style="color: #5581dc; cursor: pointer"
                    @click="togglePhone"
                    >{{ isPhoneVisible ? '隐藏' : '显示电话' }}</span
                  >
                </div>
              </div>
              <div class="detailFormItem" v-if="housingRental.wechat !== null">
                <div class="label">微信:</div>
                <div class="value">
                  {{ housingRental.wechat }}
                </div>
              </div>
              <div class="detailFormItem" v-if="housingRental.email !== null">
                <div class="label">邮箱:</div>
                <div class="value">
                  {{ housingRental.email }}
                </div>
              </div>
            </div>
            <div
              style="
                padding-left: 29px;
                font-size: 14px;
                color: #777;
                font-weight: bold;
                letter-spacing: 1px;
                padding-bottom: 10px;
              "
            >
              联系我时，请注明来自澳洲华人信息网，澳洲网页<span
                style="letter-spacing: 0"
                >www.163.com.au</span
              >
            </div>
          </div>
        </div>
        <div style="height: 35px; display: flex; align-items: center">
          <img
            height="17px"
            style="margin-right: 10px"
            src="/src/assets/images/detail_conetent_tag.png"
            alt=""
          />
          <div style="font-size: 18px; font-weight: bold">详情信息</div>
          <div
            style="
              border: none;
              border-top: 1px solid rgb(221, 221, 221);
              margin-left: 30px;
              width: 84%;
            "
          />
        </div>
        <div
          style="
            width: 100%;
            margin: 8px 9px;
            word-break: break-word;
            font-size: 18px;
          "
        >
          <div v-html="housingRental.detailedInfo"></div>
        </div>
        <ads style="margin: 20px 0" />
        <div class="tid__LastDiv-sc-1cjt25e-8 dFJOnI">
          请避免提前支付订金、押金等任何费用，请与对方当面沟通，确认资质并看清条款。谨防上当受骗。如发现无效、虚假、诈骗信息，请举报!
        </div>
        <CommentSection
          :post-id="Number($route.params.id)"
          post-type="房屋租赁"
        />
      </div>
      <div class="detailRight">
        <adsList />
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref, onMounted } from "vue"
import adsList from "./components/adsList.vue";
import ads from "./components/ads.vue";
import { getHousingRental, viewHousingRental, showPhoneNumber } from "@/api/housingRental"
import { useRoute } from "vue-router"
import useUserStore from "@/store/modules/user"
import defAva from '@/assets/images/profile.jpg'
import CommentSection from '@/components/CommentSection/index.vue'

const userStore = useUserStore()

const housingRental = ref({
  supportingFacility: [],
  surroundingFacility: []
})
const route = useRoute()

const isPhoneVisible = ref(false)
const togglePhone = () => {
  if (!isPhoneVisible.value) {
    showPhoneNumber(route.params.id).then(res => {
      housingRental.value.phoneNumber = res.data
    })
  } else {
    housingRental.value.phoneNumber = '******' + housingRental.value.phoneNumber.substring(6)
  }
  isPhoneVisible.value = !isPhoneVisible.value
}

onMounted(() => {
  getHousingRental(route.params.id).then(res => {
    housingRental.value = res.data
    housingRental.value.userAvatar = housingRental.value.userAvatar ? import.meta.env.VITE_APP_BASE_API + housingRental.value.userAvatar : defAva
    housingRental.value.banner = JSON.parse(housingRental.value.banner).map(item => import.meta.env.VITE_APP_BASE_API + item)
    housingRental.value.cover = housingRental.value.banner[0]
    housingRental.value.supportingFacility = JSON.parse(housingRental.value.supportingFacility)
    housingRental.value.surroundingFacility = JSON.parse(housingRental.value.surroundingFacility)
    viewHousingRental(route.params.id).then(res => {
      housingRental.value.viewCount = res.data
    })
  })
})
</script>
<style scoped lang="scss">
.divider {
  margin-top: 75px;
  margin-bottom: 10px;
  height: 2px;
  background-color: #aecde9;
}
.detailLeft {
  width: 768px;
}
.detailInfo {
  font-family: SourceHanSansCN-Regular;
  font-size: 14px;
  color: rgb(153, 153, 153);
  display: flex;
  justify-content: space-between;
  align-items: center;
  span {
    margin-right: 15px;
  }
}
.detailContent {
  margin: 10px 0;
  .detailData {
    width: 768px;
    background-color: #f2f2f2;
    margin: 10px auto 0px;
    padding-left: 0px;
    padding-top: 16px;
    font-family: Source Han Sans CN, PingFang FC, Hiragino Sans GB,
      Microsoft YaHei, sans-serif !important;
    .header {
      display: flex;
    }
    .avatar {
      border: 0px solid red;
      width: 37px;
      height: 37px;
      border-radius: 50%;
      margin-left: 29px;
      margin-top: 5px;
    }
    .userInfo {
      margin-left: 12px;
      width: 566px;
      font-size: 14px;
    }
    .detailForm {
      padding-left: 29px;
      .detailFormItem {
        margin: 5px 0;
        display: flex;
        height: 23px;
        line-height: 23px;
        .label {
          width: 113px;
          font-family: SourceHanSansCN-Regular;
          font-size: 14px;
          color: rgb(51, 51, 51);
          font-weight: bold;
        }
        .value {
          width: 65%;
          font-family: SourceHanSansCN-Regular;
          font-size: 14px;
          color: rgb(51, 51, 51);
        }
      }
    }
  }
}
.dFJOnI {
  font-family: SourceHanSansCN-Regular;
  font-size: 16px;
  color: rgb(85, 129, 220);
  text-align: justify;
  line-height: 24px;
  background: rgb(236, 242, 251);
  border-radius: 2px;
  margin-top: -8px;
  margin-bottom: 20px;
  padding: 18px 26px 20px;
}
</style>
