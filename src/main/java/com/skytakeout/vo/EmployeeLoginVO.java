package com.skytakeout.vo;

import lombok.Data; // 导入Lombok的Data注解

/**
 * 员工登录返回结果的VO（只返回前端需要的字段，屏蔽敏感数据）
 */
@Data // 自动生成get/set方法，方便封装返回数据
public class EmployeeLoginVO {
    // 员工ID（前端需要知道登录的是哪个员工）
    private Long id;
    // 员工姓名（前端显示“欢迎XXX登录”）
    private String name;
    // 登录令牌（后续接口需要带这个token验证身份）
    private String token;
}