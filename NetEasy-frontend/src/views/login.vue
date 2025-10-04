<template>
  <div class="appContainer">
    <div class="divider"></div>
    <el-breadcrumb separator=">">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item>登录</el-breadcrumb-item>
    </el-breadcrumb>
    <div class="header">
      <p style="width: 100%">
        感谢您的注册登录，140万在澳华人的选择，澳洲网易www.163.com.au祝您海外工作生活一切顺利！
      </p>
      <p style="color: black; position: relative; width: 145px">欢迎联系我们</p>
    </div>

    <!-- 登录表单容器 -->
    <div class="login-container">
      <!-- 账号登录表单 -->
      <div class="login-form" v-show="activeTab === 'login'">
        <div class="form-header">
          <div class="tab-nav">
            <div class="tab-item active" @click="activeTab = 'login'">
              账号登录
            </div>
            <div class="tab-item" @click="activeTab = 'register'">
              手机号注册/登录
            </div>
            <div class="tab-item" @click="activeTab = 'forgotPassword'">
              忘记密码
            </div>
          </div>
        </div>
        <div class="form-content">
          <el-form :model="accountForm" label-width="0">
            <el-form-item>
              <el-input
                v-model="accountForm.username"
                placeholder="用户名/手机号/邮箱"
                size="large"
              />
            </el-form-item>
            <el-form-item>
              <el-input
                v-model="accountForm.password"
                type="password"
                placeholder="密码"
                size="large"
                show-password
              />
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                class="login-btn"
                @click="handleAccountLogin"
              >
                登录
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>

      <!-- 手机号注册/登录表单 -->
      <div class="login-form" v-show="activeTab === 'register'">
        <div class="form-header">
          <div class="tab-nav">
            <div class="tab-item" @click="activeTab = 'login'">账号登录</div>
            <div class="tab-item active" @click="activeTab = 'register'">
              手机号注册/登录
            </div>
            <div class="tab-item" @click="activeTab = 'forgotPassword'">
              忘记密码
            </div>
          </div>
        </div>
        <div class="form-content">
          <el-form :model="phoneForm" label-width="0">
            <el-form-item>
              <el-input
                v-model="phoneForm.phone"
                placeholder="请输入澳洲手机号04"
                size="large"
              />
            </el-form-item>
            <el-form-item>
              <div class="verification-input">
                <el-input
                  v-model="phoneForm.code"
                  placeholder="验证码"
                  size="large"
                />
                <el-button
                  type="primary"
                  class="get-code-btn"
                  @click="getVerificationCode"
                >
                  获取验证码
                </el-button>
              </div>
            </el-form-item>
            <el-form-item>
              <el-checkbox v-model="phoneForm.agreement">
                我已阅读并同意用户协议及隐私条例
              </el-checkbox>
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                class="register-btn"
                @click="handlePhoneLogin"
              >
                注册/登录
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>

      <!-- 忘记密码表单 -->
      <div class="login-form" v-show="activeTab === 'forgotPassword'">
        <div class="form-header">
          <div class="tab-nav">
            <div class="tab-item" @click="activeTab = 'login'">账号登录</div>
            <div class="tab-item" @click="activeTab = 'register'">
              手机号注册/登录
            </div>
            <div class="tab-item active" @click="activeTab = 'forgotPassword'">
              忘记密码
            </div>
          </div>
        </div>
        <div class="form-content">
          <div class="forgot-nav">
            <span class="forgot-link active">手机验证码找回密码</span>
            <span class="forgot-link">邮箱验证码找回密码</span>
          </div>
          <el-form :model="forgotForm" label-width="0">
            <el-form-item>
              <el-input
                v-model="forgotForm.phone"
                placeholder="请输入澳洲手机号"
                size="large"
              />
            </el-form-item>
            <el-form-item>
              <div class="verification-input">
                <el-input
                  v-model="forgotForm.code"
                  placeholder="验证码"
                  size="large"
                />
                <el-button
                  type="primary"
                  class="get-code-btn"
                  @click="getForgotCode"
                >
                  获取验证码
                </el-button>
              </div>
            </el-form-item>
            <el-form-item>
              <el-input
                v-model="forgotForm.newPassword"
                type="password"
                placeholder="新密码, 6-20位, 含数字和大小写字母"
                size="large"
                show-password
              />
            </el-form-item>
            <el-form-item>
              <el-input
                v-model="forgotForm.confirmPassword"
                type="password"
                placeholder="新密码确认"
                size="large"
                show-password
              />
            </el-form-item>
            <el-form-item>
              <el-button
                type="primary"
                size="large"
                class="confirm-btn"
                @click="handleForgotPassword"
              >
                确认修改
              </el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>
<script setup>
import { ref, watch } from "vue"
import { useRoute, useRouter } from 'vue-router'
import { ElMessage } from 'element-plus'
import useUserStore from '@/store/modules/user'

const userStore = useUserStore()
const route = useRoute()
const router = useRouter()
// 当前激活的标签页
const activeTab = ref('login')

// 账号登录表单数据
const accountForm = ref({
  username: '',
  password: ''
})

// 手机号注册/登录表单数据
const phoneForm = ref({
  phone: '',
  code: '',
  agreement: false
})

// 忘记密码表单数据
const forgotForm = ref({
  phone: '',
  code: '',
  newPassword: '',
  confirmPassword: ''
})
const redirect = ref(undefined)

watch(route, (newRoute) => {
  redirect.value = newRoute.query && newRoute.query.redirect
  activeTab.value = newRoute.params.action
}, { immediate: true })

watch(activeTab, (newTab) => {
  router.push({ path: `/auth/${newTab}` })
})

const handleAccountLogin = () => {
  if (!accountForm.value.username || !accountForm.value.password) {
    ElMessage.warning('请填写完整的登录信息')
    return
  }
  userStore.login(accountForm.value).then(() => {
    const query = route.query
    const otherQueryParams = Object.keys(query).reduce((acc, cur) => {
      if (cur !== "redirect") {
        acc[cur] = query[cur]
      }
      return acc
    }, {})
    userStore.getInfo().then(() => {
      router.push({ path: redirect.value || "/", query: otherQueryParams })
    })
  })
}

// 手机号登录处理
const handlePhoneLogin = () => {
  if (!phoneForm.value.phone || !phoneForm.value.code) {
    ElMessage.warning('请填写手机号和验证码')
    return
  }
  if (!phoneForm.value.agreement) {
    ElMessage.warning('请同意用户协议及隐私条例')
    return
  }
  ElMessage.success('注册/登录功能待实现')
  // TODO: 实现手机号登录逻辑
}

// 忘记密码处理
const handleForgotPassword = () => {
  if (!forgotForm.value.phone || !forgotForm.value.code || !forgotForm.value.newPassword || !forgotForm.value.confirmPassword) {
    ElMessage.warning('请填写完整信息')
    return
  }
  if (forgotForm.value.newPassword !== forgotForm.value.confirmPassword) {
    ElMessage.warning('两次输入的密码不一致')
    return
  }
  ElMessage.success('密码修改功能待实现')
  // TODO: 实现忘记密码逻辑
}

// 获取验证码
const getVerificationCode = () => {
  if (!phoneForm.value.phone) {
    ElMessage.warning('请先输入手机号')
    return
  }
  ElMessage.success('验证码已发送')
  // TODO: 实现获取验证码逻辑
}

// 获取忘记密码验证码
const getForgotCode = () => {
  if (!forgotForm.value.phone) {
    ElMessage.warning('请先输入手机号')
    return
  }
  ElMessage.success('验证码已发送')
  // TODO: 实现获取验证码逻辑
}
</script>
<style scoped lang="scss">
.divider {
  margin-top: 75px;
  margin-bottom: 10px;
  height: 2px;
  background-color: #aecde9;
}
.header {
  display: flex;
  gap: 5px;
  text-align: center;
  font-family: SourceHanSansCN-Regular;
  font-size: 14px;
  line-height: 48px;
  margin-top: 10px;
  color: #06740b;
  p {
    background: #bbf1b5;
    padding: 6px 0;
    display: flex;
    justify-content: center;
    align-items: center;
    font-weight: bold;
  }
}

// 登录容器样式
.login-container {
  max-width: 560px;
  margin: 100px auto;
  background: white;
  border: 1px solid #000;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.3);
}

// 登录表单样式
.login-form {
  .form-header {
    .tab-nav {
      display: flex;
      border-bottom: 1px solid #e0e0e0;

      .tab-item {
        flex: 1;
        padding: 15px 20px;
        text-align: center;
        cursor: pointer;
        font-size: 14px;
        color: #444;
        transition: all 0.3s ease;
        font-weight: bold;
        position: relative;

        &:hover {
          color: #409eff;
        }

        &.active {
          color: #409eff;

          &::after {
            content: '';
            position: absolute;
            bottom: 0;
            left: 50%;
            transform: translateX(-50%);
            width: auto;
            min-width: 60px;
            height: 2px;
            background-color: #409eff;
          }
        }
      }
    }
  }

  .form-content {
    padding: 30px 100px;

    .el-form-item {
      margin-bottom: 20px;

      .el-input {
        .el-input__wrapper {
          border-radius: 4px;
          box-shadow: 0 0 0 1px #dcdfe6 inset;

          &:hover {
            box-shadow: 0 0 0 1px #c0c4cc inset;
          }

          &.is-focus {
            box-shadow: 0 0 0 1px #409eff inset;
          }
        }
      }
    }

    // 验证码输入框样式
    .verification-input {
      display: flex;
      gap: 10px;

      .el-input {
        flex: 1;
      }

      .get-code-btn {
        width: 120px;
        height: 40px;
        border-radius: 4px;
        font-size: 14px;
        background: #1890ff;
        border-color: #1890ff;

        &:hover {
          background: #1890ff;
          border-color: #1890ff;
        }
      }
    }

    // 登录按钮样式
    .login-btn {
      width: 100%;
      height: 45px;
      background-color: var(--primary-color);
      font-size: 16px;
      font-weight: 500;
      border: none;

      &:hover {
        background: var(--primary-color);
      }
    }

    // 注册按钮样式
    .register-btn {
      width: 100%;
      height: 45px;
      background: #1890ff;
      border-color: #1890ff;
      border-radius: 4px;
      font-size: 16px;
      font-weight: 500;

      &:hover {
        background: #1890ff;
        border-color: #1890ff;
      }
    }

    // 确认修改按钮样式
    .confirm-btn {
      width: 100%;
      height: 45px;
      background: #1890ff;
      border-color: #1890ff;
      border-radius: 4px;
      font-size: 16px;
      font-weight: 500;

      &:hover {
        background: #1890ff;
        border-color: #1890ff;
      }
    }

    // 复选框样式
    .el-checkbox {
      margin: 0 auto;
      :deep(.el-checkbox__label) {
        font-size: 12px;
        color: #000;
      }
    }
  }
}

// 忘记密码导航样式
.forgot-nav {
  .forgot-link {
    color: #000;
    font-size: 14px;
    cursor: pointer;
    margin-right: 20px;

    &:hover {
      text-decoration: underline;
    }

    &.active {
      color: #409eff;
    }
  }
}

// 响应式设计
@media (max-width: 768px) {
  .login-container {
    margin: 20px;
    max-width: none;
  }

  .login-form {
    .form-content {
      padding: 20px 15px;

      .verification-input {
        flex-direction: column;

        .get-code-btn {
          width: 100%;
        }
      }
    }
  }
}
</style>
