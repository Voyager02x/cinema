package com.example.mapper;

import com.example.entity.Type;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Select;

import java.util.List;

public interface TypeMapper {
    List<Type> selectAll(Type type);

    @Select("select * from `type` where id = #{id}")
    Type selectById(Integer id);

    void insert(Type type);

    void updateById(Type type);

    @Delete("delete from `type` where id = #{id}")
    void deleteById(Integer id);

}
