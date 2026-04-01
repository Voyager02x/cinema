package com.example.service;


import cn.hutool.core.util.ObjectUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.json.JSONUtil;
import com.example.entity.Movies;
import com.example.entity.Type;
import com.example.exception.CustomException;
import com.example.mapper.MoviesMapper;
import com.example.mapper.TypeMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class MoviesService {

    @Resource
    private MoviesMapper moviesMapper;
    @Resource
    private TypeMapper typeMapper;

    public void add(Movies movies) {
        if (StrUtil.isBlank(movies.getName())) { //名字没填
            throw new CustomException("500", "电影名不能为空");
        }
        movies.setTypeIds(JSONUtil.toJsonStr(movies.getIds()));
        moviesMapper.insert(movies);
    }

    public void update(Movies movies) {
        movies.setTypeIds(JSONUtil.toJsonStr(movies.getIds()));
        moviesMapper.updateById(movies);
    }

    public void deleteById(Integer id) {
        moviesMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public List<Movies> selectAll(Movies movies) {
        return moviesMapper.selectAll(movies);
    }

    public Movies selectById(Integer id) {
        return moviesMapper.selectById(id);
    }

    public PageInfo<Movies> selectPage(Movies movies,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Movies> list = moviesMapper.selectAll(movies);
        for (Movies dbMovies : list) {
            List<Integer> ids = JSONUtil.toList(dbMovies.getTypeIds(), Integer.class);
            dbMovies.setIds(ids);
            List<String> tmpList = new ArrayList<>();
            for (Integer typeId : ids) {
                Type type = typeMapper.selectById(typeId);
                if(ObjectUtil.isNotNull(type)){
                    tmpList.add(type.getName());
                }
            }
            dbMovies.setTypes(tmpList);
        }
        return PageInfo.of(list);
    }

}
