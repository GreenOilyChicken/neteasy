<template>
  <div class="adsList">
    <div
      style="
        width: 300px;
        height: 80px;
        display: flex;
        justify-content: center;
        align-items: center;
      "
      :style="
        $route.params.id
          ? {
              display: 'block',
              height: 'auto',
            }
          : null
      "
    >
      <el-button
        :style="$route.params.id ? { width: '100%' } : null"
        size="large"
        class="publishBtn"
        @click="handlePublish"
        >发布房源</el-button
      >
    </div>
    <div
      class="divider"
      v-if="$route.params.id"
      :style="
        $route.params.id ? { marginTop: '10px', marginBottom: '25px' } : null
      "
    ></div>
    <div class="adsItem" v-for="(item, index) in 10" :key="index"></div>
  </div>
</template>
<script setup>
import { ref } from "vue"
import useUserStore from "@/store/modules/user"
import { useRouter } from "vue-router"

const userStore = useUserStore()

const router = useRouter()

const handlePublish = () => {
  if (!userStore.isLogin) {
    router.push('/login?redirect=/property-rent/post')
    return
  }
  router.push('/property-rent/post')
}

</script>
<style scoped>
.adsList {
  margin: 11px 0;
}
.publishBtn {
  background: var(--primary-color);
  color: #fff;
  border-radius: 0;
  font-size: 18px;
}
.adsItem {
  width: 300px;
  height: 105px;
  border: 0px;
  margin-top: 10px;
  background-color: #e2e2e2;
}
.divider {
  width: 100%;
  height: 1px;
  background-color: #e2e2e2;
}
</style>
