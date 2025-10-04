<template>
  <!-- <el-form-item label="商品细节图："> -->
  <div style="display: flex">
    <ul class="el-upload-list el-upload-list--picture-card">
      <vueDraggable :list="fileDetailList" animation="300" item-key="uid">
        <template #item="{ element, index }">
          <li
            :key="element.uid"
            class="el-upload-list__item is-success animated"
          >
            <!-- 点击整个图片区域触发预览 -->
            <el-image
              :src="element.url"
              alt=""
              fit="cover"
              style="cursor: pointer; width: 100%; height: 100%"
              :preview-src-list="fileDetailList.map((item) => item.url)"
            />

            <!-- 上传中遮罩 -->
            <div v-if="element.uploading" class="uploading-mask">
              <el-icon class="is-loading" style="font-size: 20px">
                <Loading />
              </el-icon>
              <span style="font-size: 12px; margin-top: 5px">上传中...</span>
            </div>

            <!-- 右上角删除按钮 -->
            <el-icon
              v-if="!element.uploading"
              class="el-icon-close"
              @click="handleRemoveFileDetail(index)"
              style="
                position: absolute;
                top: 4px;
                right: 4px;
                background: rgba(0, 0, 0, 0.5);
                color: white;
                border-radius: 50%;
                width: 20px;
                height: 20px;
                display: flex;
                align-items: center;
                justify-content: center;
                font-size: 12px;
                cursor: pointer;
                z-index: 10;
                opacity: 0.8;
                border: 2px solid white;
              "
              ><Close
            /></el-icon>
          </li>
        </template>
      </vueDraggable>
    </ul>
    <el-upload
      class="uoloadSty"
      ref="uploadDetail"
      multiple
      :limit="fileDetailMaxLength"
      :on-exceed="fileDetailExceed"
      action=""
      list-type="picture-card"
      :auto-upload="false"
      :before-upload="beforeUpload"
      :on-change="handleChangeFileDetail"
      :show-file-list="false"
    >
      <el-icon size="24"><Plus /></el-icon>
    </el-upload>
  </div>
  <div class="el-upload__tip">
    最多上传{{ fileDetailMaxLength }}张图片，图片最大5M，可拖动调整顺序
  </div>
  <!-- </el-form-item> -->
</template>

<script setup>
import { ref, defineExpose } from 'vue';
import { ElMessage } from 'element-plus';
import vueDraggable from 'vuedraggable';
import { uploadFile } from '@/api/upload';

const fileDetailList = ref([]); // 存储上传的文件列表
const fileDetailMaxLength = 9; // 文件最大数量限制
const uploadDetail = ref(null); // upload组件的引用

// 处理超出限制
function fileDetailExceed (files, fileList) {
  ElMessage.warning(`最多只能上传 ${fileDetailMaxLength} 张图片`);
}

// 文件上传之前的钩子函数
function beforeUpload (file) {
  const isImage = file.type === 'image/jpeg' || file.type === 'image/png' || file.type === 'image/jpg' || file.type === 'image/gif' || file.type === 'image/webp';
  const isLt5M = file.size / 1024 / 1024 < 5;

  if (!isImage) {
    ElMessage.error('只能上传图片格式的文件（JPG/PNG/GIF/WEBP）!');
    return false;
  }
  if (!isLt5M) {
    ElMessage.error('图片大小不能超过 5MB!');
    return false;
  }
  return true;
}

// 文件状态改变时的钩子，添加文件、上传成功和上传失败时都会被调用
async function handleChangeFileDetail (file, fileList) {
  // 先验证文件
  const isValid = beforeUpload(file.raw);
  if (!isValid) {
    return;
  }

  // 检查是否超出数量限制
  if (fileDetailList.value.length >= fileDetailMaxLength) {
    ElMessage.warning(`最多只能上传 ${fileDetailMaxLength} 张图片`);
    return;
  }

  // 检查是否已存在（避免重复添加）
  const exists = fileDetailList.value.some(item => item.uid === file.uid);
  if (exists) {
    return;
  }

  // 读取本地预览
  const reader = new FileReader();
  reader.onload = (e) => {
    // 先添加到列表（使用本地预览URL）
    const fileItem = {
      uid: file.uid,
      name: file.name,
      url: e.target.result, // 本地预览URL
      serverUrl: '', // 服务器返回的URL
      uploading: true, // 上传中状态
      raw: file.raw
    };
    fileDetailList.value.push(fileItem);

    // 上传到服务器
    uploadToServer(fileItem);
  };
  reader.readAsDataURL(file.raw);
}

// 上传文件到服务器
async function uploadToServer (fileItem) {
  try {
    const response = await uploadFile(fileItem.raw);
    if (response.code === 200) {
      // 找到列表中对应的项，直接更新响应式数组中的对象
      const index = fileDetailList.value.findIndex(item => item.uid === fileItem.uid);
      if (index > -1) {
        // 更新文件信息
        fileDetailList.value[index].serverUrl = response.url;
        fileDetailList.value[index].fileName = response.fileName;
        fileDetailList.value[index].newFileName = response.newFileName;
        fileDetailList.value[index].originalFilename = response.originalFilename;
        fileDetailList.value[index].uploading = false;
      }
      ElMessage.success('图片上传成功');
    } else {
      throw new Error(response.msg || '上传失败');
    }
  } catch (error) {
    console.error('上传失败:', error);

    // 上传失败，从列表中移除
    const index = fileDetailList.value.findIndex(item => item.uid === fileItem.uid);
    if (index > -1) {
      fileDetailList.value.splice(index, 1);
    }
  }
}

// 删除文件操作
function handleRemoveFileDetail (index) {
  fileDetailList.value.splice(index, 1);
}

// 获取所有已上传的文件URL列表（服务器URL）
function getUploadedUrls () {
  return fileDetailList.value
    .filter(item => !item.uploading && item.fileName)
    .map(item => item.fileName);
}

// 获取所有已上传的文件名列表
function getUploadedFileNames () {
  return fileDetailList.value
    .filter(item => !item.uploading && item.fileName)
    .map(item => item.fileName);
}

// 清空列表
function clearFiles () {
  fileDetailList.value = [];
}

// 暴露方法给父组件使用
defineExpose({
  getUploadedUrls,
  getUploadedFileNames,
  clearFiles,
  fileDetailList
});

</script>


<style scoped lang="scss">
:deep(.el-upload-list__item) {
  transition: none;
}
:deep(.el-form-item__content) {
  display: block;
}
.el-upload__tip {
  color: #5c895f;
  font-weight: bold;
}
:deep(.el-upload--picture-card) {
  background-color: #fff;
  border-radius: 0;
  border: 1px dashed red;
  --el-upload-picture-card-size: 70px;
}
.el-upload-list--picture-card {
  background-color: #fff;
  --el-upload-list-picture-card-size: 70px;
}
.el-upload-list__item {
  border-radius: 0;
  position: relative;
}

// 上传中遮罩
.uploading-mask {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.6);
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: white;
  z-index: 5;
}
</style>