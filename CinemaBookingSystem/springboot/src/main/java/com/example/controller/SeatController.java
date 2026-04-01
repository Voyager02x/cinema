package com.example.controller;

import com.example.common.Result;
import com.example.entity.Seat;
import com.example.service.SeatService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/seat")
@RequiredArgsConstructor
public class SeatController {
    private final SeatService seatService;

    @GetMapping("/sold")
    public Result getSoldSeats(@RequestParam Integer scheduleId) {
        List<Seat> seats = seatService.getSoldSeats(scheduleId);
        return Result.success(seats != null ? seats : Collections.emptyList());
    }

//    @PostMapping("/batchInsert")
//    public Result batchInsertSeats(
//            @RequestParam Integer scheduleId, // 场次ID
//            @RequestBody List<Map<String, String>> seats // 直接接收座位行列信息
//    ) {
//        if (seats == null || seats.isEmpty()) {
//            return Result.error( );
//        }
//        int inserted = seatService.batchInsertSeats(scheduleId, seats);
//        return Result.success(inserted);
//    }

    @PostMapping("/batchInsert")
    public Result batchInsertSeats(
            @RequestParam Integer scheduleId,
            @RequestBody List<Map<String, String>> seats
    ) {
        try {
            // 直接传递原始 seats 数据给 Service 层处理
            List<String> insertedSeats = seatService.batchInsertSeats(scheduleId, seats);
            return Result.success(insertedSeats);

        } catch (IllegalArgumentException e) {
            // 捕获Service层抛出的参数异常
            return Result.error("400", e.getMessage());
        } catch (Exception e) {
            // 其他异常处理
            return Result.error("500", "服务器内部错误");
        }
    }


}