const api = require('../../utils/api')

Page({
  data: {
    countryName: '中国大陆',
    countryCode: '+86',
    phone: '',
    code: '',
    countdown: 0
  },

  onPhoneInput(e) { this.setData({ phone: e.detail.value }) },
  onCodeInput(e) { this.setData({ code: e.detail.value }) },

  goCountryPicker() {
    wx.navigateTo({ url: '/pages/countryPicker/countryPicker' })
  },

  sendCode() {
    if (!this.data.phone || this.data.phone.length < 11) {
      wx.showToast({ title: '请输入正确的手机号', icon: 'none' })
      return
    }
    // Simulate sending code
    wx.showToast({ title: '验证码已发送', icon: 'success' })
    this.setData({ countdown: 60 })
    const timer = setInterval(() => {
      if (this.data.countdown <= 1) {
        clearInterval(timer)
        this.setData({ countdown: 0 })
      } else {
        this.setData({ countdown: this.data.countdown - 1 })
      }
    }, 1000)
  },

  handleBind() {
    if (!this.data.phone) {
      wx.showToast({ title: '请输入手机号', icon: 'none' })
      return
    }
    if (!this.data.code) {
      wx.showToast({ title: '请输入验证码', icon: 'none' })
      return
    }
    api.post('/wx/bind-phone', {
      phone: this.data.phone,
      countryCode: this.data.countryCode
    }).then(() => {
      wx.showToast({ title: '绑定成功', icon: 'success' })
      setTimeout(() => {
        wx.switchTab({ url: '/pages/deviceList/deviceList' })
      }, 1500)
    })
  }
})
