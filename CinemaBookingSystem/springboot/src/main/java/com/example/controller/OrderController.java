package com.example.controller;

import com.example.common.Result;
import com.example.entity.Order;
import com.example.entity.Schedule;
import com.example.mapper.OrderMapper;
import com.example.service.OrderService;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderMapper orderMapper; // 声明Mapper
    private final OrderService orderService;

    //查询所有order数据
    @GetMapping("/selectAll")
    public Result selectAll(Order order) {
        List<Order> list = orderService.selectAll(order);
        return Result.success(list);
    }

    //多个查询
    @GetMapping("/selectByUserId/{userId}")
    public Result getByUserId(@PathVariable Long userId) {
        List<Order> list = orderService.getByUserId(userId);
        return Result.success(list);
    }

    //多个查询
    @GetMapping("/selectByCinemaId/{cinemaId}")
    public Result getByCinemaId(@PathVariable Long cinemaId) {
        List<Order> list = orderService.getByCinemaId(cinemaId);
        return Result.success(list);
    }


    @GetMapping("/selectPage")
    public Result selectPage(Order order,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Order> pageInfo = orderService.selectPage(order,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/create")
    public Result createOrder(
            @RequestParam Integer userId,
            @RequestParam Integer scheduleId,
            @RequestParam Integer cinemaId,
            @RequestParam List<String> seatIds,
            @RequestParam BigDecimal amount
    ) {
        try {
            // 1. 参数验证
            if (userId == null || scheduleId == null || seatIds == null || amount == null) {
                return Result.error("400", "缺少必要参数");
            }

            // 2. 构建订单对象
            Order order = new Order();
            order.setUserId(userId);
            order.setScheduleId(scheduleId);
            order.setCinemaId(cinemaId);
            order.setSeatIds(seatIds.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(","))); // List转逗号分隔字符串
            order.setStatus("待取票");
            order.setAmount(amount);
            order.setCreateTime(LocalDateTime.now());

            // 3. 直接操作Mapper插入数据库
            int affectedRows = orderMapper.insert(order);

            if (affectedRows > 0 && order.getId() != null) {
                return Result.success(order.getId());
            } else {
                return Result.error("500", "数据库操作异常");
            }

        } catch (Exception e) {
            // 5. 异常处理
            return Result.error("500", "订单创建失败: " + e.getMessage());
        }
    }
}