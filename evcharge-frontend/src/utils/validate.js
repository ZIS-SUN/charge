/**
 * 验证工具函数
 */

/**
 * 验证手机号
 * @param {String} phone
 * @returns {Boolean}
 */
export function isValidPhone(phone) {
  return /^1[3-9]\d{9}$/.test(phone)
}

/**
 * 验证邮箱
 * @param {String} email
 * @returns {Boolean}
 */
export function isValidEmail(email) {
  return /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email)
}

/**
 * 验证密码强度
 * @param {String} password
 * @returns {Object} { valid: Boolean, strength: String, message: String }
 */
export function validatePassword(password) {
  if (!password) {
    return {
      valid: false,
      strength: 'weak',
      message: '密码不能为空'
    }
  }

  if (password.length < 6) {
    return {
      valid: false,
      strength: 'weak',
      message: '密码长度至少6位'
    }
  }

  let strength = 'weak'
  let score = 0

  // 长度
  if (password.length >= 8) score++
  if (password.length >= 12) score++

  // 包含小写字母
  if (/[a-z]/.test(password)) score++

  // 包含大写字母
  if (/[A-Z]/.test(password)) score++

  // 包含数字
  if (/\d/.test(password)) score++

  // 包含特殊字符
  if (/[!@#$%^&*(),.?":{}|<>]/.test(password)) score++

  if (score <= 2) strength = 'weak'
  else if (score <= 4) strength = 'medium'
  else strength = 'strong'

  return {
    valid: password.length >= 6,
    strength,
    message: score < 3 ? '建议使用更复杂的密码' : '密码强度良好'
  }
}

/**
 * 验证身份证号
 * @param {String} idCard
 * @returns {Boolean}
 */
export function isValidIdCard(idCard) {
  return /(^\d{15}$)|(^\d{18}$)|(^\d{17}(\d|X|x)$)/.test(idCard)
}

/**
 * 验证URL
 * @param {String} url
 * @returns {Boolean}
 */
export function isValidURL(url) {
  try {
    new URL(url)
    return true
  } catch {
    return false
  }
}

/**
 * 验证IP地址
 * @param {String} ip
 * @returns {Boolean}
 */
export function isValidIP(ip) {
  return /^(\d{1,3}\.){3}\d{1,3}$/.test(ip) &&
    ip.split('.').every(num => Number(num) >= 0 && Number(num) <= 255)
}

/**
 * 验证银行卡号
 * @param {String} cardNumber
 * @returns {Boolean}
 */
export function isValidBankCard(cardNumber) {
  return /^\d{16,19}$/.test(cardNumber)
}

/**
 * 验证车牌号
 * @param {String} plateNumber
 * @returns {Boolean}
 */
export function isValidPlateNumber(plateNumber) {
  // 普通车牌号
  const normal = /^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领][A-Z][A-Z0-9]{5}$/
  // 新能源车牌号
  const newEnergy = /^[京津沪渝冀豫云辽黑湘皖鲁新苏浙赣鄂桂甘晋蒙陕吉闽贵粤青藏川宁琼使领][A-Z][A-Z0-9]{5}[DF]$/

  return normal.test(plateNumber) || newEnergy.test(plateNumber)
}

/**
 * 验证中文名
 * @param {String} name
 * @returns {Boolean}
 */
export function isValidChineseName(name) {
  return /^[\u4e00-\u9fa5]{2,20}$/.test(name)
}

/**
 * 验证金额
 * @param {String|Number} amount
 * @returns {Boolean}
 */
export function isValidAmount(amount) {
  return /^(0|[1-9]\d*)(\.\d{1,2})?$/.test(String(amount))
}

/**
 * 验证正整数
 * @param {String|Number} num
 * @returns {Boolean}
 */
export function isPositiveInteger(num) {
  return /^[1-9]\d*$/.test(String(num))
}

/**
 * 验证非负整数
 * @param {String|Number} num
 * @returns {Boolean}
 */
export function isNonNegativeInteger(num) {
  return /^(0|[1-9]\d*)$/.test(String(num))
}
