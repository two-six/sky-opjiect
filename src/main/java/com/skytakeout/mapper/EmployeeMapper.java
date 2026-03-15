package com.skytakeout.mapper;


import com.skytakeout.entity.Employee; // 导入Employee实体类
import org.apache.ibatis.annotations.Mapper; // 导入MyBatis的Mapper注解
import org.apache.ibatis.annotations.Select; // 导入MyBatis的Select注解

/**
 * 员工数据库操作接口（Mapper）：定义操作employee表的方法
 */
@Mapper // 核心注解：标记这是MyBatis的Mapper接口，Spring会自动创建实现类
public interface EmployeeMapper {

    /**
     * 根据用户名查询员工信息
     * @param username 登录用户名
     * @return 员工对象（null表示用户名不存在）
     */
    @Select("select * from employee where username = #{username}") // 注解里写SQL
    Employee getByUsername(String username); // 方法：接收用户名，返回Employee对象
}
