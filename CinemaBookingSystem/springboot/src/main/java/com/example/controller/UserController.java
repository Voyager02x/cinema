package com.example.controller;

import com.example.common.Result;
import com.example.entity.User;
import com.example.service.RechargeService;
import com.example.service.UserService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    @Resource
    private UserService userService;

    private final RechargeService rechargeService;

    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody User user) {
        userService.add(user);
        return Result.success();
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody User user) {
        userService.update(user);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        userService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        userService.deleteBatch(ids);
        return Result.success();
    }

    //查询所有user数据
    @GetMapping("/selectAll")
    public Result selectAll(User user) {
        List<User> list = userService.selectAll(user);
        return Result.success(list);
    }
    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        User user= userService.selectById(id);
        return Result.success(user);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(User user,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<User> pageInfo = userService.selectPage(user,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    // 获取余额
    @GetMapping("/balance")
    public BigDecimal getBalance(@RequestParam Integer userId) {
        return userService.getBalance(userId);
    }


    @PostMapping("/deduct")
    public ResponseEntity<Map<String, Object>> deductBalance(
            @RequestParam Integer userId,
            @RequestParam BigDecimal amount) {

        try {
            boolean success = userService.deductBalance(userId, amount);

            Map<String, Object> response = new HashMap<>();
            if (success) {
                response.put("success", true);
                response.put("message", "扣款成功");
                return ResponseEntity.ok(response);
            } else {
                response.put("success", false);
                response.put("message", "余额不足");
                return ResponseEntity.badRequest().body(response);
            }

        } catch (Exception e) {
            Map<String, Object> errorResponse = new HashMap<>();
            errorResponse.put("success", false);
            errorResponse.put("message", "扣款操作异常: " + e.getMessage());
            return ResponseEntity.internalServerError().body(errorResponse);
        }
    }

    @PostMapping("/recharge")
    public ResponseEntity<?> recharge(
            @RequestParam(value = "userId") Integer userId,
            @RequestParam BigDecimal amount
    ) {
        try {
            rechargeService.recharge(userId, amount);
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "message", "充值成功"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "success", false,
                    "message", e.getMessage()
            ));
        }
    }

}
