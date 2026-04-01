package com.example.mapper;

import com.example.entity.Seat;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface SeatMapper {

    List<Seat> selectSoldSeatsByScheduleId(Integer scheduleId);

    int batchInsert(List<Seat> seats);
}
