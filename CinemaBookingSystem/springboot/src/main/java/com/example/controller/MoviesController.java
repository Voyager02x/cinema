package com.example.controller;

import cn.hutool.json.JSON;
import cn.hutool.json.JSONUtil;
import com.example.common.Result;
import com.example.entity.Movies;
import com.example.service.MoviesService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MoviesController {

    @Resource
    private MoviesService moviesService;

    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody Movies movies) {
        moviesService.add(movies);
        return Result.success();
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody Movies movies) {
        moviesService.update(movies);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        moviesService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        moviesService.deleteBatch(ids);
        return Result.success();
    }

    //查询所有movies数据
    @GetMapping("/selectAll")
    public Result selectAll(Movies movies) {
        List<Movies> list = moviesService.selectAll(movies);
        return Result.success(list);
    }
    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Movies movies= moviesService.selectById(id);
        return Result.success(movies);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(Movies movies,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Movies> pageInfo = moviesService.selectPage(movies,pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
