package com.example.service;


import cn.hutool.core.util.StrUtil;
import com.example.entity.Account;
import com.example.entity.Employee;
import com.example.entity.User;
import com.example.exception.CustomException;
import com.example.mapper.UserMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class UserService {

    @Resource
    private UserMapper userMapper;

    public void add(User user) {
        String username = user.getUsername();
        User dbUser = userMapper.selectByUsername(username);
        if(dbUser != null) { //账号已存在 无法新增
            throw new CustomException("500","账号已存在，请输入其他账号");
        }
        if (StrUtil.isBlank(user.getPassword())) { //密码没填
            user.setPassword("user"); //默认密码user
        }
        if (StrUtil.isBlank(user.getName())) { //名字没填
            user.setName(user.getUsername()); //默认名称
        }
        //*设置角色
        user.setRole("USER");   //用户角色
        user.setBalance(BigDecimal.ZERO);
        userMapper.insert(user);
    }

    public void update(User user) {
        userMapper.updateById(user);
    }

    public void deleteById(Integer id) {
        userMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public List<User> selectAll(User user) {
        return userMapper.selectAll(user);
    }

    public User selectById(Integer id) {
        return userMapper.selectById(id);
    }

    public PageInfo<User> selectPage(User user,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<User> list = userMapper.selectAll(user);
        return PageInfo.of(list);
    }

    public User login(Account account) {
        String username = account.getUsername();
        User dbUser = userMapper.selectByUsername(username);
        if(dbUser == null) { //没查询到该用户
            throw new CustomException("500","账号不存在");
        }
        //数据库存在该用户
        String password = account.getPassword();
        if(!dbUser.getPassword().equals(password)) { //用户输入的密码与数据库的密码不匹配
            throw new CustomException("500","账号或密码错误");
        }
        return dbUser;
    }

    public void register(User user) {
        this.add(user);
    }

    public void updatePassword(Account account) {
        Integer id = account.getId();
        User user = this.selectById(id);
        if(!user.getPassword().equals(account.getPassword())) { //页面传过来的原密码与数据库的密码不相等
            throw new CustomException("500","原密码错误!");
        }
        user.setPassword(account.getNewPassword()); //设置新密码
        this.update(user);
    }


    @Transactional
    public boolean deductBalance(Integer userId, BigDecimal amount) {
        // 参数校验
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("扣款金额必须大于0");
        }

        // 直接执行原子扣款操作
        int affectedRows = userMapper.deductBalance(userId, amount);
        return affectedRows > 0;
    }

//    // 新增充值方法
//    @Transactional
//    public void recharge(Integer userId, BigDecimal amount) {
//        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
//            throw new IllegalArgumentException("充值金额必须大于0");
//        }
//
//        int rows = userMapper.addBalance(userId, amount);
//        if (rows == 0) {
//            throw new RuntimeException("用户不存在");
//        }
//    }

    public BigDecimal getBalance(Integer userId) {
        return userMapper.getBalance(userId);
    }

}
