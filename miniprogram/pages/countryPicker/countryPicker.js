Page({
  data: {
    countries: [
      { name: '中国大陆', code: '+86' },
      { name: '中国香港', code: '+852' },
      { name: '中国台湾', code: '+886' },
      { name: '美国', code: '+1' },
      { name: '日本', code: '+81' },
      { name: '韩国', code: '+82' },
      { name: '英国', code: '+44' },
      { name: '法国', code: '+33' },
      { name: '德国', code: '+49' },
      { name: '澳大利亚', code: '+61' },
      { name: '加拿大', code: '+1' },
      { name: '新加坡', code: '+65' },
      { name: '马来西亚', code: '+60' },
      { name: '泰国', code: '+66' }
    ]
  },
  selectCountry(e) {
    const item = e.currentTarget.dataset.item
    const pages = getCurrentPages()
    const prevPage = pages[pages.length - 2]
    if (prevPage) {
      prevPage.setData({ countryName: item.name, countryCode: item.code })
    }
    wx.navigateBack()
  }
})
