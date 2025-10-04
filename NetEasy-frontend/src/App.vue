<script setup>
import useUserStore from '@/store/modules/user'
const userStore = useUserStore()
userStore.getInfo().then(res => {
  console.log(userStore);
})
</script>

<template>
  <router-view></router-view>
</template>

<style scoped>
</style>
