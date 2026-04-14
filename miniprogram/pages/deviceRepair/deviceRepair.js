const api = require('../../utils/api')

Page({
  data: {
    deviceId: null,
    form: { userName: '', province: '', city: '', district: '', address: '', problemDesc: '' },
    images: []
  },

  onLoad(options) {
    if (options.deviceId) {
      this.setData({ deviceId: options.deviceId })
    }
  },

  onInput(e) {
    const field = e.currentTarget.dataset.field
    this.setData({ [`form.${field}`]: e.detail.value })
  },

  chooseAddress() {
    wx.chooseLocation({
      success: (res) => {
        this.setData({
          'form.province': res.name || '',
          'form.address': res.address || ''
        })
      },
      fail: () => {
        // User may manually input address
      }
    })
  },

  chooseImage() {
    const remaining = 4 - this.data.images.length
    wx.chooseImage({
      count: remaining,
      sizeType: ['compressed'],
      sourceType: ['album', 'camera'],
      success: (res) => {
        this.setData({ images: [...this.data.images, ...res.tempFilePaths] })
      }
    })
  },

  previewImage(e) {
    wx.previewImage({
      current: this.data.images[e.currentTarget.dataset.index],
      urls: this.data.images
    })
  },

  handleSubmit() {
    const { form } = this.data
    if (!form.userName) { wx.showToast({ title: '请输入姓名', icon: 'none' }); return }
    if (!form.problemDesc) { wx.showToast({ title: '请描述问题', icon: 'none' }); return }

    api.post('/wx/repairs', {
      deviceId: this.data.deviceId,
      userName: form.userName,
      province: form.province,
      city: form.city,
      district: form.district,
      address: form.address,
      problemDesc: form.problemDesc,
      images: JSON.stringify(this.data.images)
    }).then(() => {
      wx.redirectTo({ url: '/pages/repairResult/repairResult' })
    })
  }
})
