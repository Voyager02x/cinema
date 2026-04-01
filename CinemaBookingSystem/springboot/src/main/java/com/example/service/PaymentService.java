package com.example.service;

import com.example.entity.Order;
import com.example.mapper.OrderMapper;
import com.example.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PaymentService {
    private final UserMapper userMapper;

    @Transactional(rollbackFor = Exception.class)
    public void processPayment(Integer userId, BigDecimal amount) {
        // 1. 验证金额有效性
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("金额必须大于0");
        }

        // 2. 原子性扣费（避免并发问题）
        int updated = userMapper.deductBalance(userId, amount);
        if (updated == 0) {
            throw new RuntimeException("余额不足，扣款失败");
        }
    }
}