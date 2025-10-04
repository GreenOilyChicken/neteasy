import request from '@/utils/request'

// 查询房屋租赁列表
export function listHousingRental(query) {
  return request({
    url: '/manager/housingRental/list',
    method: 'get',
    params: query
  })
}

// 查询房屋租赁详细
export function getHousingRental(id) {
  return request({
    url: '/manager/housingRental/' + id,
    method: 'get'
  })
}

// 新增房屋租赁
export function addHousingRental(data) {
  return request({
    url: '/manager/housingRental',
    method: 'post',
    data: data
  })
}

// 修改房屋租赁
export function updateHousingRental(data) {
  return request({
    url: '/manager/housingRental',
    method: 'put',
    data: data
  })
}

// 删除房屋租赁
export function delHousingRental(id) {
  return request({
    url: '/manager/housingRental/' + id,
    method: 'delete'
  })
}
