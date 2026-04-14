const api = require('../../utils/api')

Page({
  data: { records: [], keyword: '' },

  onShow() { this.loadRecords() },

  onSearchInput(e) {
    this.setData({ keyword: e.detail.value })
    this.loadRecords()
  },

  loadRecords() {
    api.get('/wx/test-records', { keyword: this.data.keyword }).then(res => {
      this.setData({ records: res.data || [] })
    })
  }
})
