package com.example.service;


import cn.hutool.core.util.StrUtil;
import com.example.entity.Account;
import com.example.entity.Employee;
import com.example.exception.CustomException;
import com.example.mapper.EmployeeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    @Resource
    private EmployeeMapper employeeMapper;

    public void add(Employee employee) {
        String username = employee.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if(dbEmployee != null) { //注册账号已存在 无法注册
            throw new CustomException("500","账号已存在，请输入其他账号");
        }
        //查询数据库No工号有没有重复
        Employee dbEmployee1 = employeeMapper.selectByNo(employee.getNo());
        if(dbEmployee1 != null) { //工号已存在 无法注册
            throw new CustomException("500","工号已存在，请输入其他工号");
        }
        if (StrUtil.isBlank(employee.getPassword())) { //密码没填
            employee.setPassword("123"); //默认密码123
        }
        if (StrUtil.isBlank(employee.getName())) { //名字没填
            employee.setName(employee.getUsername()); //默认名称
        }
        //*设置角色
        employee.setRole("EMP");   //员工角色
        employeeMapper.insert(employee);
    }

    public void update(Employee employee) {
        employeeMapper.updateById(employee);
    }

    public void deleteById(Integer id) {
        employeeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public List<Employee> selectAll(Employee employee) {
        return employeeMapper.selectAll(employee);
    }

    public Employee selectById(Integer id) {
        return employeeMapper.selectById(id);
    }

    public PageInfo<Employee> selectPage(Employee employee,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Employee> list = employeeMapper.selectAll(employee);
        return PageInfo.of(list);
    }

    public Employee login(Account account) {
        String username = account.getUsername();
        Employee dbEmployee = employeeMapper.selectByUsername(username);
        if(dbEmployee == null) { //没查询到该用户
            throw new CustomException("500","账号不存在");
        }
        //数据库存在该用户
        String password = account.getPassword();
        if(!dbEmployee.getPassword().equals(password)) { //用户输入的密码与数据库的密码不匹配
            throw new CustomException("500","账号或密码错误");
        }
        return dbEmployee;
    }

    //影院工作人员的注册由管理员添加


    public void updatePassword(Account account) {
        Integer id = account.getId();
        Employee employee = this.selectById(id);
        if(!employee.getPassword().equals(account.getPassword())) { //页面传过来的原密码与数据库的密码不相等
            throw new CustomException("500","原密码错误!");
        }
        employee.setPassword(account.getNewPassword()); //设置新密码
        this.update(employee);
    }

}
