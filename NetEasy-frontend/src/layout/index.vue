<template>
  <div class="app-layout">
    <Header />
    <SearchHeader />
    <Navbar style="margin-top: 10px" />
    <main class="app-main">
      <router-view />
    </main>
    <Footer />
  </div>
</template>
<script setup>
import Header from "@/components/header/index.vue"
import Footer from "@/components/footer/index.vue"
import SearchHeader from "@/components/searchHeader"
import Navbar from "@/components/navbar/index.vue"
</script>
<style scoped>
.app-layout {
  min-height: 100vh;
  display: flex;
  flex-direction: column;
}
.app-main {
  flex: 1 1 auto;
}
</style>


