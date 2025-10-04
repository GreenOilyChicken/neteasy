import request from '@/utils/request'

// 获取评论列表
export function getCommentList(params) {
  return request({
    url: '/manager/serviceComment/front/list',
    method: 'get',
    params
  })
}

// 添加评论
export function addComment(data) {
  return request({
    url: '/manager/serviceComment/front/add',
    method: 'post',
    data
  })
}

// 删除评论
export function deleteComment(commentId) {
  return request({
    url: `/manager/serviceComment/front/${commentId}`,
    method: 'delete'
  })
}

// 点赞评论
export function likeComment(commentId) {
  return request({
    url: `/manager/serviceComment/like/${commentId}`,
    method: 'post'
  })
}

// 取消点赞评论
export function unlikeComment(commentId) {
  return request({
    url: `/manager/serviceComment/unlike/${commentId}`,
    method: 'delete'
  })
}

// 举报评论
export function reportComment(commentId, data) {
  return request({
    url: `/manager/serviceComment/report/${commentId}`,
    method: 'post',
    data
  })
}

// 搜索用户（用于@功能）
export function searchUsers(keyword) {
  return request({
    url: '/system/user/search',
    method: 'get',
    params: {
      keyword,
      pageSize: 10
    }
  })
}

