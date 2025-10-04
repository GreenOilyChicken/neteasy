<template>
  <div class="appContainer">
    <el-form class="queryForm">
      <div class="formItem city">
        <label>城市</label>
        <div class="formProp fontBlack">
          <span
            :class="{ cityActive: queryParams.city === 'Melbourne' }"
            @click="handleCityChange('Melbourne')"
            >墨尔本-VIC</span
          >
          <span
            :class="{ cityActive: queryParams.city === 'Sydney' }"
            @click="handleCityChange('Sydney')"
            >悉尼-NSW</span
          >
        </div>
      </div>
      <div class="formItem" :style="{ alignItems: suburbAlignItems }">
        <label>热门区域</label>
        <div class="formProp" ref="suburbPropRef">
          <span
            :class="{ ortherActive: queryParams.suburb === '' }"
            @click="handleSuburbChange('')"
            >不限</span
          >
          <span
            v-for="area in popularAreas"
            :key="area"
            :class="{ ortherActive: queryParams.suburb === area }"
            @click="handleSuburbChange(area)"
            >{{ area }}</span
          >
          <el-select-v2
            v-model="queryParams.suburb"
            placeholder="选择更多区域"
            style="width: 160px"
            :options="areaOptions"
            @change="handleQuery"
            filterable
          />
        </div>
      </div>
      <div class="formItem">
        <label>类型</label>
        <div class="formProp fontBlack">
          <span
            :class="{ ortherActive: queryParams.propertyType === '' }"
            @click="handlePropertyTypeChange('')"
            >不限</span
          >
          <span
            v-for="type in propertyTypes"
            :key="type"
            :class="{ ortherActive: queryParams.propertyType === type }"
            @click="handlePropertyTypeChange(type)"
            >{{ type }}</span
          >
        </div>
      </div>
      <div class="formItem">
        <label>来源</label>
        <div class="formProp">
          <span
            :class="{ ortherActive: queryParams.source === '' }"
            @click="handleSourceChange('')"
            >不限</span
          >
          <span
            :class="{ ortherActive: queryParams.source === '个人（Private）' }"
            @click="handleSourceChange('个人（Private）')"
            >个人（Private）</span
          >
          <span
            :class="{ ortherActive: queryParams.source === '中介（Agency）' }"
            @click="handleSourceChange('中介（Agency）')"
            >中介（Agency）</span
          >
        </div>
      </div>
      <div class="formItem">
        <label>发布时间</label>
        <div class="formProp">
          <span
            :class="{ ortherActive: queryParams.publishTime === '' }"
            @click="handlePublishTimeChange('')"
            >不限</span
          >
          <span
            :class="{ ortherActive: queryParams.publishTime === '1' }"
            @click="handlePublishTimeChange('1')"
            >1天内</span
          >
          <span
            :class="{ ortherActive: queryParams.publishTime === '3' }"
            @click="handlePublishTimeChange('3')"
            >3天内</span
          >
          <span
            :class="{ ortherActive: queryParams.publishTime === '7' }"
            @click="handlePublishTimeChange('7')"
            >7天内</span
          >
          <span
            :class="{ ortherActive: queryParams.publishTime === '30' }"
            @click="handlePublishTimeChange('30')"
            >30天内</span
          >
        </div>
      </div>
      <div class="formItem">
        <label>出租方式</label>
        <div class="formProp">
          <span
            :class="{ ortherActive: queryParams.rentalType === '' }"
            @click="handleRentalTypeChange('')"
            >不限</span
          >
          <span
            v-for="type in rentalTypes"
            :key="type"
            :class="{ ortherActive: queryParams.rentalType === type }"
            @click="handleRentalTypeChange(type)"
            >{{ type }}</span
          >
        </div>
      </div>
      <div class="formItem" style="align-items: center">
        <label>租金（per week）</label>
        <div class="formProp">
          <span
            :class="{
              ortherActive: !queryParams.minRent && !queryParams.maxRent,
            }"
            @click="handleRentRangeChange('', '')"
            >不限</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '0' && queryParams.maxRent === '100',
            }"
            @click="handleRentRangeChange('0', '100')"
            >$100以下</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '100' && queryParams.maxRent === '150',
            }"
            @click="handleRentRangeChange('100', '150')"
            >$100-150</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '150' && queryParams.maxRent === '200',
            }"
            @click="handleRentRangeChange('150', '200')"
            >$150-200</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '200' && queryParams.maxRent === '300',
            }"
            @click="handleRentRangeChange('200', '300')"
            >$200-300</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '300' && queryParams.maxRent === '500',
            }"
            @click="handleRentRangeChange('300', '500')"
            >$300-500</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '500' && queryParams.maxRent === '1000',
            }"
            @click="handleRentRangeChange('500', '1000')"
            >$500-1000</span
          >
          <span
            :class="{
              ortherActive:
                queryParams.minRent === '1000' && queryParams.maxRent === '',
            }"
            @click="handleRentRangeChange('1000', '')"
            >$1000以上</span
          >
          <span style="display: flex">
            <el-input
              v-model="customMinRent"
              style="width: 100px"
              placeholder="最低"
            ></el-input>
            <span style="line-height: 32px">&nbsp;&nbsp;—&nbsp;&nbsp;</span>
            <el-input
              v-model="customMaxRent"
              style="width: 100px"
              placeholder="最高"
            ></el-input>
          </span>
          <el-button
            type="primary"
            style="background-color: #215cf6"
            @click="handleCustomRentSearch"
            >搜索</el-button
          >
        </div>
      </div>
      <div class="formItem">
        <label>是否能养宠物</label>
        <div class="formProp">
          <span
            :class="{ ortherActive: queryParams.petPolicy === '' }"
            @click="handlePetPolicyChange('')"
            >不限</span
          >
          <span
            :class="{ ortherActive: queryParams.petPolicy === '能' }"
            @click="handlePetPolicyChange('能')"
            >能</span
          >
          <span
            :class="{ ortherActive: queryParams.petPolicy === '否' }"
            @click="handlePetPolicyChange('否')"
            >否</span
          >
        </div>
      </div>
      <div class="divider"></div>
      <div class="formItem" style="display: flex; align-items: center">
        <label>条件：</label>
        <span
          v-for="(condition, index) in activeConditions"
          :key="index"
          class="conditionsItem"
          :class="{ 'non-removable': !condition.removable }"
        >
          {{ condition.label }}
          <el-icon
            v-if="condition.removable"
            @click="removeCondition(condition.key)"
            style="margin-left: 5px; cursor: pointer"
            ><Close
          /></el-icon>
        </span>
        <div class="clearConditions" @click="clearAllConditions">
          <el-icon style="margin: 0 3px"><Delete /></el-icon>清空全部条件
        </div>
      </div>
    </el-form>
  </div>
</template>
<script setup>
import { ref, computed, onMounted, watch, nextTick, onBeforeUnmount } from "vue"
import { listMelbourneSuburb, listSydneySuburb, listHotAreas } from "@/api/serviceConfig"

// 定义 emit
const emit = defineEmits(['query'])

// DOM 引用
const suburbPropRef = ref(null)

// 查询参数
const queryParams = ref({
  city: 'Melbourne',
  suburb: '',
  propertyType: '',
  source: '',
  publishTime: '',
  rentalType: '',
  minRent: '',
  maxRent: '',
  petPolicy: ''
})

// 自定义租金输入
const customMinRent = ref('')
const customMaxRent = ref('')

// 热门区域
const popularAreas = ref([])

// 所有区域
const allAreas = ref([])

// 将区域数组转换为 el-select-v2 所需的格式
const areaOptions = computed(() => {
  return allAreas.value.map(area => ({
    label: area,
    value: area
  }))
})

// 区域区域对齐方式
const suburbAlignItems = ref('center')

// 检查是否超过一行
const checkSuburbWrapping = () => {
  nextTick(() => {
    if (suburbPropRef.value) {
      const children = Array.from(suburbPropRef.value.children)
      if (children.length > 1) {
        // 获取第一个和最后一个元素的位置
        const firstTop = children[0].offsetTop
        const lastTop = children[children.length - 2].offsetTop

        // 如果位置不同，说明换行了
        suburbAlignItems.value = firstTop !== lastTop ? 'start' : 'center'
      }
    }
  })
}

// 房屋类型
const propertyTypes = ref(['Apartment', 'Unit', 'House', 'Townhouse', 'Villa'])

// 出租方式
const rentalTypes = ref(['整租', '转租', '单间', '客厅', '床位', '车位', '其他'])

// 加载热门区域
const loadHotAreas = async (city) => {
  try {
    const response = await listHotAreas(city)
    if (response && response.code === 200) {
      popularAreas.value = response.rows || []
    }
  } catch (error) {
    console.error('加载热门区域失败:', error)
    popularAreas.value = []
  }
}

// 加载区域列表
const loadSuburbs = async (city) => {
  try {
    let response
    if (city === 'Melbourne') {
      response = await listMelbourneSuburb()
    } else if (city === 'Sydney') {
      response = await listSydneySuburb()
    }

    if (response && response.code === 200) {
      allAreas.value = response.rows || []
    }
  } catch (error) {
    console.error('加载区域列表失败:', error)
    allAreas.value = []
  }
}

// 监听城市变化，加载对应区域和热门区域
watch(() => queryParams.value.city, (newCity) => {
  loadSuburbs(newCity)
  loadHotAreas(newCity).then(_ => {
    checkSuburbWrapping()
  })
  // 切换城市时清空区域选择
  queryParams.value.suburb = ''
}, { immediate: true })

// 组件挂载时加载初始数据
onMounted(() => {
  // const currentCity = queryParams.value.city
  // loadSuburbs(currentCity)
  // loadHotAreas(currentCity)

  // 监听窗口大小变化
  window.addEventListener('resize', checkSuburbWrapping)
})

// 组件卸载时移除监听
onBeforeUnmount(() => {
  window.removeEventListener('resize', checkSuburbWrapping)
})

// 计算激活的条件标签
const activeConditions = computed(() => {
  const conditions = []

  // 城市始终显示，不可删除
  if (queryParams.value.city) {
    const cityLabel = queryParams.value.city === 'Melbourne' ? '墨尔本-VIC' : '悉尼-NSW'
    conditions.push({ key: 'city', label: cityLabel, removable: false })
  }

  if (queryParams.value.suburb) {
    conditions.push({ key: 'suburb', label: queryParams.value.suburb, removable: true })
  }

  if (queryParams.value.propertyType) {
    conditions.push({ key: 'propertyType', label: queryParams.value.propertyType, removable: true })
  }

  if (queryParams.value.source) {
    const sourceLabel = queryParams.value.source === '个人（Private）' ? '个人' : '中介'
    conditions.push({ key: 'source', label: sourceLabel, removable: true })
  }

  if (queryParams.value.publishTime) {
    conditions.push({ key: 'publishTime', label: `${queryParams.value.publishTime}天内`, removable: true })
  }

  if (queryParams.value.rentalType) {
    conditions.push({ key: 'rentalType', label: queryParams.value.rentalType, removable: true })
  }

  if (queryParams.value.minRent || queryParams.value.maxRent) {
    let label = '$'
    if (queryParams.value.minRent) label += queryParams.value.minRent
    label += '-'
    if (queryParams.value.maxRent) label += queryParams.value.maxRent
    conditions.push({ key: 'rent', label, removable: true })
  }

  if (queryParams.value.petPolicy) {
    const petLabel = queryParams.value.petPolicy === '能' ? '可养宠物' : '不可养宠物'
    conditions.push({ key: 'petPolicy', label: petLabel, removable: true })
  }

  return conditions
})

// 处理查询
const handleQuery = () => {
  emit('query', { ...queryParams.value })
}

// 城市变更
const handleCityChange = (city) => {
  queryParams.value.city = city
  handleQuery()
}

// 区域变更
const handleSuburbChange = (suburb) => {
  queryParams.value.suburb = suburb
  handleQuery()
}

// 房屋类型变更
const handlePropertyTypeChange = (type) => {
  queryParams.value.propertyType = type
  handleQuery()
}

// 来源变更
const handleSourceChange = (source) => {
  queryParams.value.source = source
  handleQuery()
}

// 发布时间变更
const handlePublishTimeChange = (time) => {
  queryParams.value.publishTime = time
  handleQuery()
}

// 出租方式变更
const handleRentalTypeChange = (type) => {
  queryParams.value.rentalType = type
  handleQuery()
}

// 租金范围变更
const handleRentRangeChange = (min, max) => {
  queryParams.value.minRent = min
  queryParams.value.maxRent = max
  customMinRent.value = ''
  customMaxRent.value = ''
  handleQuery()
}

// 自定义租金搜索
const handleCustomRentSearch = () => {
  queryParams.value.minRent = customMinRent.value
  queryParams.value.maxRent = customMaxRent.value
  handleQuery()
}

// 宠物变更
const handlePetPolicyChange = (allowed) => {
  queryParams.value.petPolicy = allowed
  handleQuery()
}

// 移除单个条件
const removeCondition = (key) => {
  // 城市条件不可删除
  if (key === 'city') {
    return
  }

  if (key === 'rent') {
    queryParams.value.minRent = ''
    queryParams.value.maxRent = ''
    customMinRent.value = ''
    customMaxRent.value = ''
  } else {
    queryParams.value[key] = ''
  }
  handleQuery()
}

// 清空所有条件
const clearAllConditions = () => {
  // 保存当前城市
  const currentCity = queryParams.value.city

  queryParams.value = {
    city: currentCity, // 保持当前城市不变
    suburb: '',
    propertyType: '',
    source: '',
    publishTime: '',
    rentalType: '',
    minRent: '',
    maxRent: '',
    petPolicy: ''
  }
  customMinRent.value = ''
  customMaxRent.value = ''
  handleQuery()
}

</script>
<style scoped lang="scss">
.appContainer {
  margin-top: 0px !important;
}
.queryForm {
  background-color: #f8f8f8;
  padding: 5px 15px;
}
.formItem {
  margin: 10px 0;
  font-size: 14px;
  display: grid;
  grid-template-columns: 1fr 6fr;
  font-family: SourceHanSansCN-Normal;
  .formProp {
    display: flex;
    gap: 14px;
    align-items: center;
    flex-wrap: wrap;
    span {
      cursor: pointer;
      color: #444;
    }
  }
  .fontBlack {
    span {
      color: black;
      font-weight: bold;
    }
  }
}
.city {
  font-weight: bold;
  margin-bottom: 40px;
}
.cityActive {
  color: #2338fd !important;
  font-weight: bold;
}
.ortherActive {
  color: rgb(85, 129, 220) !important;
  font-weight: bold;
}
.divider {
  height: 1px;
  background-color: #bbb;
}
.conditionsItem {
  border-radius: 2px;
  border: 1px solid rgb(85, 129, 220);
  padding: 2px 12px;
  margin-left: 8px;
  font-family: SourceHanSansCN-Normal;
  font-size: 14px;
  color: rgb(31, 102, 199);
  display: inline-flex;
  align-items: center;

  &.non-removable {
    background-color: rgba(85, 129, 220, 0.1);
    cursor: default;
  }
}
.clearConditions {
  cursor: pointer;
  margin-left: 16px;
  color: #777;

  &:hover {
    color: #333;
  }
}
</style>
