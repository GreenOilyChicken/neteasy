import request from '@/utils/request'

// 获取我的发布列表
export function getMyPostList(params) {
  return request({
    url: '/manager/serviceUser/post/list',
    method: 'get',
    params
  })
}

// 上线帖子
export function onlinePost(serviceType, id) {
  return request({
    url: `/manager/serviceUser/post/online/${serviceType}/${id}`,
    method: 'put',
    params: {
      serviceType,
      id
    }
  })
}

// 下线帖子
export function offlinePost(serviceType, id) {
  return request({
    url: `/manager/serviceUser/post/offline/${serviceType}/${id}`,
    method: 'put',
    params: {
      serviceType,
      id
    }
  })
}

// 删除帖子
export function deletePost(serviceType, id) {
  return request({
    url: `/manager/serviceUser/post/${serviceType}/${id}`,
    method: 'delete',
    params: {
      serviceType,
      id
    }
  })
}

// 顶贴
export function topPost(serviceType, id) {
  return request({
    url: `/manager/serviceUser/post/top/${serviceType}/${id}`,
    method: 'put',
    params: {
      serviceType,
      id
    }
  })
}

