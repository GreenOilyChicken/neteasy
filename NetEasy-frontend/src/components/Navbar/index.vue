<template>
  <div class="appContainer">
    <div class="navbarLeft">
      <span
        @click="$router.push(item.path)"
        v-for="(item, index) in navbar"
        :key="index"
        >{{ item.name }}</span
      >
    </div>
    <div class="navbarRight">
      联系我们
      <img class="contactCode" src="@/assets/images/contact_code.png" alt="" />
    </div>
  </div>
</template>
<script setup>
import { ref } from "vue"

const navbar = ref([
  {
    name: "首页",
    path: "/"
  },
  {
    name: "房屋租赁",
    path: "/property-rent"
  },
  {
    name: "求职招聘",
    path: "/job-recruitment"
  },
  {
    name: "车辆交易",
    path: "/car-deal"
  },
  {
    name: "生活服务",
    path: "/life-service"
  },
  {
    name: "超级市场",
    path: "/supermarket"
  },
])
</script>
<style scoped lang="scss">
.appContainer {
  display: flex;
  justify-content: space-between;
  width: 100%;
  height: 40px;
  line-height: 40px;
  color: #fff;
  font-weight: bold;
  font-size: 18px;
  gap: 5px;
}
.navbarLeft {
  padding-left: 10px;
  display: flex;
  align-items: center;
  gap: 20px;
  background-color: var(--primary-color);
  width: 100%;
  /* span */
  span {
    cursor: pointer;
  }
}
.navbarRight {
  padding: 0 10px;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: var(--primary-color);
  width: 145px;
  letter-spacing: 3px;
  cursor: pointer;
  position: relative;
}
.contactCode {
  width: 65px;
  height: 65px;
  position: absolute;
  bottom: -70px;
}
</style>
