import request from '@/utils/request'

// 查询房屋租赁列表
export function listHousingRental(query) {
  return request({
    url: '/manager/housingRental/front/list',
    method: 'get',
    params: query
  })
}

// 查询房屋租赁详细
export function getHousingRental(id) {
  return request({
    url: '/manager/housingRental/front/detail/' + id,
    method: 'get'
  })
}

// 新增房屋租赁
export function addHousingRental(data) {
  return request({
    url: '/manager/housingRental/add',
    method: 'post',
    data: data
  })
}

// 浏览
export function viewHousingRental(id) {
  return request({
    url: '/manager/housingRental/front/view/' + id,
    method: 'post'
  })
}

// 显示电话
export function showPhoneNumber(id) {
  return request({
    url: '/manager/housingRental/show-phone/' + id,
    method: 'post'
  })
}

