<template>
  <div class="app-container">
    <el-form
      :model="queryParams"
      ref="queryRef"
      :inline="true"
      v-show="showSearch"
      label-width="68px"
    >
      <el-form-item label="城市" prop="city">
        <el-select
          v-model="queryParams.city"
          placeholder="请选择城市"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="item in cityOptions"
            :key="item.value"
            :label="item.label"
            :value="item.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="名称" prop="name">
        <el-select
          v-model="queryParams.name"
          placeholder="请选择名称"
          clearable
          filterable
          style="width: 240px"
          :disabled="!queryParams.city"
        >
          <el-option
            v-for="item in querySuburbList"
            :key="item.id"
            :label="item.name"
            :value="item.name"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="是否停用" prop="isActive">
        <el-select
          v-model="queryParams.isActive"
          placeholder="请选择状态"
          clearable
          style="width: 240px"
        >
          <el-option
            v-for="item in isActiveOptions"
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
          v-hasPermi="['manager:hotAreas:add']"
          >新增</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="Delete"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['manager:hotAreas:remove']"
          >删除</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="Download"
          @click="handleExport"
          v-hasPermi="['manager:hotAreas:export']"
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
      :data="hotAreasList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="id" align="center" prop="id" />
      <el-table-column label="名称" align="center" prop="name" />
      <el-table-column label="城市" align="center" prop="city" />
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
      >
        <template #default="scope">
          <el-switch
            v-model="scope.row.isActive"
            :active-value="1"
            :inactive-value="0"
            active-text="启用"
            inactive-text="停用"
            @change="handleStatusChange(scope.row)"
            v-hasPermi="['manager:hotAreas:edit']"
          />
          <el-button
            link
            type="primary"
            icon="Delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['manager:hotAreas:remove']"
            style="margin-left: 10px"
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

    <!-- 添加或修改热门区域对话框 -->
    <el-dialog :title="title" v-model="open" width="500px" append-to-body>
      <el-form
        ref="hotAreasRef"
        :model="form"
        :rules="rules"
        label-width="80px"
      >
        <el-form-item label="城市" prop="city">
          <el-select
            v-model="form.city"
            placeholder="请选择城市"
            clearable
            style="width: 100%"
          >
            <el-option
              v-for="item in cityOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="名称" prop="name">
          <el-select
            v-model="form.name"
            placeholder="请选择名称"
            clearable
            filterable
            style="width: 100%"
            :disabled="!form.city"
          >
            <el-option
              v-for="item in suburbList"
              :key="item.id"
              :label="item.name"
              :value="item.name"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="是否停用" prop="isActive">
          <el-select
            v-model="form.isActive"
            placeholder="请选择状态"
            clearable
            style="width: 100%"
          >
            <el-option
              v-for="item in isActiveOptions"
              :key="item.value"
              :label="item.label"
              :value="item.value"
            />
          </el-select>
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

<script setup name="HotAreas">
import { listHotAreas, getHotAreas, delHotAreas, addHotAreas, updateHotAreas } from "@/api/manager/hotAreas"
import { listMelbourneSuburb } from "@/api/manager/melbourneSuburb"
import { listSydneySuburb } from "@/api/manager/sydneySuburb"

const { proxy } = getCurrentInstance()

const hotAreasList = ref([])
const open = ref(false)
const loading = ref(true)
const showSearch = ref(true)
const ids = ref([])
const single = ref(true)
const multiple = ref(true)
const total = ref(0)
const title = ref("")
const suburbList = ref([]) // 表单用的suburb列表
const querySuburbList = ref([]) // 查询表单用的suburb列表

// 城市选项
const cityOptions = [
  { label: 'Melbourne', value: 'Melbourne' },
  { label: 'Sydney', value: 'Sydney' }
]

// 是否停用选项
const isActiveOptions = [
  { label: '启用', value: 1 },
  { label: '停用', value: 0 }
]

const data = reactive({
  form: {
  },
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    name: null,
    isActive: null,
    city: null,
  },
  rules: {
    name: [
      { required: true, message: "名称不能为空", trigger: "blur" }
    ],
    city: [
      { required: true, message: "城市不能为空", trigger: "blur" }
    ],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询热门区域列表 */
function getList () {
  loading.value = true
  listHotAreas(queryParams.value).then(response => {
    hotAreasList.value = response.rows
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
    name: null,
    isActive: null,
    city: null,
    createTime: null,
    updateTime: null
  }
  suburbList.value = []
  proxy.resetForm("hotAreasRef")
}

// 根据城市加载suburb列表
function loadSuburbList (city) {
  if (!city) {
    suburbList.value = []
    return
  }

  const apiCall = city === 'Melbourne' ? listMelbourneSuburb : listSydneySuburb
  apiCall({ pageNum: 1, pageSize: 10000, isActive: 1 }).then(response => {
    suburbList.value = response.rows || []
  })
}

// 根据城市加载查询suburb列表
function loadQuerySuburbList (city) {
  if (!city) {
    querySuburbList.value = []
    return
  }

  const apiCall = city === 'Melbourne' ? listMelbourneSuburb : listSydneySuburb
  apiCall({ pageNum: 1, pageSize: 10000, isActive: 1 }).then(response => {
    querySuburbList.value = response.rows || []
  })
}

// 监听表单城市变化
watch(() => form.value.city, (newCity) => {
  // 城市变化时清空名称
  form.value.name = null
  loadSuburbList(newCity)
})

// 监听查询表单城市变化
watch(() => queryParams.value.city, (newCity) => {
  // 城市变化时清空名称
  queryParams.value.name = null
  loadQuerySuburbList(newCity)
})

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
  form.value.isActive = 1
  open.value = true
  title.value = "添加热门区域"
}

/** 停用状态切换 */
function handleStatusChange (row) {
  const text = row.isActive === 1 ? '启用' : '停用'
  proxy.$modal.confirm(`确认要${text}"${row.name}"吗？`).then(function () {
    return updateHotAreas({
      id: row.id,
      name: row.name,
      city: row.city,
      isActive: row.isActive
    })
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess(`${text}成功`)
  }).catch(() => {
    // 如果取消或失败，恢复原状态
    row.isActive = row.isActive === 1 ? 0 : 1
  })
}

/** 提交按钮 */
function submitForm () {
  proxy.$refs["hotAreasRef"].validate(valid => {
    if (valid) {
      if (form.value.id != null) {
        updateHotAreas(form.value).then(response => {
          proxy.$modal.msgSuccess("修改成功")
          open.value = false
          getList()
        })
      } else {
        addHotAreas(form.value).then(response => {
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
  proxy.$modal.confirm('是否确认删除热门区域编号为"' + _ids + '"的数据项？').then(function () {
    return delHotAreas(_ids)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess("删除成功")
  }).catch(() => { })
}

/** 导出按钮操作 */
function handleExport () {
  proxy.download('manager/hotAreas/export', {
    ...queryParams.value
  }, `hotAreas_${new Date().getTime()}.xlsx`)
}

getList()
</script>
