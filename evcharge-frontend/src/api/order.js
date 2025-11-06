import request from '@/utils/request'

// 开始充电
export function startCharging(data) {
  return request({
    url: '/orders/start',
    method: 'post',
    data
  })
}

// 结束充电
export function stopCharging(data) {
  return request({
    url: '/orders/stop',
    method: 'post',
    data
  })
}

// 获取我的订单列表
export function getMyOrders(params) {
  return request({
    url: '/orders/my',
    method: 'get',
    params
  })
}

// 获取订单详情
export function getOrderDetail(id) {
  return request({
    url: `/orders/${id}`,
    method: 'get'
  })
}

// 管理端：获取所有订单
export function getAllOrders(params) {
  return request({
    url: '/admin/orders',
    method: 'get',
    params
  })
}
