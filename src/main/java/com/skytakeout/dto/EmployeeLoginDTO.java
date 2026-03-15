package com.skytakeout.dto;

import lombok.Data; // 导入Lombok的Data注解

/**
 * 员工登录请求参数的DTO（只封装前端需要传递的用户名和密码）
 */
@Data // 自动生成get/set方法，方便获取参数
public class EmployeeLoginDTO {
    // 登录用户名（对应前端传的username）
    private String username;
    // 登录密码（对应前端传的password）
    private String password;
}
