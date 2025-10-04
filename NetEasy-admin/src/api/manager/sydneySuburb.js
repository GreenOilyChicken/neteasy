import request from '@/utils/request'

// 查询悉尼suburb列表
export function listSydneySuburb(query) {
  return request({
    url: '/manager/sydneySuburb/list',
    method: 'get',
    params: query
  })
}

// 查询悉尼suburb详细
export function getSydneySuburb(id) {
  return request({
    url: '/manager/sydneySuburb/' + id,
    method: 'get'
  })
}

// 新增悉尼suburb
export function addSydneySuburb(data) {
  return request({
    url: '/manager/sydneySuburb',
    method: 'post',
    data: data
  })
}

// 修改悉尼suburb
export function updateSydneySuburb(data) {
  return request({
    url: '/manager/sydneySuburb',
    method: 'put',
    data: data
  })
}

// 删除悉尼suburb
export function delSydneySuburb(id) {
  return request({
    url: '/manager/sydneySuburb/' + id,
    method: 'delete'
  })
}
