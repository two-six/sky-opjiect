package com.skytakeout.service;

import com.skytakeout.dto.EmployeeLoginDTO;
import com.skytakeout.entity.Employee;

/**
 * 员工业务接口：定义员工相关的业务方法（只声明，不写逻辑）
 */
public interface EmployeeService {

    /**
     * 员工登录业务方法
     *
     * @param employeeLoginDTO 登录请求参数（用户名+密码）
     * @return 登录成功的员工对象
     */
    Employee login(EmployeeLoginDTO employeeLoginDTO);
}