package com.example.mapper;

import com.example.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.math.BigDecimal;
import java.util.List;

public interface UserMapper {
    List<User> selectAll(User user);

    @Select("select * from `user` where id = #{id}")
    User selectById(Integer id);

    void insert(User user);

    void updateById(User user);

    @Delete("delete from `user` where id = #{id}")
    void deleteById(Integer id);

    @Select("select * from `user` where username = #{username}")
    User selectByUsername(String username);

    @Select("SELECT balance FROM user WHERE id = #{userId}")
    BigDecimal getBalance(Integer userId);

    @Update("UPDATE user SET balance = balance - #{amount} " +
            "WHERE id = #{userId} AND balance >= #{amount}")
    int deductBalance(@Param("userId") Integer userId,
                      @Param("amount") BigDecimal amount);

    @Update("UPDATE user SET balance = balance + #{amount} " +
            "WHERE id = #{userId}")
    int addBalance(@Param("userId") Integer userId,
                   @Param("amount") BigDecimal amount);
}
