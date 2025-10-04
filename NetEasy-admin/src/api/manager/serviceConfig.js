import request from '@/utils/request'

// 查询房屋租赁配置列表
export function listServiceConfig(query) {
  return request({
    url: '/manager/serviceConfig/list',
    method: 'get',
    params: query
  })
}

// 查询房屋租赁配置详细
export function getServiceConfig(id) {
  return request({
    url: '/manager/serviceConfig/' + id,
    method: 'get'
  })
}

// 新增房屋租赁配置
export function addServiceConfig(data) {
  return request({
    url: '/manager/serviceConfig',
    method: 'post',
    data: data
  })
}

// 修改房屋租赁配置
export function updateServiceConfig(data) {
  return request({
    url: '/manager/serviceConfig',
    method: 'put',
    data: data
  })
}

// 删除房屋租赁配置
export function delServiceConfig(id) {
  return request({
    url: '/manager/serviceConfig/' + id,
    method: 'delete'
  })
}
