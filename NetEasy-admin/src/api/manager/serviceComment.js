import request from '@/utils/request'

// 查询通用评论列表
export function listServiceComment(query) {
  return request({
    url: '/manager/serviceComment/list',
    method: 'get',
    params: query
  })
}

// 查询通用评论详细
export function getServiceComment(id) {
  return request({
    url: '/manager/serviceComment/' + id,
    method: 'get'
  })
}

// 新增通用评论
export function addServiceComment(data) {
  return request({
    url: '/manager/serviceComment',
    method: 'post',
    data: data
  })
}

// 修改通用评论
export function updateServiceComment(data) {
  return request({
    url: '/manager/serviceComment',
    method: 'put',
    data: data
  })
}

// 删除通用评论
export function delServiceComment(id) {
  return request({
    url: '/manager/serviceComment/' + id,
    method: 'delete'
  })
}
