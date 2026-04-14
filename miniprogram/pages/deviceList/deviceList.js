const api = require('../../utils/api')

Page({
  data: { devices: [] },

  onShow() { this.loadDevices() },

  loadDevices() {
    api.get('/wx/devices').then(res => {
      this.setData({ devices: res.data || [] })
    })
  },

  goRepair(e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({ url: '/pages/deviceRepair/deviceRepair?deviceId=' + id })
  }
})
