import request from '@/utils/request'

export function getFaultRepairList() {
  return request({
    url: '/fault-repair/list',
    method: 'get'
  })
}

export function getFaultRepairPage(params) {
  return request({
    url: '/fault-repair/page',
    method: 'get',
    params
  })
}

export function getFaultRepairById(id) {
  return request({
    url: `/fault-repair/${id}`,
    method: 'get'
  })
}

export function saveFaultRepair(data) {
  return request({
    url: '/fault-repair',
    method: 'post',
    data
  })
}

export function updateFaultRepair(data) {
  return request({
    url: '/fault-repair',
    method: 'put',
    data
  })
}

export function deleteFaultRepair(id) {
  return request({
    url: `/fault-repair/${id}`,
    method: 'delete'
  })
}
