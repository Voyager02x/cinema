package com.example.controller;

import com.example.common.Result;
import com.example.entity.Area;
import com.example.service.AreaService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/area")
public class AreaController {

    @Resource
    private AreaService areaService;

    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody Area area) {
        areaService.add(area);
        return Result.success();
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody Area area) {
        areaService.update(area);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        areaService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        areaService.deleteBatch(ids);
        return Result.success();
    }

    //查询所有area数据
    @GetMapping("/selectAll")
    public Result selectAll(Area area) {
        List<Area> list = areaService.selectAll(area);
        return Result.success(list);
    }
    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Area area= areaService.selectById(id);
        return Result.success(area);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(Area area,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Area> pageInfo = areaService.selectPage(area,pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
