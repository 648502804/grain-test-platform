const api = require('../../utils/api')

Page({
  data: { messages: [] },

  onShow() {
    api.get('/wx/messages').then(res => {
      this.setData({ messages: res.data || [] })
    })
  },

  goDetail(e) {
    const id = e.currentTarget.dataset.id
    wx.navigateTo({ url: '/pages/messageDetail/messageDetail?id=' + id })
  }
})
