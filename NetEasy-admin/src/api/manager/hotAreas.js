import request from '@/utils/request'

// 查询热门区域列表
export function listHotAreas(query) {
  return request({
    url: '/manager/hotAreas/list',
    method: 'get',
    params: query
  })
}

// 查询热门区域详细
export function getHotAreas(id) {
  return request({
    url: '/manager/hotAreas/' + id,
    method: 'get'
  })
}

// 新增热门区域
export function addHotAreas(data) {
  return request({
    url: '/manager/hotAreas',
    method: 'post',
    data: data
  })
}

// 修改热门区域
export function updateHotAreas(data) {
  return request({
    url: '/manager/hotAreas',
    method: 'put',
    data: data
  })
}

// 删除热门区域
export function delHotAreas(id) {
  return request({
    url: '/manager/hotAreas/' + id,
    method: 'delete'
  })
}
