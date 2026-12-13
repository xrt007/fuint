import { http } from '@/utils/request'

export interface BookCateItem {
  id: number
  name: string
  logo?: string
}

export interface BookItemInfo {
  id: number
  name: string
  cateId?: number
  logo?: string
  description?: string
  phone?: string
  serviceDates?: string
  serviceTimes?: string
  serviceStaff?: string
  storeName?: string
  address?: string
  limit?: number
  dateList?: Array<{ date: string; week?: string; enable?: boolean }>
  timeList?: Array<{ time: string; enable?: boolean; num?: number }>
}

export interface MyBookRecord {
  id: number
  bookId: number
  bookName?: string
  serviceDate: string
  serviceTime: string
  contact?: string
  mobile?: string
  remark?: string
  status: string
  statusText?: string
  createTime?: string
  storeName?: string
}

export function getBookCateList() {
  return http.get<BookCateItem[]>('clientApi/book/cateList')
}

export function getBookList(data: { cateId?: number; name?: string; page?: number; pageSize?: number } = {}) {
  return http.post<{ content: BookItemInfo[] }>('clientApi/book/list', data)
}

export function getBookDetail(bookId: number) {
  return http.post<{ bookInfo: BookItemInfo }>('clientApi/book/detail', { bookId })
}

export function checkBookable(data: { bookId: number; date: string; time?: string }) {
  return http.post<any>('clientApi/book/bookable', data)
}

export function submitBook(data: {
  bookId: number
  date: string
  time: string
  contact: string
  mobile: string
  remark?: string
}) {
  return http.post('clientApi/book/submit', data, { showLoading: true })
}

export function getMyBookList(params: { status?: string; page?: number; pageSize?: number } = {}) {
  return http.get<{ content: MyBookRecord[] }>('clientApi/book/myBook', params)
}

export function cancelMyBook(bookId: number) {
  return http.get('clientApi/book/cancel', { bookId }, { showLoading: true })
}
