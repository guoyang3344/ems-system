import request from '@/utils/request'

export function getDepreciationStatList() {
  return request({
    url: '/depreciation-stat/list',
    method: 'get'
  })
}

export function getDepreciationStatPage(params) {
  return request({
    url: '/depreciation-stat/page',
    method: 'get',
    params
  })
}

export function getDepreciationStatById(id) {
  return request({
    url: `/depreciation-stat/${id}`,
    method: 'get'
  })
}

export function saveDepreciationStat(data) {
  return request({
    url: '/depreciation-stat',
    method: 'post',
    data
  })
}

export function updateDepreciationStat(data) {
  return request({
    url: '/depreciation-stat',
    method: 'put',
    data
  })
}

export function deleteDepreciationStat(id) {
  return request({
    url: `/depreciation-stat/${id}`,
    method: 'delete'
  })
}
