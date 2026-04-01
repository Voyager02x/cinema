package com.example.controller;

import com.example.common.Result;
import com.example.entity.Schedule;
import com.example.service.ScheduleService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.View;

import java.util.List;

@RestController
@RequestMapping("/schedule")
public class ScheduleController {

    @Resource
    private ScheduleService scheduleService;


    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody Schedule schedule) {
        try {
            scheduleService.add(schedule);
            return Result.success();
        } catch (RuntimeException e) {
            return Result.error();
        }
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody Schedule schedule) {
        scheduleService.update(schedule);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        scheduleService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        scheduleService.deleteBatch(ids);
        return Result.success();
    }


    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Schedule schedule= scheduleService.selectById(id);
        return Result.success(schedule);
    }

    //多个查询
    @GetMapping("/selectByMoviesId/{moviesId}")
    public Result getByMoviesId(@PathVariable Long moviesId) {
        List<Schedule> list = scheduleService.getByMoviesId(moviesId);
        return Result.success(list);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(Schedule schedule,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        // 直接使用参数中的 cinemaId 进行查询
        PageInfo<Schedule> pageInfo = scheduleService.selectPage(schedule, pageNum, pageSize);
        return Result.success(pageInfo);
    }


}
