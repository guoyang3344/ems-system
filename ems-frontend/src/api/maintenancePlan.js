import request from '@/utils/request'

export function getMaintenancePlanList() {
  return request({
    url: '/maintenance-plan/list',
    method: 'get'
  })
}

export function getMaintenancePlanPage(params) {
  return request({
    url: '/maintenance-plan/page',
    method: 'get',
    params
  })
}

export function getMaintenancePlanById(id) {
  return request({
    url: `/maintenance-plan/${id}`,
    method: 'get'
  })
}

export function saveMaintenancePlan(data) {
  return request({
    url: '/maintenance-plan',
    method: 'post',
    data
  })
}

export function updateMaintenancePlan(data) {
  return request({
    url: '/maintenance-plan',
    method: 'put',
    data
  })
}

export function deleteMaintenancePlan(id) {
  return request({
    url: `/maintenance-plan/${id}`,
    method: 'delete'
  })
}
