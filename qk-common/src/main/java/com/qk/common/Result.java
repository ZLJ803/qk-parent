package com.qk.common;

import lombok.Data;

import java.io.Serializable;

/**
 * @author ZLJ
 * @date 2025/9/29 9:12
 * @Description 后端给前端统一结果响应类
 */
@Data
@SuppressWarnings("all")
public class Result implements Serializable {
    private Integer code; //编码：1成功，0为失败
    private String msg; //信息
    private Object data; //数据

    //构造私有化
    private Result() {}

    //不需要响应数据给前端的接口使用（增删改）
    public static Result success() {
        Result result = new Result();
        result.code = 1;
        result.msg = "success";
        return result;
    }
    //需要响应数据给前端的接口使用（查）
    public static Result success(Object data) {
        Result result = new Result();
        result.data = data;
        result.code = 1;
        result.msg = "success";
        return result;
    }

    public static Result error(String msg) {
        Result result = new Result();
        result.msg = msg;
        result.code = 0;
        return result;
    }
}
