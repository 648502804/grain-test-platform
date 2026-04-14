const app = getApp()

Page({
  goAbout() { wx.navigateTo({ url: '/pages/about/about' }) },
  goFeedback() { wx.navigateTo({ url: '/pages/feedback/feedback' }) },
  goAgreement() { wx.navigateTo({ url: '/pages/agreement/agreement' }) },

  handleLogout() {
    wx.showModal({
      title: '提示',
      content: '确定退出登录？',
      success: (res) => {
        if (res.confirm) {
          app.globalData.token = ''
          app.globalData.userInfo = null
          wx.removeStorageSync('token')
          wx.removeStorageSync('userInfo')
          wx.redirectTo({ url: '/pages/login/login' })
        }
      }
    })
  }
})
