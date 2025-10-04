<template>
  <div class="appContainer">
    <div class="divider"></div>
    <!-- 用户信息卡片 -->
    <div class="user-profile-card">
      <div class="profile-content">
        <!-- 用户头像 -->
        <div class="avatar-section">
          <div class="avatar-container">
            <el-avatar
              :size="120"
              :src="userInfo.avatar"
              :alt="userInfo.nickName || userInfo.name"
              class="user-avatar"
            >
              <img :src="defaultAvatar" alt="默认头像" />
            </el-avatar>
          </div>
        </div>

        <!-- 用户信息 -->
        <div class="user-info-section">
          <div class="username">
            {{ userInfo.nickName || userInfo.name || '密西西比河' }}
            <div class="user-details">
              <span class="uid"
                >亿忆号(UID): {{ userInfo.id || '160288' }}</span
              >
              <span class="join-date"
                >加入亿忆:
                <span style="color: #fff">{{ joinDays }}</span> 天</span
              >
            </div>
          </div>
          <el-button
            type="primary"
            class="edit-profile-btn"
            @click="handleEditProfile"
          >
            编辑资料
          </el-button>
          <div class="user-intro">
            简介: {{ userInfo.intro || '这个家伙很懒,没有填写简介' }}
          </div>
        </div>
      </div>
    </div>

    <div style="display: flex; gap: 20px">
      <div style="min-width: 370px">
        <div class="user-stats">
          <div style="display: flex; justify-content: space-around">
            <div class="user-stats-item">
              <span style="font-weight: bold; font-size: 18px">0</span>
              <span style="font-size: 14px; color: #a5afbf">收藏</span>
            </div>
            <div class="user-stats-item">
              <span style="font-weight: bold; font-size: 18px">7</span>
              <span style="font-size: 14px; color: #a5afbf">发布</span>
            </div>
            <div class="user-stats-item">
              <span style="font-weight: bold; font-size: 18px">0</span>
              <span style="font-size: 14px; color: #a5afbf">今日浏览</span>
            </div>
          </div>
          <el-divider />
          <div
            style="
              display: flex;
              font-family: PingFang SC;
              color: #333;
              margin-bottom: 15px;
            "
          >
            <span style="width: 70px">性别:</span>
            <span style="margin-left: 22px">保密</span>
          </div>
          <div
            style="
              display: flex;
              font-family: PingFang SC;
              color: #333;
              margin-bottom: 15px;
            "
          >
            <span style="width: 70px">注册时间:</span>
            <span style="margin-left: 22px">2009-08-20</span>
          </div>
          <!-- <div
            style="
              display: flex;
              font-family: PingFang SC;
              color: #333;
              margin-bottom: 15px;
            "
          >
            <span style="width: 70px">用户等级:</span>
            <span style="margin-left: 22px">普通用户</span>
          </div> -->
        </div>
        <div class="user-bind-info">
          <div class="bind-item">
            <img
              src="@/assets/images/bind_phone@2x.png"
              alt=""
              style="width: 26px; height: 26px"
            />
            <span>绑定手机</span>
            <span style="margin-left: 15px; color: rgb(81, 126, 220)"
              >已绑定</span
            >
          </div>
          <div
            style="
              padding-left: 36px;
              font-weight: bold;
              margin-top: 5px;
              margin-bottom: 10px;
            "
          >
            0426587255
          </div>
          <div class="bind-item">
            <img
              src="@/assets/images/bind_email@2x.png"
              alt=""
              style="width: 26px; height: 26px"
            />
            <span>绑定邮箱</span>
            <span style="margin-left: 15px; color: rgb(81, 126, 220)"
              >已绑定</span
            >
          </div>
          <div
            style="
              padding-left: 36px;
              font-weight: bold;
              margin-top: 5px;
              margin-bottom: 10px;
            "
          >
            yueerwanwan@gmail.com
          </div>
        </div>
      </div>
      <div style="min-width: 719px">
        <el-tabs v-model="activeName" type="card" class="demo-tabs">
          <el-tab-pane label="我的发布" name="first">
            <MyPost />
          </el-tab-pane>
          <el-tab-pane label="收藏" name="second">Config</el-tab-pane>
          <el-tab-pane label="浏览历史" name="third">Role</el-tab-pane>
        </el-tabs>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from "vue"
import useUserStore from '@/store/modules/user'
import { ElMessage } from 'element-plus'
import defaultAvatar from '@/assets/images/profile.jpg'
import MyPost from "./components/MyPost.vue"
import { useRouter } from 'vue-router'
import { daysSince } from '@/utils/datetimeUtils'


const userStore = useUserStore()
const router = useRouter()

const activeName = ref('first')

// 用户信息
const userInfo = computed(() => ({
  id: userStore.id,
  name: userStore.name,
  nickName: userStore.nickName,
  avatar: userStore.avatar,
  intro: userStore.intro || ''
}))

// 计算加入天数
const joinDays = computed(() => {
  if (userStore.createTime)
    return daysSince(userStore.createTime)
})

// 编辑资料处理
const handleEditProfile = () => {
  router.push('/account/settings')
}

onMounted(async () => {
})
</script>

<style scoped lang="scss">
.divider {
  margin-top: 75px;
  margin-bottom: 10px;
  height: 2px;
  background-color: #aecde9;
}

// 用户信息卡片样式
.user-profile-card {
  margin: 30px auto;
  margin-top: 18px;
  background: linear-gradient(to bottom, #132030 0%, #5b4025 100%);
  padding: 30px;
  padding-bottom: 50px;
  position: relative;
  overflow: hidden;
}

.profile-content {
  display: flex;
  align-items: flex-start;
  gap: 35px;
  position: relative;
  z-index: 2;
}

// 头像区域
.avatar-section {
  flex-shrink: 0;
}

.avatar-container {
  position: relative;
}

.user-avatar {
  border: 2px solid rgba(255, 255, 255, 0.3);
  box-shadow: 0 4px 12px rgba(0, 0, 0, 0.3);
  transition: all 0.3s ease;

  &:hover {
    transform: scale(1.05);
    border-color: rgba(255, 255, 255, 0.6);
  }
}

// 用户信息区域
.user-info-section {
  flex: 1;
  color: white;
}

.username {
  font-size: 24px;
  font-weight: 600;
  margin-bottom: 20px;
  color: #ffffff;
  text-shadow: 0 2px 4px rgba(0, 0, 0, 0.3);
  display: flex;
  align-items: center;
  gap: 20px;
}

.user-details {
  display: flex;
  gap: 20px;
  align-items: center;

  .uid,
  .join-date {
    font-size: 14px;
    color: rgba(255, 255, 255, 0.5);
    font-weight: 400;
  }
}

.edit-profile-btn {
  background: #409eff;
  border-color: #409eff;
  border-radius: 20px;
  padding: 8px 20px;
  font-size: 14px;
  font-weight: 500;
  margin-bottom: 20px;
  transition: all 0.3s ease;

  &:hover {
    background: #66b1ff;
    border-color: #66b1ff;
    transform: translateY(-2px);
    box-shadow: 0 4px 12px rgba(64, 158, 255, 0.4);
  }
}

.user-intro {
  font-size: 14px;
  color: rgba(255, 255, 255, 0.7);
  line-height: 1.5;
  font-style: italic;
}

.user-stats {
  background: rgba(85, 129, 220, 0.1);
  padding: 20px;
  border-radius: 5px;
  border: 1px solid rgba(85, 129, 220, 0.24);
  .user-stats-item {
    display: flex;
    flex-direction: column;
    align-items: center;
  }
}
.user-bind-info {
  margin-top: 20px;
  background: rgba(85, 129, 220, 0.1);
  padding: 20px;
  border-radius: 5px;
  border: 1px solid rgba(85, 129, 220, 0.24);
  .bind-item {
    display: flex;
    align-items: center;
    gap: 10px;
    color: #888;
    font-weight: 400;
  }
}
:deep(.el-tabs__nav-scroll) {
  background: #517ddc;
}
:deep(.el-tabs--card > .el-tabs__header .el-tabs__item.is-active) {
  background-color: #2165c4;
}
:deep(.el-tabs--card > .el-tabs__header .el-tabs__nav) {
  border: none;
}
:deep(.el-tabs--card > .el-tabs__header .el-tabs__item) {
  transition: none;
  color: #fff;
  margin-top: 0px;
  border: none;
  font-weight: bold;
}

// 响应式设计
@media (max-width: 768px) {
  .user-profile-card {
    margin: 20px;
    padding: 20px;
  }

  .profile-content {
    flex-direction: column;
    align-items: center;
    text-align: center;
    gap: 20px;
  }

  .username {
    font-size: 20px;
  }

  .user-details {
    align-items: center;
  }
}

@media (max-width: 480px) {
  .user-profile-card {
    margin: 15px;
    padding: 15px;
  }

  .user-avatar {
    width: 60px !important;
    height: 60px !important;
  }

  .username {
    font-size: 18px;
  }
}
</style>
