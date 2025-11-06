import request from '@/utils/request'

// 获取充电站列表
export function getStations(params) {
  return request({
    url: '/stations',
    method: 'get',
    params
  })
}

// 获取充电站详情
export function getStationDetail(id) {
  return request({
    url: `/stations/${id}`,
    method: 'get'
  })
}

// 获取充电站的充电桩列表
export function getStationPiles(id) {
  return request({
    url: `/stations/${id}/piles`,
    method: 'get'
  })
}

// 管理端：创建充电站
export function createStation(data) {
  return request({
    url: '/admin/stations',
    method: 'post',
    data
  })
}

// 管理端：更新充电站
export function updateStation(id, data) {
  return request({
    url: `/admin/stations/${id}`,
    method: 'put',
    data
  })
}

// 管理端：删除充电站
export function deleteStation(id) {
  return request({
    url: `/admin/stations/${id}`,
    method: 'delete'
  })
}
