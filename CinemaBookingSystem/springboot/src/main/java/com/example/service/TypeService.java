package com.example.service;


import cn.hutool.core.util.StrUtil;
import com.example.entity.Type;
import com.example.exception.CustomException;
import com.example.mapper.TypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TypeService {

    @Resource
    private TypeMapper typeMapper;

    public void add(Type type) {
        if (StrUtil.isBlank(type.getName())) { //名字没填
            throw new CustomException("500", "类型名称不能为空");
        }
        typeMapper.insert(type);
    }

    public void update(Type type) {
        typeMapper.updateById(type);
    }

    public void deleteById(Integer id) {
        typeMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public List<Type> selectAll(Type type) {
        return typeMapper.selectAll(type);
    }

    public Type selectById(Integer id) {
        return typeMapper.selectById(id);
    }

    public PageInfo<Type> selectPage(Type type,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Type> list = typeMapper.selectAll(type);
        return PageInfo.of(list);
    }

}
