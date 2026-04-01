package com.example.service;

import com.example.common.Result;
import com.example.entity.*;
import com.example.mapper.OrderMapper;
import com.example.mapper.SeatMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderMapper orderMapper;

    public Result createOrder(Integer userId, Integer scheduleId,Integer cinemaId, List<Integer> seatIds, BigDecimal amount) {
        try {
            Order order = new Order();
            order.setUserId(userId);
            order.setScheduleId(scheduleId);
            order.setCinemaId(cinemaId);
            order.setSeatIds(seatIds.stream()
                    .map(String::valueOf)
                    .collect(Collectors.joining(",")));
            order.setStatus("待取票");
            order.setAmount(amount);
            order.setCreateTime(LocalDateTime.now());

            orderMapper.insert(order); // 插入订单

            // 返回成功结果（订单ID放在data里）
            return Result.success(order.getId());

        } catch (Exception e) {
            // 返回业务错误
            return Result.error("500", "创建订单失败: " + e.getMessage());
        }
    }

    public List<Order> selectAll(Order order) {
        return orderMapper.selectAll(order);
    }

    @Transactional
    public List<Order> getByUserId(Long userId) {
        return orderMapper.selectByUserId(userId);
    }

    @Transactional
    public List<Order> getByCinemaId(Long cinemaId) {
        return orderMapper.selectByCinemaId(cinemaId);
    }

    public PageInfo<Order> selectPage(Order order, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Order> list = orderMapper.selectAll(order);
        return PageInfo.of(list);
    }

}