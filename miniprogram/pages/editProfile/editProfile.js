const api = require('../../utils/api')
const app = getApp()

Page({
  data: { userInfo: {} },

  onLoad() {
    const userInfo = app.globalData.userInfo || {}
    this.setData({ userInfo: { ...userInfo } })
  },

  onNicknameInput(e) { this.setData({ 'userInfo.nickname': e.detail.value }) },
  onRealNameInput(e) { this.setData({ 'userInfo.realName': e.detail.value }) },
  onUnitInput(e) { this.setData({ 'userInfo.unitName': e.detail.value }) },

  changeAvatar() {
    wx.chooseImage({
      count: 1,
      sizeType: ['compressed'],
      success: (res) => {
        this.setData({ 'userInfo.avatar': res.tempFilePaths[0] })
      }
    })
  },

  handleSave() {
    api.put('/wx/profile', {
      nickname: this.data.userInfo.nickname,
      realName: this.data.userInfo.realName,
      unitName: this.data.userInfo.unitName
    }).then(() => {
      app.globalData.userInfo = this.data.userInfo
      wx.setStorageSync('userInfo', this.data.userInfo)
      wx.showToast({ title: '保存成功', icon: 'success' })
      setTimeout(() => wx.navigateBack(), 1500)
    })
  }
})
