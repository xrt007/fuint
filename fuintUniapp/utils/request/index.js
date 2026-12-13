import request from './request'

export default {
    request: request.request,
// post请求
    post(url = '', data = {}, options = {}) {
        return request.post(url, data, options);
    },

// get请求
    get(url = '', data = {}, options = {}) {
        return request.get(url, {params: data, ...options});
    },

// put请求
    put(url = '', data = {}, options = {}) {
        return request.put(url, data, options);
    },

// delete请求
    delete(url = '', data = {}, options = {}) {
        return request.delete(url, data, options);
    }
    ,

// delete请求
    urlFileUpload(options) {
        options.method = "POST";
        options.url = 'clientApi/file/upload'
        options.header = {
            ...(options.header ? options.header : {}), ...{
                'Content-Type': 'multipart/form-data'
            }
        }
        options.filePath = options.files[0]
        return request.request.upload(options.url, options);
    }

}