package com.example.mapper;

import com.example.entity.Cinema;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface CinemaMapper {
    List<Cinema> selectAll(Cinema cinema);

    @Select("select * from `cinema` where id = #{id}")
    Cinema selectById(Integer id);

    void insert(Cinema cinema);

    void updateById(Cinema cinema);



    @Delete("delete from `cinema` where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from `cinema` where username = #{username}")
    Cinema selectByUsername(String username);

    int updateByCinemaId( @Param("cinema") Cinema cinema,
                          @Param("cinemaId") Integer cinemaId);
}
