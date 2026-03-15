package com.skytakeout.entity;
import java.time.LocalDateTime;
import lombok.Data;
@Data

public class Employee {
    // 主键ID（对应表的id字段，BIGINT类型→Java用Long）
    private Long id;
    // 员工姓名（对应name字段，VARCHAR→String）
    private String name;
    // 登录用户名（对应username字段，唯一索引）
    private String username;
    // 登录密码（对应password字段，MD5加密存储）
    private String password;
    // 手机号（对应phone字段）
    private String phone;
    // 性别（对应sex字段，CHAR(1)→String）
    private String sex;
    // 身份证号（对应id_number字段，数据库下划线→Java驼峰）
    private String idNumber;
    // 状态（1-启用，0-禁用，对应status字段，INT→Integer）
    private Integer status;
    // 创建时间（对应create_time字段，DATETIME→LocalDateTime）
    private LocalDateTime createTime;
    // 更新时间（对应update_time字段）
    private LocalDateTime updateTime;
    // 创建人ID（对应create_user字段）
    private Long createUser;
    // 更新人ID（对应update_user字段）
    private Long updateUser;
}
