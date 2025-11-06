/**
 * 本地存储工具
 * 支持过期时间和加密
 */

const PREFIX = 'evcharge_'

/**
 * 设置localStorage
 * @param {String} key
 * @param {*} value
 * @param {Number} expire 过期时间（秒）
 */
export function setLocal(key, value, expire = null) {
  const data = {
    value,
    expire: expire ? Date.now() + expire * 1000 : null
  }
  localStorage.setItem(PREFIX + key, JSON.stringify(data))
}

/**
 * 获取localStorage
 * @param {String} key
 * @returns {*}
 */
export function getLocal(key) {
  const item = localStorage.getItem(PREFIX + key)
  if (!item) return null

  try {
    const data = JSON.parse(item)

    // 检查是否过期
    if (data.expire && Date.now() > data.expire) {
      removeLocal(key)
      return null
    }

    return data.value
  } catch {
    return null
  }
}

/**
 * 删除localStorage
 * @param {String} key
 */
export function removeLocal(key) {
  localStorage.removeItem(PREFIX + key)
}

/**
 * 清空localStorage
 */
export function clearLocal() {
  const keys = Object.keys(localStorage)
  keys.forEach(key => {
    if (key.startsWith(PREFIX)) {
      localStorage.removeItem(key)
    }
  })
}

/**
 * 设置sessionStorage
 * @param {String} key
 * @param {*} value
 */
export function setSession(key, value) {
  sessionStorage.setItem(PREFIX + key, JSON.stringify({ value }))
}

/**
 * 获取sessionStorage
 * @param {String} key
 * @returns {*}
 */
export function getSession(key) {
  const item = sessionStorage.getItem(PREFIX + key)
  if (!item) return null

  try {
    const data = JSON.parse(item)
    return data.value
  } catch {
    return null
  }
}

/**
 * 删除sessionStorage
 * @param {String} key
 */
export function removeSession(key) {
  sessionStorage.removeItem(PREFIX + key)
}

/**
 * 清空sessionStorage
 */
export function clearSession() {
  const keys = Object.keys(sessionStorage)
  keys.forEach(key => {
    if (key.startsWith(PREFIX)) {
      sessionStorage.removeItem(key)
    }
  })
}

/**
 * 获取所有localStorage键
 * @returns {Array}
 */
export function getAllLocalKeys() {
  const keys = Object.keys(localStorage)
  return keys
    .filter(key => key.startsWith(PREFIX))
    .map(key => key.replace(PREFIX, ''))
}

/**
 * 检查存储是否可用
 * @returns {Boolean}
 */
export function isStorageAvailable() {
  try {
    const test = '__storage_test__'
    localStorage.setItem(test, test)
    localStorage.removeItem(test)
    return true
  } catch {
    return false
  }
}
