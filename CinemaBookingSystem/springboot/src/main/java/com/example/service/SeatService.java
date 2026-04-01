package com.example.service;

import com.example.entity.Seat;
import com.example.mapper.SeatMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class SeatService {
    private final SeatMapper seatMapper;

    /**
     * 获取某场次已售座位
     */
    public List<Seat> getSoldSeats(Integer scheduleId) {
        return seatMapper.selectSoldSeatsByScheduleId(scheduleId);
    }

//    @Transactional
//    public int batchInsertSeats(Integer scheduleId, List<Map<String, String>> seats) {
//        // 1. 基本校验
//        if (scheduleId == null || scheduleId <= 0) {
//            throw new IllegalArgumentException("无效场次ID");
//        }
//        if (seats.stream().anyMatch(s ->
//                !s.containsKey("row") || !s.containsKey("col"))) {
//            throw new IllegalArgumentException("座位行列信息不完整");
//        }
//
//        // 2. 转换参数为 Seat 对象列表
//        List<Seat> seatList = new ArrayList<>();
//        Set<String> uniqueSeats = new HashSet<>(); // 去重集合
//
//        for (Map<String, String> seat : seats) {
//            String row = seat.get("row");
//            String col = seat.get("col");
//            String key = row + "-" + col;
//
//            if (!uniqueSeats.contains(key)) {
//                seatList.add(new Seat(null, scheduleId, row, col, "SOLD"));
//                uniqueSeats.add(key);
//            }
//        }
//
//        // 3. 执行批量插入
//        if (!seatList.isEmpty()) {
//            return seatMapper.batchInsert(seatList);
//        }
//        return 0;
//    }

    @Transactional
    public List<String> batchInsertSeats(Integer scheduleId, List<Map<String, String>> seats) {
        // 1. 参数校验
        if (scheduleId == null || scheduleId <= 0) {
            throw new IllegalArgumentException("无效场次ID");
        }
        if (seats == null || seats.isEmpty()) {
            throw new IllegalArgumentException("座位数据不能为空");
        }

        // 2. 去重并生成座位ID列表
        Set<String> uniqueSeats = new HashSet<>();
        List<Seat> seatList = new ArrayList<>();
        List<String> seatIds = new ArrayList<>();

        for (Map<String, String> seat : seats) {
            String row = seat.get("row");
            String col = seat.get("col");

            if (row == null || col == null) {
                throw new IllegalArgumentException("座位行列信息不完整");
            }

            // 生成唯一键（如 A-1）
            String uniqueKey = row + "-" + col;
            if (uniqueSeats.add(uniqueKey)) { // 如果未重复
                // 3. 构建 Seat 对象
                seatList.add(new Seat(
                        null,
                        scheduleId,
                        row,
                        col,
                        "SOLD" // 默认状态为已售
                ));

                // 4. 生成前端需要的 seatId（如 A1）
                seatIds.add(row + col);
            }
        }

        // 5. 批量插入数据库
        if (!seatList.isEmpty()) {
            seatMapper.batchInsert(seatList);
        }

        // 6. 返回插入成功的座位ID列表
        return seatIds;
    }

}