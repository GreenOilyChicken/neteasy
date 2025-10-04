<template>
  <div class="">
    <div class="housingList" style="padding-top: 20px" v-loading="loading">
      <div
        v-for="(item, index) in housingList"
        :key="index"
        class="housingListItem"
      >
        <div style="height: 82px">
          <div class="housingListItemContent">
            <div style="display: flex">
              <div v-if="item.cover" style="width: 123px; margin-right: 15px">
                <img @click="gotoDetail(item)" :src="item.cover" alt="" />
              </div>
              <div
                style="max-width: 400px"
                :style="{
                  maxWidth: item.cover ? '400px' : '600px',
                }"
              >
                <a @click="gotoDetail(item)" class="housingListItemTitle">{{
                  item.title
                }}</a
                ><br />
                <span class="housingListItemInfo"
                  >{{ item.serviceType }} | {{ item.viewCount }}浏览 |
                  {{ item.commentCount }}评论 |
                  {{ formatTimeAgo(item.updateTime) }}
                </span>
              </div>
            </div>
            <div>
              <div
                class="serviceListItemStatus"
                :style="{
                  color: item.status === '已上线' ? '#1fd14a' : '#999',
                }"
              >
                {{ item.status }}
              </div>
              <div :style="{ marginTop: item.cover ? '30px' : '15px' }">
                <el-button
                  v-if="item.status === '已上线'"
                  style="background: #1fd14a"
                  size="small"
                  class="postBtn"
                  @click="handleTop(item)"
                  >顶贴</el-button
                >
                <el-button
                  v-if="item.status === '已上线'"
                  style="background: #fea141"
                  class="postBtn"
                  size="small"
                  @click="handleEdit(item)"
                  >编辑</el-button
                >
                <el-button
                  v-if="item.status === '已上线'"
                  style="background: #4280e3"
                  class="postBtn"
                  size="small"
                  @click="handleOffline(item)"
                  >下线</el-button
                >
                <el-button
                  v-if="item.status === '已下线'"
                  style="background: #1fd14a"
                  class="postBtn"
                  size="small"
                  @click="handleOnline(item)"
                  >上线</el-button
                >
              </div>
            </div>
          </div>
        </div>
        <hr :style="{ marginTop: item.cover ? '15px' : '0' }" />
      </div>

      <!-- 空状态 -->
      <el-empty
        v-if="!loading && housingList.length === 0"
        description="暂无发布数据"
      />

      <el-pagination
        v-if="total > 0"
        background
        layout="->,prev, pager, next"
        v-model:current-page="queryParams.pageNum"
        v-model:page-size="queryParams.pageSize"
        :total="total"
        next-text="下一页"
        prev-text="上一页"
        style="margin: 30px 0"
        @current-change="loadData"
      />
    </div>
  </div>
</template>
<script setup>
import { ref, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import { useRouter } from 'vue-router'
import { getMyPostList, onlinePost, offlinePost, topPost } from '@/api/user'
import { formatTimeAgo } from '@/utils/datetimeUtils'

const router = useRouter()

// 数据状态
const housingList = ref([])
const loading = ref(false)
const total = ref(0)

// 查询参数
const queryParams = ref({
  pageNum: 1,
  pageSize: 20
})

// 加载数据
const loadData = async () => {
  loading.value = true
  try {
    const res = await getMyPostList(queryParams.value)
    if (res.code === 200) {
      housingList.value = res.rows || []
      total.value = res.total
    }
  } catch (error) {
    console.error('加载数据失败:', error)
    ElMessage.error('加载数据失败')
  } finally {
    loading.value = false
  }
}

// 跳转详情
const gotoDetail = (item) => {
  if (item.serviceType === '房屋租赁') {
    router.push(`/property-rent/${item.id}`)
  }
}

// 顶贴
const handleTop = async (item) => {
  try {
    await ElMessageBox.confirm('确定要顶贴吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'info'
    })
    await topPost(item.serviceType, item.id)
    ElMessage.success('顶贴成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('顶贴失败:', error)
      ElMessage.error('顶贴失败')
    }
  }
}

// 编辑
const handleEdit = (item) => {
  ElMessage.info('编辑功能待实现')
  // TODO: 跳转到编辑页面
  // router.push(`/user/post/edit/${item.id}`)
}

// 下线
const handleOffline = async (item) => {
  try {
    await ElMessageBox.confirm('确定要下线该帖子吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })
    await offlinePost(item.serviceType, item.id)
    ElMessage.success('下线成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('下线失败:', error)
      ElMessage.error('下线失败')
    }
  }
}

// 上线
const handleOnline = async (item) => {
  try {
    await ElMessageBox.confirm('确定要上线该帖子吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'info'
    })
    await onlinePost(item.serviceType, item.id)
    ElMessage.success('上线成功')
    loadData()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('上线失败:', error)
      ElMessage.error('上线失败')
    }
  }
}

// 组件挂载
onMounted(() => {
  loadData()
})
</script>
<style scoped lang="scss">
.housingListItem {
  hr {
    border: none;
    height: 1px;
    background-color: #e5e5e5;
    margin: 15px 0;
  }
  .housingListItemContent {
    font-family: SourceHanSansCN-Regular;
    display: flex;
    justify-content: space-between;
    img {
      width: 123px;
      height: 82px;
      border-radius: 2px;
      background-color: rgb(51, 51, 51);
      object-fit: cover;
      object-position: center center;
      cursor: pointer;
    }
    .housingListItemTitle {
      font-size: 18px;
      line-height: 28px;
      text-align: left;
    }
    .housingListItemTitle:hover {
      color: red;
    }
    .housingListItemInfo {
      font-size: 14px;
      font-weight: 400;
      color: rgb(153, 153, 153);
      text-align: right;
    }
    .serviceListItemStatus {
      font-size: 14px;
      font-weight: 400;
      color: #1fd14a;
      text-align: right;
    }
    .housingListItemCreateTime {
      font-size: 14px;
      font-weight: 400;
      color: rgb(153, 153, 153);
      text-align: right;
    }
    .postBtn {
      padding: 4px 8px;
      color: #fff;
      border: none;
      border-radius: 0px;
    }
  }
}
:deep(.btn-prev),
:deep(.btn-next) {
  padding: 5px 10px;
}
</style>
