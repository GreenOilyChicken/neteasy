<template>
  <div class="comment-section">
    <!-- 评论输入框 -->
    <div class="comment-input-wrapper">
      <el-avatar :size="40" :src="userAvatar" class="user-avatar">
        <img src="@/assets/images/profile.jpg" alt="头像" />
      </el-avatar>
      <div class="comment-input-area">
        <el-input
          v-model="commentContent"
          type="textarea"
          :rows="3"
          placeholder="我来说两句..."
          maxlength="500"
          show-word-limit
          class="comment-textarea"
        />
        <div class="comment-actions">
          <div class="action-buttons">
            <el-button text class="action-btn" @click="handleUploadImage">
              <el-icon><Picture /></el-icon>
            </el-button>
            <el-popover
              placement="bottom"
              :width="300"
              trigger="click"
              v-model:visible="showMentionPopover"
            >
              <template #reference>
                <el-button text class="action-btn">
                  <el-icon><User /></el-icon>
                </el-button>
              </template>
              <div class="mention-popover">
                <el-input
                  v-model="mentionSearch"
                  placeholder="搜索用户..."
                  size="small"
                  @change="handleMentionSearch"
                  clearable
                >
                  <template #prefix>
                    <el-icon><Search /></el-icon>
                  </template>
                </el-input>
                <div class="mention-list" v-loading="mentionLoading">
                  <div
                    v-for="user in filteredMentionUsers"
                    :key="user.id"
                    class="mention-item"
                    @click="handleSelectMention(user)"
                  >
                    <el-avatar :size="32" :src="user.avatar">
                      <img src="@/assets/images/profile.jpg" alt="头像" />
                    </el-avatar>
                    <span class="mention-username">{{ user.name }}</span>
                  </div>
                  <div
                    v-if="filteredMentionUsers.length === 0 && !mentionLoading"
                    class="mention-empty"
                  >
                    {{ mentionSearch ? '未找到匹配用户' : '请输入用户名搜索' }}
                  </div>
                </div>
              </div>
            </el-popover>
            <el-popover
              placement="bottom"
              :width="320"
              trigger="click"
              v-model:visible="showEmojiPopover"
            >
              <template #reference>
                <el-button text class="action-btn">
                  <el-icon><Sunny /></el-icon>
                </el-button>
              </template>
              <div class="emoji-popover">
                <el-tabs v-model="activeEmojiTab" class="emoji-tabs">
                  <el-tab-pane label="😀 表情" name="emoji">
                    <div class="emoji-grid">
                      <span
                        v-for="emoji in emojiList"
                        :key="emoji"
                        class="emoji-item"
                        @click="handleSelectEmoji(emoji)"
                      >
                        {{ emoji }}
                      </span>
                    </div>
                  </el-tab-pane>
                  <el-tab-pane label="❤️ 常用" name="common">
                    <div class="emoji-grid">
                      <span
                        v-for="emoji in commonEmojiList"
                        :key="emoji"
                        class="emoji-item"
                        @click="handleSelectEmoji(emoji)"
                      >
                        {{ emoji }}
                      </span>
                    </div>
                  </el-tab-pane>
                </el-tabs>
              </div>
            </el-popover>
          </div>
          <el-button
            type="primary"
            class="submit-btn"
            @click="handleSubmitComment"
            :loading="submitting"
          >
            发布评论
          </el-button>
        </div>
        <!-- 图片预览 -->
        <div v-if="uploadedImage" class="image-preview">
          <el-image :src="uploadedImage" fit="cover" class="preview-img" />
          <el-icon class="remove-img" @click="removeImage"><Close /></el-icon>
        </div>
      </div>
    </div>

    <!-- 评论列表 -->
    <div class="comment-list" v-loading="loading">
      <div class="comment-header">
        <span class="comment-count">全部评论 {{ total }}</span>
      </div>

      <!-- 评论项 -->
      <div v-for="comment in comments" :key="comment.id" class="comment-item">
        <el-avatar :size="40" :src="comment.userAvatar" class="comment-avatar">
          <img src="@/assets/images/profile.jpg" alt="头像" />
        </el-avatar>
        <div class="comment-content-wrapper">
          <div class="comment-header-info">
            <span class="comment-username">{{ comment.userName }}</span>
            <span class="comment-badge" v-if="comment.isAuthor">刚刚</span>
          </div>
          <div
            class="comment-text"
            v-html="formatContent(comment.content)"
          ></div>
          <el-image
            v-if="comment.imageUrl"
            :src="comment.imageUrl"
            fit="cover"
            class="comment-image"
            :preview-src-list="[comment.imageUrl]"
          />
          <div class="comment-actions-bar">
            <div class="comment-action" @click="handleLike(comment)">
              <el-icon :class="{ liked: comment.isLiked }">
                <component :is="comment.isLiked ? 'StarFilled' : 'Star'" />
              </el-icon>
              <span v-if="comment.likeCount > 0">{{ comment.likeCount }}</span>
            </div>
            <div class="comment-action" @click="handleReply(comment)">
              <el-icon><ChatDotRound /></el-icon>
              <span v-if="comment.replyCount > 0">{{
                comment.replyCount
              }}</span>
            </div>
            <div
              class="comment-action delete-action"
              v-if="comment.userId === currentUserId"
              @click="handleDelete(comment)"
            >
              <el-icon><Delete /></el-icon>
            </div>
            <!-- <span class="comment-report" @click="handleReport(comment)">
              <el-icon><Flag /></el-icon>
              举报
            </span> -->
          </div>

          <!-- 回复列表 -->
          <div
            v-if="comment.replies && comment.replies.length > 0"
            class="reply-list"
          >
            <div
              v-for="reply in comment.replies"
              :key="reply.id"
              class="reply-item"
            >
              <el-avatar
                :size="32"
                :src="reply.userAvatar"
                class="reply-avatar"
              >
                <img src="@/assets/images/profile.jpg" alt="头像" />
              </el-avatar>
              <div class="reply-content-wrapper">
                <div class="reply-header-info">
                  <span class="reply-username">{{ reply.userName }}</span>
                  <span class="reply-to" v-if="reply.replyToUserName">
                    回复
                    <span class="mention">@{{ reply.replyToUserName }}</span>
                  </span>
                </div>
                <div
                  class="reply-text"
                  v-html="formatContent(reply.content)"
                ></div>
                <div class="reply-actions-bar">
                  <div class="comment-action" @click="handleLike(reply)">
                    <el-icon :class="{ liked: reply.isLiked }">
                      <component :is="reply.isLiked ? 'StarFilled' : 'Star'" />
                    </el-icon>
                    <span v-if="reply.likeCount > 0">{{
                      reply.likeCount
                    }}</span>
                  </div>
                  <div
                    class="comment-action"
                    @click="handleReply(reply, comment)"
                  >
                    <el-icon><ChatDotRound /></el-icon>
                  </div>
                  <div
                    class="comment-action delete-action"
                    v-if="reply.userId === currentUserId"
                    @click="handleDelete(reply, comment)"
                  >
                    <el-icon><Delete /></el-icon>
                  </div>
                </div>
              </div>
            </div>
          </div>

          <!-- 回复输入框 -->
          <div
            v-if="replyingTo && replyingTo.id === comment.id"
            class="reply-input-wrapper"
          >
            <el-avatar :size="32" :src="userAvatar" class="reply-avatar">
              <img src="@/assets/images/profile.jpg" alt="头像" />
            </el-avatar>
            <div class="reply-input-area">
              <el-input
                v-model="replyContent"
                type="textarea"
                :rows="2"
                :placeholder="`回复 @${replyingTo.userName}...`"
                maxlength="500"
                show-word-limit
                class="reply-textarea"
              />
              <div class="reply-actions">
                <el-button text @click="cancelReply">取消</el-button>
                <el-button
                  type="primary"
                  size="small"
                  @click="handleSubmitReply"
                  :loading="submitting"
                >
                  发布评论
                </el-button>
              </div>
            </div>
          </div>
        </div>
      </div>

      <!-- 空状态 -->
      <el-empty
        v-if="!loading && comments.length === 0"
        description="暂无评论，快来抢沙发吧~"
      />

      <!-- 分页 -->
      <el-pagination
        v-if="total > pageSize"
        v-model:current-page="currentPage"
        v-model:page-size="pageSize"
        :total="total"
        layout="prev, pager, next"
        @current-change="handlePageChange"
        class="comment-pagination"
      />
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { ElMessage, ElMessageBox } from 'element-plus'
import {
  Picture,
  User,
  Sunny,
  Close,
  Star,
  StarFilled,
  ChatDotRound,
  Delete,
  Flag,
  Search
} from '@element-plus/icons-vue'
import {
  getCommentList,
  addComment,
  deleteComment,
  likeComment,
  unlikeComment,
  searchUsers
} from '@/api/comment'
import { uploadFile } from '@/api/upload'
import useUserStore from '@/store/modules/user'

// Props
const props = defineProps({
  postId: {
    type: Number,
    required: true
  },
  postType: {
    type: String,
    required: true
  }
})

const userStore = useUserStore()
const currentUserId = computed(() => userStore.id)
const userAvatar = computed(() => userStore.avatar)

// 评论输入
const commentContent = ref('')
const uploadedImage = ref('')
const submitting = ref(false)

// 评论列表
const comments = ref([])
const loading = ref(false)
const total = ref(0)
const currentPage = ref(1)
const pageSize = ref(10)

// 回复相关
const replyingTo = ref(null)
const replyContent = ref('')
const replyParentComment = ref(null)

// @ 提及功能
const showMentionPopover = ref(false)
const mentionSearch = ref('')
const mentionUsers = ref([])
const mentionLoading = ref(false)
const selectedMentions = ref([]) // 已选中的@用户列表

// 表情功能
const showEmojiPopover = ref(false)
const activeEmojiTab = ref('emoji')

// 表情列表
const emojiList = ref([
  '😀', '😃', '😄', '😁', '😆', '😅', '🤣', '😂',
  '🙂', '🙃', '😉', '😊', '😇', '🥰', '😍', '🤩',
  '😘', '😗', '😚', '😙', '😋', '😛', '😜', '🤪',
  '😝', '🤑', '🤗', '🤭', '🤫', '🤔', '🤐', '🤨',
  '😐', '😑', '😶', '😏', '😒', '🙄', '😬', '🤥',
  '😌', '😔', '😪', '🤤', '😴', '😷', '🤒', '🤕',
  '🤢', '🤮', '🤧', '🥵', '🥶', '😱', '😨', '😰',
  '😥', '😓', '🤗', '🤔', '🤭', '🤫', '🤥', '😶',
  '😐', '😑', '😬', '🙄', '😯', '😦', '😧', '😮',
  '😲', '😵', '😳', '🥺', '😖', '😣', '😩', '😫'
])

const commonEmojiList = ref([
  '👍', '👎', '👏', '🙏', '💪', '✌️', '👌', '🤝',
  '❤️', '💔', '💕', '💖', '💗', '💓', '💞', '💝',
  '🔥', '✨', '💯', '💢', '💥', '💫', '💦', '💨',
  '🎉', '🎊', '🎁', '🎈', '🎀', '🎂', '🍰', '🎓'
])

// 直接使用搜索结果
const filteredMentionUsers = computed(() => {
  return mentionUsers.value
})

// 加载评论列表
const loadComments = async () => {
  loading.value = true
  try {
    const params = {
      postId: props.postId,
      postType: props.postType,
      pageNum: currentPage.value,
      pageSize: pageSize.value
    }
    const res = await getCommentList(params)
    comments.value = res.rows || []
    total.value = res.total || 0
  } catch (error) {
    console.error('加载评论失败:', error)
    ElMessage.error('加载评论失败')
  } finally {
    loading.value = false
  }
}

// 上传图片
const handleUploadImage = async () => {
  const input = document.createElement('input')
  input.type = 'file'
  input.accept = 'image/*'
  input.onchange = async (e) => {
    const file = e.target.files[0]
    if (!file) return

    try {
      const res = await uploadFile(file)
      if (res.code === 200) {
        uploadedImage.value = res.url
        ElMessage.success('图片上传成功')
      }
    } catch (error) {
      console.error('图片上传失败:', error)
      ElMessage.error('图片上传失败')
    }
  }
  input.click()
}

// 移除图片
const removeImage = () => {
  uploadedImage.value = ''
}

// 搜索@用户
const handleMentionSearch = async () => {
  // 如果搜索关键词为空，清空列表
  if (!mentionSearch.value.trim()) {
    mentionUsers.value = []
    return
  }

  mentionLoading.value = true
  try {
    const res = await searchUsers(mentionSearch.value)
    if (res.code === 200) {
      mentionUsers.value = res.rows || res.data || []
    }
  } catch (error) {
    console.error('搜索用户失败:', error)
    mentionUsers.value = []
  } finally {
    mentionLoading.value = false
  }
}

// 选择@用户
const handleSelectMention = (user) => {
  // 检查是否已经@过该用户
  if (!selectedMentions.value.find(m => m.id === user.id)) {
    selectedMentions.value.push(user)
  }

  // 在光标位置插入@用户
  const mention = `@${user.name} `
  commentContent.value += mention

  // 关闭弹窗并清空搜索
  showMentionPopover.value = false
  mentionSearch.value = ''
  mentionUsers.value = []
}

// 选择表情
const handleSelectEmoji = (emoji) => {
  // 在光标位置插入表情
  commentContent.value += emoji

  // 可以选择是否关闭弹窗
  // showEmojiPopover.value = false
}

// 提交评论
const handleSubmitComment = async () => {
  if (!commentContent.value.trim()) {
    ElMessage.warning('请输入评论内容')
    return
  }

  submitting.value = true
  try {
    const data = {
      postId: props.postId,
      postType: props.postType,
      content: commentContent.value,
      imageUrl: uploadedImage.value,
      mentionIds: selectedMentions.value.map(m => m.id).join(',')
    }
    await addComment(data)
    ElMessage.success('评论发布成功')
    commentContent.value = ''
    uploadedImage.value = ''
    selectedMentions.value = []
    currentPage.value = 1
    loadComments()
  } catch (error) {
    console.error('发布评论失败:', error)
    ElMessage.error('发布评论失败')
  } finally {
    submitting.value = false
  }
}

// 点赞/取消点赞
const handleLike = async (comment) => {
  try {
    if (comment.isLiked) {
      await unlikeComment(comment.id)
      comment.isLiked = false
      comment.likeCount--
    } else {
      await likeComment(comment.id)
      comment.isLiked = true
      comment.likeCount++
    }
  } catch (error) {
    console.error('操作失败:', error)
    ElMessage.error('操作失败')
  }
}

// 回复评论
const handleReply = (comment, parentComment = null) => {
  replyingTo.value = comment
  replyParentComment.value = parentComment || comment
  replyContent.value = ''
}

// 取消回复
const cancelReply = () => {
  replyingTo.value = null
  replyParentComment.value = null
  replyContent.value = ''
}

// 提交回复
const handleSubmitReply = async () => {
  if (!replyContent.value.trim()) {
    ElMessage.warning('请输入回复内容')
    return
  }

  submitting.value = true
  try {
    const data = {
      postId: props.postId,
      postType: props.postType,
      parentId: replyParentComment.value.id,
      content: replyContent.value,
      mentionIds: [replyingTo.value.userId].join(',')
    }
    await addComment(data)
    ElMessage.success('回复发布成功')
    cancelReply()
    loadComments()
  } catch (error) {
    console.error('发布回复失败:', error)
    ElMessage.error('发布回复失败')
  } finally {
    submitting.value = false
  }
}

// 删除评论
const handleDelete = async (comment, parentComment = null) => {
  try {
    await ElMessageBox.confirm('确定要删除这条评论吗？', '提示', {
      confirmButtonText: '确定',
      cancelButtonText: '取消',
      type: 'warning'
    })

    await deleteComment(comment.id)
    ElMessage.success('删除成功')
    loadComments()
  } catch (error) {
    if (error !== 'cancel') {
      console.error('删除失败:', error)
      ElMessage.error('删除失败')
    }
  }
}

// 举报
const handleReport = (comment) => {
  ElMessage.warning('举报功能待实现')
}

// 分页切换
const handlePageChange = () => {
  loadComments()
}

// 格式化评论内容，将@用户名高亮显示
const formatContent = (content) => {
  if (!content) return ''
  // 匹配@用户名（@后面跟非空白字符）
  return content.replace(/@([^\s]+)/g, '<span class="mention-text">@$1</span>')
}

// 组件挂载
onMounted(() => {
  loadComments()
})
</script>

<style scoped lang="scss">
.comment-section {
  margin-top: 20px;
}

.comment-input-wrapper {
  display: flex;
  gap: 12px;
  margin-bottom: 30px;

  .user-avatar {
    flex-shrink: 0;
  }

  .comment-input-area {
    flex: 1;

    .comment-textarea {
      :deep(.el-textarea__inner) {
        border-radius: 8px;
        resize: none;
      }
    }

    .comment-actions {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-top: 10px;

      .action-buttons {
        display: flex;
        gap: 5px;

        .action-btn {
          color: #666;
          padding: 5px 10px;

          &:hover {
            color: #409eff;
          }
        }
      }

      .submit-btn {
        border-radius: 20px;
        padding: 8px 24px;
      }
    }

    .image-preview {
      position: relative;
      width: 120px;
      height: 120px;
      margin-top: 10px;

      .preview-img {
        width: 100%;
        height: 100%;
        border-radius: 8px;
      }

      .remove-img {
        position: absolute;
        top: 5px;
        right: 5px;
        background: rgba(0, 0, 0, 0.6);
        color: white;
        border-radius: 50%;
        padding: 3px;
        cursor: pointer;
        font-size: 16px;

        &:hover {
          background: rgba(0, 0, 0, 0.8);
        }
      }
    }
  }
}

.comment-list {
  .comment-header {
    margin-bottom: 20px;

    .comment-count {
      font-size: 16px;
      font-weight: bold;
      color: #333;
    }
  }

  .comment-item {
    display: flex;
    gap: 12px;
    margin-bottom: 20px;
    padding-bottom: 20px;
    border-bottom: 1px solid #f0f0f0;

    &:last-child {
      border-bottom: none;
    }

    .comment-avatar {
      flex-shrink: 0;
    }

    .comment-content-wrapper {
      flex: 1;

      .comment-header-info {
        margin-bottom: 8px;

        .comment-username {
          font-size: 14px;
          font-weight: 500;
          color: #333;
          margin-right: 8px;
        }

        .comment-badge {
          font-size: 12px;
          color: #999;
        }
      }

      .comment-text {
        font-size: 14px;
        line-height: 1.6;
        color: #333;
        margin-bottom: 8px;

        :deep(.mention-text) {
          color: #409eff;
          font-weight: 500;
          cursor: pointer;

          &:hover {
            text-decoration: underline;
          }
        }
      }

      .comment-image {
        max-width: 200px;
        max-height: 200px;
        border-radius: 8px;
        margin-bottom: 8px;
        cursor: pointer;
      }

      .comment-actions-bar {
        display: flex;
        align-items: center;
        gap: 20px;
        font-size: 13px;
        color: #999;

        .comment-action {
          display: flex;
          align-items: center;
          gap: 4px;
          cursor: pointer;
          transition: color 0.3s;

          &:hover {
            color: #409eff;
          }

          &.delete-action:hover {
            color: #f56c6c;
          }

          .el-icon {
            font-size: 16px;

            &.liked {
              color: #f56c6c;
            }
          }
        }

        .comment-report {
          margin-left: auto;
          display: flex;
          align-items: center;
          gap: 4px;
          cursor: pointer;

          &:hover {
            color: #409eff;
          }
        }
      }

      .reply-list {
        margin-top: 15px;
        background: #f8f9fa;
        border-radius: 8px;
        padding: 15px;

        .reply-item {
          display: flex;
          gap: 10px;
          margin-bottom: 15px;

          &:last-child {
            margin-bottom: 0;
          }

          .reply-avatar {
            flex-shrink: 0;
          }

          .reply-content-wrapper {
            flex: 1;

            .reply-header-info {
              margin-bottom: 6px;

              .reply-username {
                font-size: 13px;
                font-weight: 500;
                color: #333;
              }

              .reply-to {
                font-size: 13px;
                color: #666;
                margin-left: 6px;

                .mention {
                  color: #409eff;
                }
              }
            }

            .reply-text {
              font-size: 13px;
              line-height: 1.5;
              color: #333;
              margin-bottom: 6px;

              :deep(.mention-text) {
                color: #409eff;
                font-weight: 500;
                cursor: pointer;

                &:hover {
                  text-decoration: underline;
                }
              }
            }

            .reply-actions-bar {
              display: flex;
              align-items: center;
              gap: 15px;
              font-size: 12px;
              color: #999;

              .comment-action {
                display: flex;
                align-items: center;
                gap: 3px;
                cursor: pointer;

                &:hover {
                  color: #409eff;
                }

                &.delete-action:hover {
                  color: #f56c6c;
                }

                .el-icon {
                  font-size: 14px;

                  &.liked {
                    color: #f56c6c;
                  }
                }
              }
            }
          }
        }
      }

      .reply-input-wrapper {
        display: flex;
        gap: 10px;
        margin-top: 15px;

        .reply-avatar {
          flex-shrink: 0;
        }

        .reply-input-area {
          flex: 1;

          .reply-textarea {
            :deep(.el-textarea__inner) {
              border-radius: 6px;
              resize: none;
            }
          }

          .reply-actions {
            display: flex;
            justify-content: flex-end;
            gap: 10px;
            margin-top: 8px;
          }
        }
      }
    }
  }

  .comment-pagination {
    margin-top: 30px;
    display: flex;
    justify-content: center;
  }
}

// @ 提及弹窗样式
.mention-popover {
  .el-input {
    margin-bottom: 10px;
  }

  .mention-list {
    max-height: 250px;
    overflow-y: auto;

    .mention-item {
      display: flex;
      align-items: center;
      gap: 10px;
      padding: 8px 10px;
      cursor: pointer;
      border-radius: 4px;
      transition: background 0.3s;

      &:hover {
        background: #f5f7fa;
      }

      .mention-username {
        font-size: 14px;
        color: #333;
      }
    }

    .mention-empty {
      text-align: center;
      padding: 20px;
      color: #999;
      font-size: 14px;
    }
  }
}

// 表情弹窗样式
.emoji-popover {
  .emoji-tabs {
    :deep(.el-tabs__header) {
      margin: 0 0 15px;
    }
  }

  .emoji-grid {
    display: grid;
    grid-template-columns: repeat(8, 1fr);
    gap: 8px;
    max-height: 250px;
    overflow-y: auto;
    padding: 5px;

    .emoji-item {
      font-size: 24px;
      cursor: pointer;
      text-align: center;
      padding: 5px;
      border-radius: 4px;
      transition: all 0.3s;
      user-select: none;

      &:hover {
        background: #f5f7fa;
        transform: scale(1.2);
      }
    }
  }
}

// 滚动条样式
.mention-list::-webkit-scrollbar,
.emoji-grid::-webkit-scrollbar {
  width: 6px;
}

.mention-list::-webkit-scrollbar-thumb,
.emoji-grid::-webkit-scrollbar-thumb {
  background: #dcdfe6;
  border-radius: 3px;

  &:hover {
    background: #b3b3b3;
  }
}
</style>

