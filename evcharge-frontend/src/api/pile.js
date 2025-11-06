import request from '@/utils/request'

// 获取充电桩详情
export function getPileDetail(id) {
  return request({
    url: `/piles/${id}`,
    method: 'get'
  })
}

// 管理端：获取所有充电桩
export function getAllPiles(params) {
  return request({
    url: '/admin/piles',
    method: 'get',
    params
  })
}

// 管理端：创建充电桩
export function createPile(data) {
  return request({
    url: '/admin/piles',
    method: 'post',
    data
  })
}

// 管理端：更新充电桩
export function updatePile(id, data) {
  return request({
    url: `/admin/piles/${id}`,
    method: 'put',
    data
  })
}

// 管理端：更新充电桩状态
export function updatePileStatus(id, status) {
  return request({
    url: `/admin/piles/${id}/status`,
    method: 'put',
    data: { status }
  })
}

// 管理端：删除充电桩
export function deletePile(id) {
  return request({
    url: `/admin/piles/${id}`,
    method: 'delete'
  })
}
