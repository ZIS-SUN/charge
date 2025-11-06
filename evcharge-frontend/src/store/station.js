import { defineStore } from 'pinia'
import { ref } from 'vue'

export const useStationStore = defineStore('station', () => {
  const stations = ref([])
  const currentStation = ref(null)
  const piles = ref([])

  const setStations = (data) => {
    stations.value = data
  }

  const setCurrentStation = (station) => {
    currentStation.value = station
  }

  const setPiles = (data) => {
    piles.value = data
  }

  const clearCache = () => {
    stations.value = []
    currentStation.value = null
    piles.value = []
  }

  return {
    stations,
    currentStation,
    piles,
    setStations,
    setCurrentStation,
    setPiles,
    clearCache
  }
})
