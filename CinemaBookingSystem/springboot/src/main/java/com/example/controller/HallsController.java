package com.example.controller;

import com.example.common.Result;
import com.example.entity.Halls;
import com.example.entity.User;
import com.example.service.HallsService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/halls")
public class HallsController {

    @Resource
    private HallsService hallsService;

    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody Halls halls) {
        hallsService.add(halls);
        return Result.success();
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody Halls halls) {
        hallsService.update(halls);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        hallsService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        hallsService.deleteBatch(ids);
        return Result.success();
    }


    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Halls halls= hallsService.selectById(id);
        return Result.success(halls);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(Halls halls,
                             @RequestParam(defaultValue = "1") Integer pageNum,
                             @RequestParam(defaultValue = "10") Integer pageSize) {
        // 直接使用参数中的 cinemaId 进行查询
        PageInfo<Halls> pageInfo = hallsService.selectPage(halls, pageNum, pageSize);
        return Result.success(pageInfo);
}

}
