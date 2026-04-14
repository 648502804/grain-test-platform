const api = require('../../utils/api')
const app = getApp()

Page({
  data: {
    agreed: false
  },

  onAgreeChange(e) {
    this.setData({ agreed: e.detail.value.length > 0 })
  },

  handleWxLogin() {
    if (!this.data.agreed) {
      wx.showToast({ title: '请先同意用户协议', icon: 'none' })
      return
    }
    wx.login({
      success: (res) => {
        if (res.code) {
          api.post('/wx/login', { code: res.code }).then(result => {
            app.globalData.token = result.data.token
            wx.setStorageSync('token', result.data.token)
            // Check if phone is bound
            api.get('/wx/profile').then(profileRes => {
              app.globalData.userInfo = profileRes.data
              wx.setStorageSync('userInfo', profileRes.data)
              if (!profileRes.data.phone) {
                wx.navigateTo({ url: '/pages/bindPhone/bindPhone' })
              } else {
                wx.switchTab({ url: '/pages/deviceList/deviceList' })
              }
            })
          })
        }
      }
    })
  },

  goAgreement() {
    wx.navigateTo({ url: '/pages/agreement/agreement' })
  }
})
