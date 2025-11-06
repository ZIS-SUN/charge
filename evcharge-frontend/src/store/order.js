import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useOrderStore = defineStore('order', () => {
  const currentOrder = ref(null)
  const timer = ref(null)
  const remainingTime = ref(0)

  const isCharging = computed(() => !!currentOrder.value)

  const setCurrentOrder = (order) => {
    currentOrder.value = order
  }

  const startTimer = (duration) => {
    remainingTime.value = duration
    if (timer.value) {
      clearInterval(timer.value)
    }
    timer.value = setInterval(() => {
      if (remainingTime.value > 0) {
        remainingTime.value--
      } else {
        stopTimer()
      }
    }, 1000)
  }

  const stopTimer = () => {
    if (timer.value) {
      clearInterval(timer.value)
      timer.value = null
    }
    remainingTime.value = 0
  }

  const clearOrder = () => {
    currentOrder.value = null
    stopTimer()
  }

  return {
    currentOrder,
    remainingTime,
    isCharging,
    setCurrentOrder,
    startTimer,
    stopTimer,
    clearOrder
  }
})
