package com.example.mapper;

import com.example.entity.Halls;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface HallsMapper {

    @Select("select * from `halls` where id = #{id}")
    Halls selectById(Integer id);

    void insert(Halls halls);

    void updateById(Halls halls);

    @Delete("delete from `halls` where id = #{id}")
    void deleteById(Integer id);

    List<Halls> selectByCinemaAndName(
            @Param("cinemaId") Integer cinemaId,
            @Param("name") String name
    );
}
