<template>
  <div class="appContainer">
    <MyDivider />
    <div style="width: 1110px; margin: 0 auto; margin-top: 20px">
      <img
        src="@/assets/images/detail_conetent_tag.png"
        style="width: 4px; height: 18px; margin: -6px 10px 0px 0px"
      /><span
        style="font-size: 18px; font-weight: bold; font-family: PingFang SC"
        >用户管理中心</span
      >
    </div>
    <div style="width: 1110px; margin: 20px auto; display: flex; gap: 20px">
      <!-- 左侧导航菜单 -->
      <div>
        <div class="sidebar-menu">
          <div
            v-for="item in menuItems"
            :key="item.name"
            class="menu-item"
            :class="{
              active: activeMenu === item.name,
              highlight: activeMenu === item.name,
            }"
            @click="handleMenuClick(item.name)"
          >
            {{ item.label }}
          </div>
        </div>
      </div>

      <!-- 右侧内容区域 -->
      <div class="account-settings-content">
        <el-tabs v-model="activeName" type="card">
          <el-tab-pane label="个人信息" name="first"> </el-tab-pane>
        </el-tabs>
        <div v-if="activeMenu === 'phoneBind'">
          <div class="form-content">
            <el-form
              :model="userForm"
              label-width="100px"
              class="user-form"
              label-position="left"
            >
              <!-- 头像 -->
              <el-form-item label="头像:">
                <div class="avatar-upload">
                  <el-avatar :size="80" :src="userForm.avatar">
                    <img src="@/assets/images/profile.jpg" alt="头像" />
                  </el-avatar>
                  <el-button type="primary" size="small" class="upload-btn">
                    更换头像
                  </el-button>
                </div>
              </el-form-item>

              <!-- 用户名 -->
              <el-form-item label="用户名:">
                <div class="form-item-content">
                  <div class="input-tip">* 七天内可修改一次用户名</div>
                  <el-input
                    v-model="userForm.nickname"
                    placeholder="密西西比河"
                    class="input-field"
                    show-word-limit
                    maxlength="24"
                  />
                </div>
              </el-form-item>

              <!-- 用户组 -->
              <el-form-item label="用户组:">
                <div class="form-text">普通用户</div>
              </el-form-item>

              <!-- 注册时间 -->
              <el-form-item label="注册时间:">
                <div class="form-text">2009-08-20</div>
              </el-form-item>

              <!-- 性别 -->
              <el-form-item label="性别:">
                <el-select
                  v-model="userForm.gender"
                  placeholder="请选择"
                  class="input-field"
                >
                  <el-option label="保密" value="secret" />
                  <el-option label="男" value="male" />
                  <el-option label="女" value="female" />
                </el-select>
              </el-form-item>

              <!-- 生日 -->
              <el-form-item label="生日:">
                <div class="birthday-content">
                  <div class="birthday-selects">
                    <el-select
                      v-model="userForm.birthMonth"
                      placeholder="月"
                      class="birth-select"
                    >
                      <el-option
                        v-for="month in 12"
                        :key="month"
                        :label="`${month}月`"
                        :value="month"
                      />
                    </el-select>
                    <el-select
                      v-model="userForm.birthDay"
                      placeholder="日"
                      class="birth-select"
                    >
                      <el-option
                        v-for="day in 31"
                        :key="day"
                        :label="`${day}日`"
                        :value="day"
                      />
                    </el-select>
                  </div>
                  <div class="birth-notice">
                    澳洲网易用户生日，当日享受海底捞8折优惠
                  </div>
                </div>
              </el-form-item>

              <!-- 简介 -->
              <el-form-item label="简介:">
                <div class="intro-content">
                  <div class="intro-tip">七天内可修改三次简介</div>
                  <el-input
                    v-model="userForm.intro"
                    type="textarea"
                    :rows="5"
                    placeholder="点击填写详细简介好，生活方式等个人简介"
                    maxlength="100"
                    show-word-limit
                    class="intro-textarea"
                  />
                </div>
              </el-form-item>

              <!-- 保存按钮 -->
              <el-form-item>
                <el-button type="primary" class="save-btn" @click="handleSave">
                  保 存
                </el-button>
              </el-form-item>
            </el-form>
          </div>
        </div>
        <div v-if="activeMenu === 'emailBind'">邮箱绑定内容</div>
        <div v-else-if="activeMenu === 'resetPassword'">修改密码内容</div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref } from "vue"
import { useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import MyDivider from '@/components/MyDivider/index.vue'

const router = useRouter()
const activeMenu = ref('phoneBind')
const activeName = ref('first')

const menuItems = ref([
  { name: 'phoneBind', label: '手机号绑定' },
  { name: 'emailBind', label: '邮箱绑定' },
  { name: 'resetPassword', label: '修改密码' },
])

// 用户表单数据
const userForm = ref({
  avatar: '',
  nickname: '密西西比河',
  gender: 'secret',
  birthMonth: 9,
  birthDay: 25,
  intro: ''
})

const handleMenuClick = (menuName) => {
  activeMenu.value = menuName
  // 可以在这里添加路由跳转逻辑
  // router.push(`/account/${menuName}`)
}

const handleSave = () => {
  ElMessage.success('保存成功')
  // TODO: 实现保存功能，调用后端API
}
</script>
<style scoped lang="scss">
.sidebar-menu {
  width: 170px;
  background: #eef2fd;
  border-radius: 4px;
  padding: 10px 0;
  flex-shrink: 0;
  min-height: 420px;
}

.menu-item {
  margin: 10px 20px;
  font-size: 14px;
  cursor: pointer;
  position: relative;
  user-select: none;
  text-align: center;
  padding: 6px 2px;
  font-weight: bold;

  &:hover {
    background: #e8edf3;
  }

  &.active {
    color: #fff;
    font-weight: 500;
  }

  &.highlight {
    background: #4280e3;
    color: #fff;
    border-radius: 4px;
    font-weight: normal;

    &:hover {
      background: #4a73cc;
    }
  }
}
.account-settings-content {
  width: 100%;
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
}

.form-content {
  background: #fff;
  padding: 30px 80px;
}

.user-form {
  max-width: 600px;

  :deep(.el-form-item__label) {
    font-size: 16px;
    color: #333;
    font-weight: bolder;
  }
}

// 头像上传
.avatar-upload {
  margin-top: -24px;
  display: flex;
  align-items: center;
  gap: 20px;

  .upload-btn {
    background: #4280e3;
    border-color: #4280e3;
    font-size: 13px;
    padding: 16px 20px;
    margin-left: 20px;

    &:hover {
      background: #5a8fe8;
      border-color: #5a8fe8;
    }
  }
}

// 用户名部分
.form-item-content {
  display: flex;
  flex-direction: column;

  .input-tip {
    font-size: 12px;
    line-height: 20px;
    color: #999;
  }

  .input-field {
    width: 400px;
  }
}

// 普通文本显示
.form-text {
  font-size: 14px;
  color: #333;
}

// 性别选择
.input-field {
  width: 400px;
}

// 生日选择
.birthday-content {
  display: flex;
  gap: 20px;

  .birthday-selects {
    display: flex;
    gap: 10px;

    .birth-select {
      width: 100px;
    }
  }

  .birth-notice {
    font-size: 12px;
    font-weight: bold;
    color: var(--primary-color);
  }
}

// 简介部分
.intro-content {
  display: flex;
  flex-direction: column;

  .intro-tip {
    font-size: 12px;
    color: #999;
    line-height: 20px;
  }

  .intro-textarea {
    width: 600px;

    :deep(.el-textarea__inner) {
      resize: none;
      font-size: 13px;
    }

    :deep(.el-input__count) {
      background: transparent;
      font-size: 12px;
    }
  }
}

// 保存按钮
.save-btn {
  background: #4280e3;
  border-color: #4280e3;
  width: 120px;
  font-size: 14px;
  margin: 0 auto;
  margin-top: 20px;

  &:hover {
    background: #5a8fe8;
    border-color: #5a8fe8;
  }
}
</style>
