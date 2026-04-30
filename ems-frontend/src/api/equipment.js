import request from '@/utils/request'

export function getEquipmentList() {
  return request({
    url: '/equipment/list',
    method: 'get'
  })
}

export function getEquipmentPage(params) {
  return request({
    url: '/equipment/page',
    method: 'get',
    params
  })
}

export function getEquipmentById(id) {
  return request({
    url: `/equipment/${id}`,
    method: 'get'
  })
}

export function saveEquipment(data) {
  return request({
    url: '/equipment',
    method: 'post',
    data
  })
}

export function updateEquipment(data) {
  return request({
    url: '/equipment',
    method: 'put',
    data
  })
}

export function deleteEquipment(id) {
  return request({
    url: `/equipment/${id}`,
    method: 'delete'
  })
}
