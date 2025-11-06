import request from '@/utils/request'

// 获取仪表盘统计数据
export function getDashboardStats() {
  return request({
    url: '/admin/dashboard/stats',
    method: 'get'
  })
}

// 获取费率列表
export function getRates() {
  return request({
    url: '/admin/rates',
    method: 'get'
  })
}

// 更新费率
export function updateRate(id, data) {
  return request({
    url: `/admin/rates/${id}`,
    method: 'put',
    data
  })
}
