const api = require('../../utils/api')

Page({
  data: { feedbackType: 'bug', content: '', images: [] },

  switchType(e) { this.setData({ feedbackType: e.currentTarget.dataset.type }) },
  onContentInput(e) { this.setData({ content: e.detail.value }) },

  chooseImage() {
    wx.chooseImage({
      count: 4 - this.data.images.length,
      sizeType: ['compressed'],
      success: (res) => {
        this.setData({ images: [...this.data.images, ...res.tempFilePaths] })
      }
    })
  },

  handleSubmit() {
    if (!this.data.content) {
      wx.showToast({ title: '请输入反馈内容', icon: 'none' })
      return
    }
    api.post('/wx/feedbacks', {
      feedbackType: this.data.feedbackType,
      content: this.data.content,
      images: JSON.stringify(this.data.images)
    }).then(() => {
      wx.showToast({ title: '反馈提交成功', icon: 'success' })
      setTimeout(() => wx.navigateBack(), 1500)
    })
  }
})
