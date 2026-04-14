const api = require('../../utils/api')

Page({
  data: { config: {} },

  onLoad() {
    api.get('/wx/about').then(res => {
      this.setData({ config: res.data || {} })
    })
  }
})
