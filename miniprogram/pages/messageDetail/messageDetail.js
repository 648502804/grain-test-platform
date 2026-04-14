const api = require('../../utils/api')

Page({
  data: { message: {} },

  onLoad(options) {
    if (options.id) {
      api.get('/wx/messages/' + options.id).then(res => {
        this.setData({ message: res.data })
      })
    }
  }
})
