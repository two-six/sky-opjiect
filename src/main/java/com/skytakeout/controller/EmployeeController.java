package com.skytakeout.controller;

import com.skytakeout.dto.EmployeeLoginDTO;
import com.skytakeout.entity.Employee;
import com.skytakeout.service.EmployeeService;
import com.skytakeout.utils.JwtUtil;
import com.skytakeout.utils.Result;
import com.skytakeout.vo.EmployeeLoginVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/login")
    public Result<EmployeeLoginVO> login(@RequestBody EmployeeLoginDTO loginDTO) {
        try {
            Employee employee = employeeService.login(loginDTO);
            String token = JwtUtil.generateToken(employee.getId());

            EmployeeLoginVO loginVO = new EmployeeLoginVO();
            loginVO.setId(employee.getId());
            loginVO.setName(employee.getName());
            loginVO.setToken(token);

            return Result.success(loginVO);
        } catch (RuntimeException e) {
            return Result.error(e.getMessage());
        }
    }
}