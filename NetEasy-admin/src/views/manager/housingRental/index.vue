<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryRef" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="标题" prop="title">
        <el-input
          v-model="queryParams.title"
          placeholder="请输入标题"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所在suburb" prop="suburb">
        <el-input
          v-model="queryParams.suburb"
          placeholder="请输入所在suburb"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="地址" prop="address">
        <el-input
          v-model="queryParams.address"
          placeholder="请输入地址"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="来源" prop="source">
        <el-input
          v-model="queryParams.source"
          placeholder="请输入来源"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="房源是否在City" prop="isInCity">
        <el-input
          v-model="queryParams.isInCity"
          placeholder="请输入房源是否在City"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="室" prop="bedrooms">
        <el-input
          v-model="queryParams.bedrooms"
          placeholder="请输入室"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="卫" prop="bathrooms">
        <el-input
          v-model="queryParams.bathrooms"
          placeholder="请输入卫"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="车库" prop="carport">
        <el-input
          v-model="queryParams.carport"
          placeholder="请输入车库"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="租金" prop="rent">
        <el-input
          v-model="queryParams.rent"
          placeholder="请输入租金"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="可入住时间" prop="availableDate">
        <el-date-picker clearable
          v-model="queryParams.availableDate"
          type="date"
          value-format="YYYY-MM-DD"
          placeholder="请选择可入住时间">
        </el-date-picker>
      </el-form-item>
      <el-form-item label="性别要求" prop="genderRequirement">
        <el-input
          v-model="queryParams.genderRequirement"
          placeholder="请输入性别要求"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="是否能养宠物" prop="petPolicy">
        <el-input
          v-model="queryParams.petPolicy"
          placeholder="请输入是否能养宠物"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="配套设施" prop="supportingFacility">
        <el-input
          v-model="queryParams.supportingFacility"
          placeholder="请输入配套设施"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="周边设施" prop="surroundingFacility">
        <el-input
          v-model="queryParams.surroundingFacility"
          placeholder="请输入周边设施"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系人" prop="contactPerson">
        <el-input
          v-model="queryParams.contactPerson"
          placeholder="请输入联系人"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="联系电话" prop="phoneNumber">
        <el-input
          v-model="queryParams.phoneNumber"
          placeholder="请输入联系电话"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="微信" prop="wechat">
        <el-input
          v-model="queryParams.wechat"
          placeholder="请输入微信"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="QQ" prop="qq">
        <el-input
          v-model="queryParams.qq"
          placeholder="请输入QQ"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="邮箱" prop="email">
        <el-input
          v-model="queryParams.email"
          placeholder="请输入邮箱"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="浏览量" prop="viewCount">
        <el-input
          v-model="queryParams.viewCount"
          placeholder="请输入浏览量"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
        <el-button icon="Refresh" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="Plus"
          @click="handleAdd"
          v-hasPermi="['manager:housingRental:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manager:housingRental:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manager:housingRental:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manager:housingRental:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar v-model:showSearch="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="housingRentalList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="主键" align="center" prop="id" />
      <el-table-column label="标题" align="center" prop="title" />
      <el-table-column label="所在suburb" align="center" prop="suburb" />
      <el-table-column label="地址" align="center" prop="address" />
      <el-table-column label="来源" align="center" prop="source" />
      <el-table-column label="房源是否在City" align="center" prop="isInCity" />
      <el-table-column label="类型" align="center" prop="propertyType" />
      <el-table-column label="室" align="center" prop="bedrooms" />
      <el-table-column label="卫" align="center" prop="bathrooms" />
      <el-table-column label="车库" align="center" prop="carport" />
      <el-table-column label="租金" align="center" prop="rent" />
      <el-table-column label="出租方式" align="center" prop="rentalType" />
      <el-table-column label="可入住时间" align="center" prop="availableDate" width="180">
        <template #default="scope">
          <span>{{ parseTime(scope.row.availableDate, '{y}-{m}-{d}') }}</span>
        </template>
      </el-table-column>
      <el-table-column label="性别要求" align="center" prop="genderRequirement" />
      <el-table-column label="是否能养宠物" align="center" prop="petPolicy" />
      <el-table-column label="配套设施" align="center" prop="supportingFacility" />
      <el-table-column label="周边设施" align="center" prop="surroundingFacility" />
      <el-table-column label="详细信息" align="center" prop="detailedInfo" />
      <el-table-column label="轮播图" align="center" prop="banner" />
      <el-table-column label="联系人" align="center" prop="contactPerson" />
      <el-table-column label="联系电话" align="center" prop="phoneNumber" />
      <el-table-column label="微信" align="center" prop="wechat" />
      <el-table-column label="QQ" align="center" prop="qq" />
      <el-table-column label="邮箱" align="center" prop="email" />
      <el-table-column label="浏览量" align="center" prop="viewCount" />
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
        <template #default="scope">
          <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['manager:housingRental:edit']">修改</el-button>
          <el-button link type="primary" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['manager:housingRental:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>
    
    <pagination
      v-show="total>0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改房屋租赁对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form ref="housingRentalRef" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入标题" />
        </el-form-item>
        <el-form-item label="所在suburb" prop="suburb">
          <el-input v-model="form.suburb" placeholder="请输入所在suburb" />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入地址" />
        </el-form-item>
        <el-form-item label="来源" prop="source">
          <el-input v-model="form.source" placeholder="请输入来源" />
        </el-form-item>
        <el-form-item label="房源是否在City" prop="isInCity">
          <el-input v-model="form.isInCity" placeholder="请输入房源是否在City" />
        </el-form-item>
        <el-form-item label="室" prop="bedrooms">
          <el-input v-model="form.bedrooms" placeholder="请输入室" />
        </el-form-item>
        <el-form-item label="卫" prop="bathrooms">
          <el-input v-model="form.bathrooms" placeholder="请输入卫" />
        </el-form-item>
        <el-form-item label="车库" prop="carport">
          <el-input v-model="form.carport" placeholder="请输入车库" />
        </el-form-item>
        <el-form-item label="租金" prop="rent">
          <el-input v-model="form.rent" placeholder="请输入租金" />
        </el-form-item>
        <el-form-item label="可入住时间" prop="availableDate">
          <el-date-picker clearable
            v-model="form.availableDate"
            type="date"
            value-format="YYYY-MM-DD"
            placeholder="请选择可入住时间">
          </el-date-picker>
        </el-form-item>
        <el-form-item label="性别要求" prop="genderRequirement">
          <el-input v-model="form.genderRequirement" placeholder="请输入性别要求" />
        </el-form-item>
        <el-form-item label="是否能养宠物" prop="petPolicy">
          <el-input v-model="form.petPolicy" placeholder="请输入是否能养宠物" />
        </el-form-item>
        <el-form-item label="配套设施" prop="supportingFacility">
          <el-input v-model="form.supportingFacility" placeholder="请输入配套设施" />
        </el-form-item>
        <el-form-item label="周边设施" prop="surroundingFacility">
          <el-input v-model="form.surroundingFacility" placeholder="请输入周边设施" />
        </el-form-item>
        <el-form-item label="详细信息" prop="detailedInfo">
          <el-input v-model="form.detailedInfo" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="轮播图" prop="banner">
          <el-input v-model="form.banner" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="联系人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入联系人" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phoneNumber">
          <el-input v-model="form.phoneNumber" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="微信" prop="wechat">
          <el-input v-model="form.wechat" placeholder="请输入微信" />
        </el-form-item>
        <el-form-item label="QQ" prop="qq">
          <el-input v-model="form.qq" placeholder="请输入QQ" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" placeholder="请输入邮箱" />
        </el-form-item>
        <el-form-item label="浏览量" prop="viewCount">
          <el-input v-model="form.viewCount" placeholder="请输入浏览量" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script setup name="HousingRental">
import { listHousingRental, getHousingRental, delHousingRental, addHousingRental, updateHousingRental } from "@/api/manager/housingRental"

const { proxy } = getCurrentInstance()

const housingRentalList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    title: null,
    suburb: null,
    address: null,
    source: null,
    isInCity: null,
    propertyType: null,
    bedrooms: null,
    bathrooms: null,
    carport: null,
    rent: null,
    rentalType: null,
    availableDate: null,
    genderRequirement: null,
    petPolicy: null,
    supportingFacility: null,
    surroundingFacility: null,
    detailedInfo: null,
    banner: null,
    contactPerson: null,
    phoneNumber: null,
    wechat: null,
    qq: null,
    email: null,
    viewCount: null,
  },
  rules: {
    title: [
      { required: true, message: "标题不能为空", trigger: "blur" }
    ],
    suburb: [
      { required: true, message: "所在suburb不能为空", trigger: "blur" }
    ],
    address: [
      { required: true, message: "地址不能为空", trigger: "blur" }
    ],
    source: [
      { required: true, message: "来源不能为空", trigger: "blur" }
    ],
    propertyType: [
      { required: true, message: "类型不能为空", trigger: "change" }
    ],
    bedrooms: [
      { required: true, message: "室不能为空", trigger: "blur" }
    ],
    bathrooms: [
      { required: true, message: "卫不能为空", trigger: "blur" }
    ],
    carport: [
      { required: true, message: "车库不能为空", trigger: "blur" }
    ],
    rent: [
      { required: true, message: "租金不能为空", trigger: "blur" }
    ],
    rentalType: [
      { required: true, message: "出租方式不能为空", trigger: "change" }
    ],
    availableDate: [
      { required: true, message: "可入住时间不能为空", trigger: "blur" }
    ],
    contactPerson: [
      { required: true, message: "联系人不能为空", trigger: "blur" }
    ],
    phoneNumber: [
      { required: true, message: "联系电话不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询房屋租赁列表 */
function getList() {
  loading.value = true
  listHousingRental(queryParams.value).then(response => {
    housingRentalList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
function cancel() {
  open.value = false
  reset()
}

// 表单重置
function reset() {
  form.value = {
    id: null,
    title: null,
    suburb: null,
    address: null,
    source: null,
    isInCity: null,
    propertyType: null,
    bedrooms: null,
    bathrooms: null,
    carport: null,
    rent: null,
    rentalType: null,
    availableDate: null,
    genderRequirement: null,
    petPolicy: null,
    supportingFacility: null,
    surroundingFacility: null,
    detailedInfo: null,
    banner: null,
    contactPerson: null,
    phoneNumber: null,
    wechat: null,
    qq: null,
    email: null,
    viewCount: null,
    createTime: null,
    updateTime: null,
    createBy: null
  }
  proxy.resetForm("housingRentalRef")
}

/** 搜索按钮操作 */
function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery() {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange(selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd() {
  reset()
  open.value = true
  title.value = "添加房屋租赁"
}

/** 修改按钮操作 */
function handleUpdate(row) {
  reset()
  const _id = row.id || ids.value
  getHousingRental(_id).then(response => {
    form.value = response.data
    open.value = true
    title.value = "修改房屋租赁"
  })
}

/** 提交按钮 */
function submitForm() {
  proxy.$refs["housingRentalRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateHousingRental(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addHousingRental(form.value).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete(row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除房屋租赁编号为"' + _ids + '"的数据项？').then(function() {
    return delHousingRental(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => {})
}

/** 导出按钮操作 */
function handleExport() {
  proxy.download('manager/housingRental/export', {
    ...queryParams.value
  }, `housingRental_${new Date().getTime()}.xlsx`)
}

getList()
</script>
