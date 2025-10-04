<template>
  <div class="appContainer">
    <div class="divider"></div>
    <el-breadcrumb separator=">">
      <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      <el-breadcrumb-item :to="{ path: '/property-rent' }"
        >房屋租赁</el-breadcrumb-item
      >
      <el-breadcrumb-item>发布</el-breadcrumb-item>
    </el-breadcrumb>
    <div class="header">
      <p style="width: 100%">
        尊微的澳测网易用户，请避免未见面提前支付订全，押全等任有费用，请于对方当面沟通，确认资质及条款，谨防上当。<br />
        感谢140万在澳华人的选择，澳洲网易www.163.com.au祝您海外工作生活一切顺利！
      </p>
      <p style="color: black; position: relative; width: 145px">
        欢迎联系我们
        <img
          class="contactCode"
          src="@/assets/images/contact_code.png"
          alt=""
        />
      </p>
    </div>
    <div class="form">
      <el-form :rules="rules" label-width="auto" :model="form" ref="formRef">
        <el-form-item label="标题" prop="title">
          <el-input v-model="form.title" placeholder="请输入标题"></el-input>
        </el-form-item>
        <el-form-item label="所在suburb" prop="suburb">
          <el-select v-model="form.city" @change="handleCityChange">
            <el-option label="墨尔本 VIC" value="Melbourne"></el-option>
            <el-option label="悉尼 NSW" value="Sydney"></el-option>
          </el-select>
          <el-select-v2
            v-model="suburb"
            :options="
              suburbOptions.map((item) => ({ label: item, value: item }))
            "
            filterable
            style="margin-left: 30px"
            placeholder="搜索suburb"
          />
        </el-form-item>
        <el-form-item label="地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入地址"></el-input>
        </el-form-item>
        <el-form-item label="来源" prop="source">
          <el-select v-model="form.source" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.source"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="房源是否在City" prop="isInCity">
          <el-select v-model="form.isInCity" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.isInCity"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="类型" prop="propertyType">
          <el-select v-model="form.propertyType" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.propertyType"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="室" prop="bedrooms">
          <el-select v-model="form.bedrooms" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.bedrooms"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="卫" prop="bathrooms">
          <el-select v-model="form.bathrooms" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.bathrooms"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="车库" prop="carport">
          <el-select v-model="form.carport" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.carport"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="租金" prop="rent">
          <el-input-number
            :controls="false"
            v-model="form.rent"
            placeholder="请输入纯数字"
            align="left"
          />
          &nbsp;&nbsp;$/week
        </el-form-item>
        <el-form-item label="出租方式" prop="rentalType">
          <el-select v-model="form.rentalType" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.rentalType"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="可入住时间" prop="availableDate">
          <el-date-picker
            v-model="form.availableDate"
            type="date"
            placeholder="请选择日期"
            value-format="YYYY-MM-DD"
          />
        </el-form-item>
        <el-form-item label="性别要求" prop="genderRequirement">
          <el-select v-model="form.genderRequirement" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.genderRequirement"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="是否能养宠物" prop="petPolicy">
          <el-select v-model="form.petPolicy" placeholder="请选择">
            <el-option
              v-for="(item, index) in options.petPolicy"
              :key="index"
              :label="item.value"
              :value="item.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="配套设施" prop="supportingFacility">
          <el-checkbox-group v-model="supportingFacility">
            <el-checkbox
              v-for="option in options.supportingFacility"
              :key="option.value"
              :label="option.value"
            >
              {{ option.value }}
            </el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="周边设施" prop="surroundingFacility">
          <el-checkbox-group v-model="surroundingFacility">
            <el-checkbox
              v-for="option in options.surroundingFacility"
              :key="option.value"
              :label="option.value"
            >
              {{ option.value }}
            </el-checkbox>
          </el-checkbox-group>
        </el-form-item>
        <el-form-item label="轮播图" class="postBanner">
          <DraggableImageUpload ref="draggableImageUploadRef" />
        </el-form-item>
        <el-form-item label="详细信息" class="postDetail">
          <div style="position: absolute; width: 100%; width: 730px; top: 0px">
            <QuillEditor
              ref="quillEditorRef"
              style="width: 100%; height: 650px"
            />
          </div>
        </el-form-item>
        <el-form-item
          style="margin-top: 721px"
          label="联系人"
          prop="contactPerson"
        >
          <el-input v-model="form.contactPerson" />
        </el-form-item>
        <el-form-item label="联系电话" prop="phoneNumber">
          <el-input v-model="form.phoneNumber" />
        </el-form-item>
        <el-form-item label="微信" prop="wechat">
          <el-input v-model="form.wechat" />
        </el-form-item>
        <el-form-item label="邮箱" prop="email">
          <el-input v-model="form.email" />
        </el-form-item>
      </el-form>
    </div>
    <div style="text-align: center">
      <div style="padding-left: 4.5%; color: #888; font-size: 14px">
        信息发布用户需承诺对所发信息全权负责，不得发布虚假信息，一经发现，平台保留封号处理的权利
      </div>
      <el-button
        style="
          background-color: var(--primary-color);
          border: 0;
          border-radius: 0;
          font-weight: bold;
          font-size: 20px;
          padding: 20px 80px;
          margin: 20px 0;
        "
        type="primary"
        @click="handlePost"
        >发布</el-button
      >
    </div>
  </div>
</template>
<script setup>
import { ref } from "vue"
import DraggableImageUpload from "@/components/DraggableImageUpload"
import QuillEditor from "@/components/Editor"
import { listServiceConfigByType, listMelbourneSuburb, listSydneySuburb } from "@/api/serviceConfig"
import { addHousingRental } from "@/api/housingRental"

const rules = ref({
  title: [
    {
      required: true,
      message: "请输入标题",
      trigger: "blur",
    },
  ],
  suburb: [
    {
      required: true,
      message: "请选择suburb",
      trigger: "blur",
    },
  ],
  address: [
    {
      required: true,
      message: "请输入地址",
      trigger: "blur",
    },
  ],
  source: [
    {
      required: true,
      message: "请输入来源",
      trigger: "blur",
    },
  ],
  propertyType: [
    {
      required: true,
      message: "请选择类型",
      trigger: "blur",
    },
  ],
  bedrooms: [
    {
      required: true,
      message: "请选择室",
      trigger: "blur",
    },
  ],
  bathrooms: [
    {
      required: true,
      message: "请选择卫",
      trigger: "blur",
    },
  ],
  carport: [
    {
      required: true,
      message: "请选择车库",
      trigger: "blur",
    },
  ],
  rent: [
    {
      required: true,
      message: "请输入租金",
      trigger: "blur",
    },
  ],
  rentalType: [
    {
      required: true,
      message: "请选择出租方式",
      trigger: "blur",
    },
  ],
  availableDate: [
    {
      required: true,
      message: "请选择可入住时间",
      trigger: "blur",
    },
  ],
  contactPerson: [
    {
      required: true,
      message: "请输入联系人",
      trigger: "blur",
    },
  ],
  phoneNumber: [
    {
      required: true,
      message: "请输入联系电话",
      trigger: "blur",
    },
    {
      validator: (rule, value, callback) => {
        // 清理输入：移除空格、横线、括号、+号
        const cleaned = value.replace(/[^0-9]/g, '');

        // 匹配两种常见情况：
        // 1. 10位数字，以04开头（澳洲本地）：04XXXXXXXX
        // 2. 11位数字，以614开头（+61 4... 国际格式）
        if (/^04\d{8}$/.test(cleaned)) {
          // 本地格式：04XXXXXXXX
          callback();
        } else if (/^614\d{8}$/.test(cleaned) && cleaned.length === 11) {
          // 国际格式：+61 4XXXXXXXX → 清理后为 614XXXXXXXX
          callback();
        } else {
          callback(new Error('请输入有效的澳大利亚手机号'));
        }
      },
      trigger: 'blur',
    },
  ],
})

const formRef = ref(null)
const quillEditorRef = ref(null)
const draggableImageUploadRef = ref(null)


const suburb = ref("")
// 多选框变量
const supportingFacility = ref([])
const surroundingFacility = ref([])

const form = ref({
  city: "Melbourne",
})

const options = ref({})
listServiceConfigByType(0).then((res) => {
  res.rows.forEach(item => {
    const values = JSON.parse(item.dictValue);
    options.value[item.dictLabel] = values;
  });
})

const suburbOptions = ref([])
listMelbourneSuburb().then((res) => {
  suburbOptions.value = res.rows;
})

const handleCityChange = (e) => {
  if (e === "0") {
    listMelbourneSuburb().then((res) => {
      suburbOptions.value = res.rows;
    })
  } else {
    listSydneySuburb().then((res) => {
      suburbOptions.value = res.rows;
    })
  }
}

const handlePost = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      form.value.banner = JSON.stringify(draggableImageUploadRef.value.getUploadedUrls())
      form.value.detailedInfo = await quillEditorRef.value.handleGetHtml()
      form.value.supportingFacility = JSON.stringify(supportingFacility.value)
      form.value.surroundingFacility = JSON.stringify(surroundingFacility.value)
      addHousingRental(form.value).then((res) => {
        if (res.code === 200) {
          ElMessage.success("发布成功")
          router.push("/property-rent")
        }
      })
    }
  })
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
  line-height: 24px;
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
.contactCode {
  width: 65px;
  height: 65px;
  position: absolute;
  bottom: -70px;
}
.form {
  gap: 10px;
  place-items: center;
  margin-left: 20%;

  :deep(.el-form-item__label) {
    padding-right: 30px;
    font-weight: 700;
    color: rgb(21, 21, 21, 0.8);
  }
  :deep(.el-select) {
    width: 165px;
  }
  :deep(.el-input) {
    width: 360px;
  }
  :deep(.el-input-number) {
    width: 360px;
  }
  :deep(.el-form-item) {
    margin-top: 21px;
  }
  .postBanner {
    :deep(.el-form-item__content) {
      display: block;
    }
  }
  :deep(.el-checkbox__label) {
    color: #000;
  }
}

@media screen and (max-width: 768px) {
  .form {
    margin-left: 5%;
  }
}
</style>
