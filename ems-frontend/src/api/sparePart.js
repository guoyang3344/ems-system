import request from '@/utils/request'

export function getSparePartList() {
  return request({
    url: '/spare-part/list',
    method: 'get'
  })
}

export function getSparePartPage(params) {
  return request({
    url: '/spare-part/page',
    method: 'get',
    params
  })
}

export function getSparePartById(id) {
  return request({
    url: `/spare-part/${id}`,
    method: 'get'
  })
}

export function saveSparePart(data) {
  return request({
    url: '/spare-part',
    method: 'post',
    data
  })
}

export function updateSparePart(data) {
  return request({
    url: '/spare-part',
    method: 'put',
    data
  })
}

export function deleteSparePart(id) {
  return request({
    url: `/spare-part/${id}`,
    method: 'delete'
  })
}
