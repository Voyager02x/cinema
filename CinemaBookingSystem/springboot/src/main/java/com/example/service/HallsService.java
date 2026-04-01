package com.example.service;


import cn.hutool.core.util.StrUtil;
import com.example.entity.Halls;
import com.example.exception.CustomException;
import com.example.mapper.HallsMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class HallsService {

    @Resource
    private HallsMapper hallsMapper;

    public void add(Halls halls) {
        if (StrUtil.isBlank(halls.getName())) { //名字没填
            throw new CustomException("500", "影厅名不能为空");
        }
        hallsMapper.insert(halls);
    }

    public void update(Halls halls) {
        hallsMapper.updateById(halls);
    }

    public void deleteById(Integer id) {
        hallsMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public Halls selectById(Integer id) {
        return hallsMapper.selectById(id);
    }

    public PageInfo<Halls> selectPage(Halls halls,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
//        List<Halls> list = hallsMapper.selectAll(halls);
        // 根据影院ID和名称模糊查询
        // 确保 halls 参数已携带 cinemaId
        List<Halls> list = hallsMapper.selectByCinemaAndName(
                halls.getCinemaId(),
                halls.getName()  // 允许为空（XML中已处理）
        );
        return new PageInfo<>(list);
    }

}
