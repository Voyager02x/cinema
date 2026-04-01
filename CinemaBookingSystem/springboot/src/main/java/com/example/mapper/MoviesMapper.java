package com.example.mapper;

import com.example.entity.Movies;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface MoviesMapper {
    List<Movies> selectAll(Movies movies);

    @Select("select * from `movies` where id = #{id}")
    Movies selectById(Integer id);

    void insert(Movies movies);

    void updateById(Movies movies);

    @Delete("delete from `movies` where id = #{id}")
    void deleteById(Integer id);

}
