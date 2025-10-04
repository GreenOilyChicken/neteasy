<template>
  <div class="appContainer">
    <div class="searchHeader">
      <div>
        <span class="webTitle">澳洲网易 Net Easy</span><br />
        <span class="webDomain">www.163.com.au</span>
      </div>
      <div class="searchHeaderCenter">
        <el-input class="searchInput" v-model="keyword">
          <template #append>
            <div style="display: flex; align-items: center">
              <span style="color: #ccc">|</span>
              <el-icon style="margin: 0 4px"><Search /></el-icon>搜索
            </div>
          </template>
        </el-input>
      </div>
      <div class="searchHeaderRight">
        <div class="searchHeaderRightText">
          <span>距新年</span><span>{{ getDaysUntilNewYear() }}天</span>
        </div>
        <div class="searchHeaderRightText">
          <span>距农历春节</span
          ><span>{{ getDaysUntilSpringFestival() }}天</span>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref } from "vue"
import { getDaysUntilNewYear, getDaysUntilSpringFestival } from "@/utils/datetimeUtils"

const keyword = ref("")
</script>
<style scoped lang="scss">
.searchHeader {
  width: 100%;
  margin-top: 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.webTitle {
  color: var(--primary-color);
  text-decoration: underline;
  text-underline-offset: 6px;
  font-weight: bold;
  font-size: 28px;
}
.webDomain {
  font-size: 16px;
  text-decoration: none;
  color: black;
  margin-top: 4px;
  display: block;
  font-weight: bold;
}
.searchHeaderCenter {
  width: 50%;
}
.searchHeaderRight {
  width: 130px;
}
.searchHeaderRightText {
  display: flex;
  align-items: center;
  justify-content: space-between;
  color: var(--primary-color);
}
.searchInput {
  :deep(.el-input__wrapper) {
    background-color: #f3f3f3;
    border: 0;
    box-shadow: 0 0 0 0px;
    border-top-left-radius: 100px;
    border-bottom-left-radius: 100px;
  }
  :deep(.el-input-group__append) {
    background-color: #f3f3f3;
    border: 0;
    box-shadow: 0 0 0 0px;
    border-top-right-radius: 100px;
    border-bottom-right-radius: 100px;
    padding-left: 0;
    line-height: 30px;
    color: black;
    font-size: 14px;
  }
}
:deep(.el-input) {
  width: 100%;
}
</style>
