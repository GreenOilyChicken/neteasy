<template>
  <div class="appContainer">
    <el-breadcrumb separator=">">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>房屋租赁</el-breadcrumb-item>
    </el-breadcrumb>
    <div class="allHousing">全部房源</div>
    <div class="divider"></div>
    <QueryForm @query="handleQuery"></QueryForm>
    <div class="listContainer">
      <list ref="listRef" />
      <ads-list />
    </div>
  </div>
</template>
<script setup>
import { ref } from "vue"
import QueryForm from "./components/queryForm.vue";
import list from "./components/list.vue";
import adsList from "./components/adsList.vue";

// 列表组件引用
const listRef = ref(null)

// 处理查询事件
const handleQuery = (queryParams) => {
  if (listRef.value) {
    listRef.value.refreshList(queryParams)
  }
}

</script>
<style scoped>
.appContainer {
  margin-top: 14px;
}
.allHousing {
  font-size: 16px;
  background: var(--primary-color);
  color: white;
  width: auto;
  display: inline-block;
  padding: 6px 12px;
  margin-top: 14px;
  font-weight: bold;
}
.divider {
  height: 2px;
  background-color: #aecde9;
}
.listContainer {
  display: flex;
  justify-content: space-between;
}
</style>
