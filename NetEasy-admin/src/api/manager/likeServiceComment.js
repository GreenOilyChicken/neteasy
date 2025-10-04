import request from '@/utils/request'

// 查询评论点赞列表
export function listLikeServiceComment(query) {
  return request({
    url: '/manager/likeServiceComment/list',
    method: 'get',
    params: query
  })
}

// 查询评论点赞详细
export function getLikeServiceComment(id) {
  return request({
    url: '/manager/likeServiceComment/' + id,
    method: 'get'
  })
}

// 新增评论点赞
export function addLikeServiceComment(data) {
  return request({
    url: '/manager/likeServiceComment',
    method: 'post',
    data: data
  })
}

// 修改评论点赞
export function updateLikeServiceComment(data) {
  return request({
    url: '/manager/likeServiceComment',
    method: 'put',
    data: data
  })
}

// 删除评论点赞
export function delLikeServiceComment(id) {
  return request({
    url: '/manager/likeServiceComment/' + id,
    method: 'delete'
  })
}
