import request from '@/utils/request'

// 提交反馈
export function submitFeedback(data) {
  return request({
    url: '/feedback',
    method: 'post',
    data
  })
}

// 获取我的反馈列表
export function getMyFeedback(params) {
  return request({
    url: '/feedback/my',
    method: 'get',
    params
  })
}

// 管理端：获取所有反馈
export function getAllFeedback(params) {
  return request({
    url: '/admin/feedback',
    method: 'get',
    params
  })
}

// 管理端：回复反馈
export function replyFeedback(id, data) {
  return request({
    url: `/admin/feedback/${id}/reply`,
    method: 'post',
    data
  })
}
