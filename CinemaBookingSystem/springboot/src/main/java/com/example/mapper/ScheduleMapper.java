package com.example.mapper;

import com.example.entity.Halls;
import com.example.entity.Schedule;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface ScheduleMapper {
    List<Schedule> selectAll(Schedule schedule);

    @Select("select * from `schedule` where id = #{id}")
    Schedule selectById(Integer id);

    void insert(Schedule schedule);

    void updateById(Schedule schedule);

    @Delete("delete from `schedule` where id = #{id}")
    void deleteById(Integer id);


    List<Schedule> selectByMoviesId(Long moviesId);

}
