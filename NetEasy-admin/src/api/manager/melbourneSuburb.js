import request from '@/utils/request'

// 查询墨尔本suburb列表
export function listMelbourneSuburb(query) {
  return request({
    url: '/manager/melbourneSuburb/list',
    method: 'get',
    params: query
  })
}

// 查询墨尔本suburb详细
export function getMelbourneSuburb(id) {
  return request({
    url: '/manager/melbourneSuburb/' + id,
    method: 'get'
  })
}

// 新增墨尔本suburb
export function addMelbourneSuburb(data) {
  return request({
    url: '/manager/melbourneSuburb',
    method: 'post',
    data: data
  })
}

// 修改墨尔本suburb
export function updateMelbourneSuburb(data) {
  return request({
    url: '/manager/melbourneSuburb',
    method: 'put',
    data: data
  })
}

// 删除墨尔本suburb
export function delMelbourneSuburb(id) {
  return request({
    url: '/manager/melbourneSuburb/' + id,
    method: 'delete'
  })
}
