package com.example.mapper;

import com.example.entity.Area;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface AreaMapper {
    List<Area> selectAll(Area area);

    @Select("select * from `area` where id = #{id}")
    Area selectById(Integer id);

    void insert(Area area);

    void updateById(Area area);

    @Delete("delete from `area` where id = #{id}")
    void deleteById(Integer id);

}
