package com.example.service;


import cn.hutool.core.util.StrUtil;
import com.example.entity.Schedule;
import com.example.entity.Schedule;
import com.example.exception.CustomException;
import com.example.mapper.ScheduleMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ScheduleService {

    @Resource
    private ScheduleMapper scheduleMapper;

    public void add(Schedule schedule) {
        scheduleMapper.insert(schedule);
    }

    public void update(Schedule schedule) {
        scheduleMapper.updateById(schedule);
    }

    public void deleteById(Integer id) {
        scheduleMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public Schedule selectById(Integer id) {
        return scheduleMapper.selectById(id);
    }

    @Transactional
    public List<Schedule> getByMoviesId(Long moviesId) {
        return scheduleMapper.selectByMoviesId(moviesId);
    }

    public PageInfo<Schedule> selectPage(Schedule schedule, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Schedule> list = scheduleMapper.selectAll(schedule);
        return PageInfo.of(list);
    }



}
