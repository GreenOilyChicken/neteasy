<template>
  <header class="header-container">
    <div class="header-content">
      <div class="header-left">
        <span class="header-left-item-text">{{ currentDate }}&nbsp;</span>
        <span>澳大利亚&nbsp;</span>
        <img
          src="@/assets/images/australia.png"
          height="20px"
          width="35px"
          alt=""
        />
        <span class="header-left-item-text">&nbsp;{{ currentTime }}</span>
        <span>&nbsp;{{ currentLunarDate }}&nbsp;&nbsp;&nbsp;</span>
        <span>澳币汇率：{{ exchangeRate }}</span>
      </div>
      <div class="header-right">
        <span v-if="!userStore.isLogin">你好!</span>
        <el-dropdown
          v-if="userStore.isLogin"
          @command="handleCommand"
          trigger="click"
        >
          <span class="user-dropdown">
            你好, {{ userStore.nickName }}
            <el-icon class="el-icon--right"><arrow-down /></el-icon>
          </span>
          <template #dropdown>
            <el-dropdown-menu>
              <el-dropdown-item command="profile">
                <el-icon><User /></el-icon>
                用户主页
              </el-dropdown-item>
              <el-dropdown-item command="settings">
                <el-icon><Setting /></el-icon>
                个人中心
              </el-dropdown-item>
              <el-dropdown-item divided command="logout">
                <el-icon><SwitchButton /></el-icon>
                退出登录
              </el-dropdown-item>
            </el-dropdown-menu>
          </template>
        </el-dropdown>
        <span
          v-if="!userStore.isLogin"
          class="header-right-item-btn"
          @click="$router.push('/auth/login')"
          >登录</span
        >
        <span
          v-if="!userStore.isLogin"
          class="header-right-item-btn"
          @click="$router.push('/auth/register')"
          >注册</span
        >
      </div>
    </div>
  </header>
</template>
<script setup>
import { ref } from "vue"
import { useRouter } from "vue-router"
import { ElMessageBox, ElMessage } from "element-plus"
import { ArrowDown, User, Setting, SwitchButton } from "@element-plus/icons-vue"
import { getCurrentDate, getCurrentTime, getCurrentLunarDate } from "@/utils/datetimeUtils.js"
import useUserStore from '@/store/modules/user'

const router = useRouter()
const currentDate = ref(getCurrentDate())
const currentTime = ref(getCurrentTime())
const currentLunarDate = ref(getCurrentLunarDate())
const exchangeRate = ref(4.72)
const userStore = useUserStore()

setInterval(() => {
  currentTime.value = getCurrentTime()
  currentDate.value = getCurrentDate()
  currentLunarDate.value = getCurrentLunarDate()
}, 1000)

// 处理下拉菜单命令
const handleCommand = async (command) => {
  switch (command) {
    case 'profile':
      router.push('/profile')
      break
    case 'settings':
      router.push('/account/settings')
      break
    case 'logout':
      try {
        await ElMessageBox.confirm('确定要退出登录吗？', '提示', {
          confirmButtonText: '确定',
          cancelButtonText: '取消',
          type: 'warning'
        })
        // 清除用户信息
        await userStore.logOut()
        ElMessage.success('退出登录成功')
        router.push('/auth/login')
      } catch (error) {
        // 用户取消操作
        if (error !== 'cancel') {
          console.error('退出登录失败:', error)
          ElMessage.error('退出登录失败')
        }
      }
      break
  }
}
</script>
<style scoped lang="scss">
.header-container {
  background-color: #f2f2f2;
  height: 35px;
  line-height: 35px;
  color: var(--primary-color);
  font-size: 15px;
}
.header-content {
  margin: 0 auto;
  max-width: 1110px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.header-left {
  display: flex;
  justify-content: flex-start;
  align-items: center;
}
.header-right {
  display: flex;
  gap: 10px;
  align-items: center;
}

.user-dropdown {
  cursor: pointer;
  display: flex;
  align-items: center;
  color: var(--primary-color);
  font-size: 15px;
  text-decoration: underline;
  text-underline-offset: 2px;

  &:hover {
    color: #fe0002;
  }
}

.header-right-item-btn {
  cursor: pointer;
  color: #fff;
  background-color: #fe0002;
  font-size: 14px;
  box-sizing: border-box;
  height: 25px;
  display: flex;
  align-items: center;
  padding: 0 10px;

  &:hover {
    background-color: #d80002;
  }
}
</style>
