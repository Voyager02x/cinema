package com.example.service;

import com.example.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class RechargeService {
    private final UserMapper userMapper;

    @Transactional
    public void recharge(Integer userId, BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("充值金额必须大于0");
        }

        int rows = userMapper.addBalance(userId, amount);
        if (rows == 0) {
            throw new RuntimeException("用户不存在");
        }
    }
}