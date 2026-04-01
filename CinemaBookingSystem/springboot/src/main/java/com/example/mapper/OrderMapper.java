package com.example.mapper;

import com.example.entity.Order;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface OrderMapper {
    List<Order> selectAll(Order order);

    List<Order> selectByUserId(Long UserId);

    List<Order> selectByCinemaId(Long cinemaId);


    @Options(useGeneratedKeys = true, keyProperty = "id") // 关键配置
    int insert(Order order);
}
