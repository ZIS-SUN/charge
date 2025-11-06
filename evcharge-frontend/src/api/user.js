import request from '@/utils/request'

// 获取用户信息
export function getUserProfile() {
  return request({
    url: '/user/profile',
    method: 'get'
  })
}

// 更新用户信息
export function updateUserProfile(data) {
  return request({
    url: '/user/profile',
    method: 'put',
    data
  })
}

// 充值
export function recharge(data) {
  return request({
    url: '/balance/recharge',
    method: 'post',
    data
  })
}

// 获取充值记录
export function getRechargeRecords(params) {
  return request({
    url: '/recharge-records',
    method: 'get',
    params
  })
}

// 管理端：获取所有用户
export function getAllUsers(params) {
  return request({
    url: '/admin/users',
    method: 'get',
    params
  })
}

// 管理端：更新用户状态
export function updateUserStatus(id, status) {
  return request({
    url: `/admin/users/${id}/status`,
    method: 'put',
    data: { status }
  })
}
