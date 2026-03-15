package com.skytakeout.service.impl;

// 删掉这行多余的导入 ↓

import com.skytakeout.dto.EmployeeLoginDTO;
import com.skytakeout.entity.Employee;
import com.skytakeout.mapper.EmployeeMapper;
import com.skytakeout.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

/**
 * 员工业务实现类：真正实现登录的业务逻辑
 */
@Service  // 核心注解：标记这是Spring的服务类，让Spring管理
public class EmployeeServiceImpl implements EmployeeService {

    // 注入Mapper接口（Spring自动创建Mapper的实现类，不用手动new）
    @Autowired
    private EmployeeMapper employeeMapper;

    /**
     * 登录业务逻辑的具体实现
     */
    @Override // 实现接口里的login方法
    public Employee login(EmployeeLoginDTO employeeLoginDTO) {
        // 1. 从DTO中获取用户名和密码
        String username = employeeLoginDTO.getUsername();
        String password = employeeLoginDTO.getPassword();

        // 2. 第一步验证：根据用户名查询员工（调用Mapper层）
        Employee employee = employeeMapper.getByUsername(username);
        if (employee == null) {
            // 用户名不存在，抛出运行时异常（后续会统一处理异常）
            throw new RuntimeException("用户名不存在");
        }

        // 3. 第二步验证：密码加密后对比（数据库里的密码是MD5加密的）
        // 把前端传的明文密码MD5加密
        String encryptPassword = DigestUtils.md5DigestAsHex(password.getBytes());
        // 对比加密后的密码和数据库里的密码
        if (!encryptPassword.equals(employee.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        // 4. 第三步验证：检查员工状态（1=启用，0=禁用）
        if (employee.getStatus() == 0) {
            throw new RuntimeException("账号已禁用");
        }

        // 5. 所有验证通过，返回员工对象
        return employee;
    }
}