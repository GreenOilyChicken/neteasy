import request from '@/utils/request'

export function listServiceConfigByType(type) {
  return request({
    url: `/manager/serviceConfig/list/${type}`,
    method: 'get'
  })
}

export function listServiceConfigByDictLabel(type, dictLabel) {
  return request({
    url: `/manager/serviceConfig/list/${type}/${dictLabel}`,
    method: 'get'
  })
}

export function listMelbourneSuburb(){
  return request({
    url: `/manager/melbourneSuburb/name`,
    method: 'get'
  })
}

export function listSydneySuburb(){
  return request({
    url: `/manager/sydneySuburb/name`,
    method: 'get'
  })
}

export function listHotAreas(city){
  return request({
    url: `/manager/hotAreas/front/list/${city}`,
    method: 'get'
  })
}