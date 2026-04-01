package com.example.controller;


import cn.hutool.core.date.DateField;
import cn.hutool.core.date.DateTime;
import cn.hutool.core.date.DateUtil;
import com.example.common.Result;
import com.example.entity.Account;
import com.example.entity.Admin;
import com.example.entity.Employee;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.service.AdminService;
import com.example.service.EmployeeService;
import com.example.service.UserService;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.HashMap;
import java.util.List;


@RestController
public class WebController {
    @Resource
    private EmployeeService employeeService;
    @Resource
    private AdminService adminService;
    @Resource
    private UserService userService;

    @GetMapping("/hello")
    public String hello(){
        return "hello";
    }
    //管理员or员工的登录
    @PostMapping("/login")
    public Result login(@RequestBody Account account, HttpServletRequest request){
        Account result = null;
        HttpSession session = request.getSession(); // 获取Session
        if ("ADMIN".equals(account.getRole())){  //管理员登录
            result = adminService.login(account);
        }else if ("EMP".equals(account.getRole())) {
            // 员工登录：获取员工信息（包含 cinema_id）
            Employee employee = employeeService.login(account);
            result = employee;
            // 将员工的 cinema_id 存入 Session
            session.setAttribute("cinemaId", employee.getCinemaId());
        }else if("USER".equals(account.getRole())){
            result = userService.login(account);
        }else {
            throw new CustomException("500","非法输入");
        }
        return Result.success(result);
    }

    //注册
    @PostMapping("/register")
    public Result register(@RequestBody User user){
        userService.register(user);  //注册的时候不用返回用户信息
        return Result.success();
    }
    //修改密码
    @PutMapping("/updatePassword")
    public Result updatePassword(@RequestBody Account account){
        if ("ADMIN".equals(account.getRole())){  //管理员登录
            adminService.updatePassword(account);
        }else if ("EMP".equals(account.getRole())){
            employeeService.updatePassword(account);
        }else if ("USER".equals(account.getRole())){
            userService.updatePassword(account);
        }else {
            throw new CustomException("500","非法输入");
        }
        return Result.success();
    }

    @GetMapping("/getYear")
    public Result getYear(){
        Date today = new Date();
        DateTime start = DateUtil.offsetMonth(today,-12 * 20);
        List<Integer> yearList = DateUtil.rangeToList(start,today, DateField.YEAR).stream().map(DateUtil::year).toList();
        return Result.success(yearList);
    }

}
