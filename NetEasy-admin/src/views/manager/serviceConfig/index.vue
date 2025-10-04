<template>
  <div class="app-container">
    <el-form
      :model="queryParams"
      ref="queryRef"
      :inline="true"
      v-show="showSearch"
      label-width="68px"
    >
      <el-form-item label="label" prop="alias">
        <el-input
          v-model="queryParams.alias"
          placeholder="请输入"
          clearable
          @keyup.enter="handleQuery"
        />
      </el-form-item>
      <el-form-item label="类型" prop="type">
        <el-select
          v-model="queryParams.type"
          placeholder="请选择类型"
          clearable
          style="width: 200px"
        >
          <el-option
            v-for="item in typeOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="Search" @click="handleQuery"
          >搜索</el-button
        >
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
          v-hasPermi="['manager:serviceConfig:add']"
          >新增</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="Edit"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['manager:serviceConfig:edit']"
          >修改</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manager:serviceConfig:remove']"
          >删除</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manager:serviceConfig:export']"
          >导出</el-button
        >
      </el-col>
      <right-toolbar
        v-model:showSearch="showSearch"
        @queryTable="getList"
      ></right-toolbar>
    </el-row>

    <el-table
      v-loading="loading"
      :data="serviceConfigList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="别名" align="center" prop="alias" />
      <el-table-column label="类型" align="center" prop="type">
        <template #default="scope">
          <el-tag>
            {{ getTypeLabel(scope.row.type) }}
          </el-tag>
        </template>
      </el-table-column>
      <!-- <el-table-column label="label" align="center" prop="dictLabel" /> -->
      <!-- <el-table-column
        label="value"
        align="center"
        prop="dictValue"
        show-overflow-tooltip
      /> -->
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
      >
        <template #default="scope">
          <el-button
            link
            type="primary"
            icon="Edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['manager:serviceConfig:edit']"
            >修改</el-button
          >
          <el-button
            link
            type="primary"
            icon="Delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['manager:serviceConfig:remove']"
            >删除</el-button
          >
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      v-model:page="queryParams.pageNum"
      v-model:limit="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改房屋租赁配置对话框 -->
    <el-dialog :title="title" v-model="open" width="600px" append-to-body>
      <el-form
        ref="serviceConfigRef"
        :model="form"
        :rules="rules"
        label-width="80px"
      >
        <el-form-item label="配置名称" prop="dictLabel">
          <el-input
            v-model="form.dictLabel"
            placeholder="请输入配置名称"
            :disabled="form.id != null"
          />
        </el-form-item>

        <el-form-item label="别名" prop="alias">
          <el-input v-model="form.alias" placeholder="请输入别名" />
        </el-form-item>

        <el-form-item label="类型" prop="type">
          <el-select
            v-model="form.type"
            placeholder="请选择类型"
            @change="typeChange"
            style="width: 100%"
          >
            <el-option
              v-for="item in typeOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </el-form-item>

        <el-form-item label="配置值">
          <div class="value-table-container">
            <div class="table-header">
              <span>配置值列表</span>
              <el-button
                type="primary"
                size="small"
                icon="Plus"
                @click="addValueItem"
                >添加</el-button
              >
            </div>
            <el-table
              :data="form.dictValue"
              border
              style="width: 100%"
              max-height="300"
            >
              <el-table-column
                label="序号"
                type="index"
                width="60"
                align="center"
              />
              <el-table-column label="值" align="center">
                <template #default="scope">
                  <el-input
                    v-model="scope.row.value"
                    placeholder="请输入配置值"
                    size="small"
                  />
                </template>
              </el-table-column>
              <el-table-column label="操作" width="80" align="center">
                <template #default="scope">
                  <el-button
                    type="danger"
                    size="small"
                    icon="Delete"
                    @click="removeValueItem(scope.$index)"
                    >删除</el-button
                  >
                </template>
              </el-table-column>
            </el-table>
          </div>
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

<script setup name="ServiceConfig">
import { listServiceConfig, getServiceConfig, delServiceConfig, addServiceConfig, updateServiceConfig } from "@/api/manager/serviceConfig"

const { proxy } = getCurrentInstance()

const serviceConfigList = ref([])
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
    alias: null,
    type: null,
  },
  rules: {
    dictLabel: [
      { required: true, message: "配置名称不能为空", trigger: "blur" }
    ],
    alias: [
      { required: true, message: "别名不能为空", trigger: "blur" }
    ],
    type: [
      { required: true, message: "类型不能为空", trigger: "change" }
    ]
  }
})

const { queryParams, form, rules } = toRefs(data)

// 类型选项数据
const typeOptions = ref([
  { value: 0, label: '房屋租赁' },
  { value: 1, label: '求职招聘' },
  { value: 2, label: '车辆交易' },
  { value: 3, label: '生活服务' },
  { value: 4, label: '超级市场' },
])

// 获取类型标签
function getTypeLabel (type) {
  const option = typeOptions.value.find(item => item.value == type)
  return option ? option.label : '未知'
}

/** 查询房屋租赁配置列表 */
function getList () {
  loading.value = true
  listServiceConfig(queryParams.value).then(response => {
    serviceConfigList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

// 取消按钮
function cancel () {
  open.value = false
  reset()
}

// 表单重置
function reset () {
  form.value = {
    id: null,
    dictLabel: null,
    alias: null,
    type: null,
    dictValue: []
  }
  proxy.resetForm("serviceConfigRef")
}

/** 搜索按钮操作 */
function handleQuery () {
  queryParams.value.pageNum = 1
  getList()
}

/** 重置按钮操作 */
function resetQuery () {
  proxy.resetForm("queryRef")
  handleQuery()
}

// 多选框选中数据
function handleSelectionChange (selection) {
  ids.value = selection.map(item => item.id)
  single.value = selection.length != 1
  multiple.value = !selection.length
}

/** 新增按钮操作 */
function handleAdd () {
  reset()
  open.value = true
  title.value = "添加房屋租赁配置"
  form.value.type = localStorage.getItem('serviceConfigType') * 1
}

/** 修改按钮操作 */
function handleUpdate (row) {
  reset()
  const _id = row.id || ids.value
  getServiceConfig(_id).then(response => {
    form.value = response.data
    // 如果dictValue是字符串，转换为数组格式
    if (typeof form.value.dictValue === 'string') {
      try {
        form.value.dictValue = JSON.parse(form.value.dictValue)
      } catch (e) {
        form.value.dictValue = []
      }
    }
    // 确保dictValue是数组格式
    if (!Array.isArray(form.value.dictValue)) {
      form.value.dictValue = []
    }
    open.value = true
    title.value = "修改房屋租赁配置"
  })
}

/** 提交按钮 */
function submitForm () {
  proxy.$refs["serviceConfigRef"].validate(valid => {
    if (valid) {
      // 准备提交数据，将dictValue数组转换为JSON字符串
      const submitData = {
        ...form.value,
        dictValue: JSON.stringify(form.value.dictValue)
      }

      if (form.value.id != null) {
        updateServiceConfig(submitData).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addServiceConfig(submitData).then(response => {
          proxy.$modal.msgSuccess("新增成功")
          open.value = false
          getList()
        })
      }
    }
  })
}

/** 删除按钮操作 */
function handleDelete (row) {
  const _ids = row.id || ids.value
  proxy.$modal.confirm('是否确认删除房屋租赁配置编号为"' + _ids + '"的数据项？').then(function () {
    return delServiceConfig(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport () {
  proxy.download('manager/serviceConfig/export', {
    ...queryParams.value
  }, `serviceConfig_${new Date().getTime()}.xlsx`)
}

/** 添加配置值项 */
function addValueItem () {
  form.value.dictValue.push({
    value: ''
  })
}

/** 删除配置值项 */
function removeValueItem (index) {
  form.value.dictValue.splice(index, 1)
}

function typeChange (e) {
  localStorage.setItem('serviceConfigType', e)
}

getList()
</script>

<style scoped>
.value-table-container {
  border: 1px solid #dcdfe6;
  border-radius: 4px;
  padding: 10px;
  width: 100%;
}

.table-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 10px;
  font-weight: 500;
  color: #606266;
}

.table-header span {
  font-size: 14px;
}
</style>
