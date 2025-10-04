<template>
  <div class="housingListContainer">
    <ads />
    <div
      v-loading="loading"
      element-loading-text="加载中..."
      element-loading-background="rgba(255, 255, 255, 0.8)"
    >
      <div class="housingListHeader">
        <h3>
          共找到 <span style="color: rgb(85, 129, 220)">{{ total }}</span> 套
        </h3>
        <div class="sort">
          <el-select placeholder="默认排序" style="width: 170px"></el-select>
          <el-button style="padding: 0 20px">最新发的房源</el-button>
        </div>
      </div>

      <!-- 列表内容 -->
      <div class="housingList" v-if="!loading && housingList.length > 0">
        <div
          v-for="(item, index) in housingList"
          :key="index"
          class="housingListItem"
        >
          <hr />
          <div style="height: 82px">
            <div class="housingListItemContent">
              <div
                style="
                  padding-left: 2px;
                  width: 123px;
                  margin-right: 15px;
                  float: left;
                "
                v-if="item.cover"
              >
                <img
                  @click="gotoDetail(item.id)"
                  :src="baseUrl + item.cover"
                  alt=""
                />
              </div>
              <div style="max-width: 438px; float: left">
                <a @click="gotoDetail(item.id)" class="housingListItemTitle">{{
                  item.title
                }}</a
                ><br />
                <span class="housingListItemInfo"
                  >{{ item.suburb }} | {{ item.propertyType }} |
                  {{ item.rentalType }} | {{ item.bedrooms }}室
                  {{ item.bathrooms }} 卫 {{ item.carport }} 车库</span
                >
              </div>
              <div style="max-width: 165px; float: right">
                <div class="housingListItemPrice" v-if="item.rent != 0">
                  ${{ item.rent }}/week
                </div>
                <div class="housingListItemPrice" v-else>面议</div>
                <div class="housingListItemCreateTime">
                  {{ formatTimeAgo(item.createTime) }}
                </div>
                <div
                  style="font-size: 14px; font-weight: 400; text-align: right"
                >
                  <span style="color: rgb(85, 129, 220); cursor: pointer">{{
                    item.createByName
                  }}</span>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 空状态 -->
      <div v-if="!loading && housingList.length === 0" class="empty-state">
        <el-empty description="暂无房源数据" />
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref, defineExpose } from "vue"
import ads from "./ads.vue"
import { useRouter } from 'vue-router'
import { listHousingRental } from "@/api/housingRental"
import { formatTimeAgo } from "@/utils/datetimeUtils"


const router = useRouter()
const baseUrl = import.meta.env.VITE_APP_BASE_API

const total = ref(0)
const housingList = ref([])
const loading = ref(false)

// 当前查询参数
const currentQuery = ref({})

// 初始加载
loadData()

// 加载数据
async function loadData (params = {
  city: 'Melbourne',
}) {
  loading.value = true
  try {
    currentQuery.value = { ...params }
    const res = await listHousingRental(params)
    housingList.value = res.rows
    total.value = res.total
  } catch (error) {
    console.error('查询房源列表失败:', error)
  } finally {
    loading.value = false
  }
}

// 重新查询（供父组件调用）
const refreshList = (params) => {
  loadData(params)
}

const gotoDetail = (id) => {
  window.open('/property-rent/' + id, '_blank');
}

// 暴露方法给父组件
defineExpose({
  refreshList
})

</script>
<style scoped lang="scss">
.housingListContainer {
  width: 768px;
  margin-right: 40px;
  font-family: PingFang SC;
}
.housingListHeader {
  display: flex;
  align-items: center;
  justify-content: space-between;
  .sort {
    width: 300px;
    display: flex;
    justify-content: space-between;
    gap: 20px;
    :deep(.el-select__selected-item) {
      span {
        color: blue;
      }
    }
    :deep(.el-button) {
      span {
        color: red;
      }
    }
  }
}

.housingList {
  min-height: 400px;
}

.housingListItem {
  hr {
    border: none;
    height: 1px;
    background-color: #e5e5e5;
    margin: 10px 0;
  }
  .housingListItemContent {
    font-family: SourceHanSansCN-Regular;
    img {
      width: 123px;
      height: 82px;
      border-radius: 2px;
      background-color: rgb(51, 51, 51);
      object-fit: cover;
      object-position: center center;
      cursor: pointer;
    }
    .housingListItemTitle {
      font-size: 18px;
      line-height: 28px;
      text-align: left;
      cursor: pointer;
    }
    .housingListItemTitle:hover {
      color: red;
    }
    .housingListItemInfo {
      font-size: 14px;
      font-weight: 400;
      color: rgb(153, 153, 153);
      text-align: right;
    }
    .housingListItemPrice {
      font-size: 18px;
      font-weight: 400;
      color: rgb(230, 26, 74);
      text-align: right;
    }
    .housingListItemCreateTime {
      font-size: 14px;
      font-weight: 400;
      color: rgb(153, 153, 153);
      text-align: right;
    }
  }
}

// 空状态样式
.empty-state {
  min-height: 400px;
  display: flex;
  align-items: center;
  justify-content: center;
  background: #fff;
  border-radius: 4px;
  padding: 60px 20px;
}
</style>
