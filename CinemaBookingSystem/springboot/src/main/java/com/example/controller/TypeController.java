package com.example.controller;

import com.example.common.Result;
import com.example.entity.Type;
import com.example.service.TypeService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/type")
public class TypeController {

    @Resource
    private TypeService typeService;

    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody Type type) {
        typeService.add(type);
        return Result.success();
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody Type type) {
        typeService.update(type);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        typeService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        typeService.deleteBatch(ids);
        return Result.success();
    }

    //查询所有type数据
    @GetMapping("/selectAll")
    public Result selectAll(Type type) {
        List<Type> list = typeService.selectAll(type);
        return Result.success(list);
    }
    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Type type= typeService.selectById(id);
        return Result.success(type);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(Type type,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Type> pageInfo = typeService.selectPage(type,pageNum, pageSize);
        return Result.success(pageInfo);
    }

}
