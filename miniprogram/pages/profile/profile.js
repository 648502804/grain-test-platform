const api = require('../../utils/api')
const app = getApp()

Page({
  data: { userInfo: {} },

  onShow() {
    this.loadProfile()
  },

  loadProfile() {
    const userInfo = app.globalData.userInfo
    if (userInfo) {
      this.setData({ userInfo })
    }
    api.get('/wx/profile').then(res => {
      this.setData({ userInfo: res.data })
      app.globalData.userInfo = res.data
      wx.setStorageSync('userInfo', res.data)
    }).catch(() => {})
  },

  goEditProfile() { wx.navigateTo({ url: '/pages/editProfile/editProfile' }) },
  goSettings() { wx.navigateTo({ url: '/pages/settings/settings' }) }
})
