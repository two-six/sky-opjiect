package com.skytakeout.utils;

import lombok.Data;

/**
 * 全局统一返回结果类
 * 所有接口都返回这个类的对象，保证响应格式一致
 * @param <T> 泛型：支持返回任意类型的数据（比如VO、List、String）
 */
@Data
public class Result<T> {
    // 1. 状态码：200=成功，500=失败
    private Integer code;
    // 2. 提示信息：成功/失败的描述
    private String msg;
    // 3. 响应数据：返回给前端的具体数据（比如登录VO、菜品列表）
    private T data;

    // ========== 静态方法：快速构建Result对象 ==========
    /**
     * 成功响应（带数据）
     */
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    /**
     * 成功响应（不带数据）
     */
    public static <T> Result<T> success() {
        return success(null);
    }

    /**
     * 失败响应
     */
    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }
}