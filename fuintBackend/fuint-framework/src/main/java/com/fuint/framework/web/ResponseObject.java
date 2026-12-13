package com.fuint.framework.web;

import cn.iocoder.yudao.framework.common.exception.ErrorCode;
import cn.iocoder.yudao.framework.common.exception.enums.GlobalErrorCodeConstants;
import com.fasterxml.jackson.annotation.JsonIgnore;
import org.springframework.util.Assert;

import java.util.Objects;

/**
 * 返回数据结构
 *
 * Created by FSQ
 *
 * CopyRight https://www.fuint.cn
 */
public class ResponseObject {

    private int code;
    private String message;
    private Object data;

    public ResponseObject() {
    }

    public ResponseObject(int code, String message, Object data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String msg) {
        this.message = msg;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("ResponseObject{");
        sb.append("code=").append(code);
        sb.append(", message='").append(message).append('\'');
        sb.append(", data=").append(data);
        sb.append('}');
        return sb.toString();
    }


    public static  ResponseObject error(ResponseObject result) {
        return error(result.getCode(), result.getMessage());
    }

    public static  ResponseObject error(Integer code, String message) {
        Assert.isTrue(!GlobalErrorCodeConstants.SUCCESS.getCode().equals(code), "code 必须是错误的！");
        ResponseObject result = new ResponseObject();
        result.code = code;
        result.message = message;
        return result;
    }

    public static  ResponseObject error(String message) {
        ResponseObject result = new ResponseObject();
        result.code = 500;
        result.message = message;
        return result;
    }

    public static  ResponseObject error(ErrorCode errorCode) {
        return error(errorCode.getCode(), errorCode.getMsg());
    }

    public static  ResponseObject success(Object data) {
        ResponseObject result = new ResponseObject();
        result.code = GlobalErrorCodeConstants.SUCCESS.getCode();
        result.data = data;
        result.message = "";
        return result;
    }
    public static  ResponseObject success(String msg, Object data) {
        ResponseObject result = new ResponseObject();
        result.code = GlobalErrorCodeConstants.SUCCESS.getCode();
        result.data = data;
        result.message = msg;
        return result;
    }

    public static boolean isSuccess(Integer code) {
        return Objects.equals(code, GlobalErrorCodeConstants.SUCCESS.getCode());
    }

    @JsonIgnore // 避免 jackson 序列化
    public boolean isSuccess() {
        return isSuccess(code);
    }

    @JsonIgnore // 避免 jackson 序列化
    public boolean isError() {
        return !isSuccess();
    }

}
