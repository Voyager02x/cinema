package com.example.controller;

import com.example.common.Result;
import com.example.entity.Cinema;
import com.example.exception.CustomException;
import com.example.service.CinemaService;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cinema")
public class CinemaController {

    @Resource
    private CinemaService cinemaService;

    //新增数据
    @PostMapping("/add")
    public Result add(@RequestBody Cinema cinema) {
        cinemaService.add(cinema);
        return Result.success();
    }

    //更新数据
    @PutMapping("/update")
    public Result update(@RequestBody Cinema cinema) {
        cinemaService.update(cinema);
        return Result.success();
    }
    //删除单个数据
    @DeleteMapping("/deleteById/{id}")
    public Result deleteById(@PathVariable Integer id) {
        cinemaService.deleteById(id);
        return Result.success();
    }

    //批量删除多行数据
    @DeleteMapping("/deleteBatch")
    public Result deleteBatch(@RequestBody List<Integer>  ids) {
        cinemaService.deleteBatch(ids);
        return Result.success();
    }

    //查询所有cinema数据
    @GetMapping("/selectAll")
    public Result selectAll(Cinema cinema) {
        List<Cinema> list = cinemaService.selectAll(cinema);
        return Result.success(list);
    }
    //单个查询
    @GetMapping("/selectById/{id}")
    public Result selectById(@PathVariable Integer id) {
        Cinema cinema= cinemaService.selectById(id);
        return Result.success(cinema);
    }

//    pageNum当前页面，pageSize每页的个数
    @GetMapping("/selectPage")
    public Result selectPage(Cinema cinema,
                            @RequestParam(defaultValue = "1") Integer pageNum,
                            @RequestParam(defaultValue = "10") Integer pageSize) {
        PageInfo<Cinema> pageInfo = cinemaService.selectPage(cinema,pageNum, pageSize);
        return Result.success(pageInfo);
    }

    @PostMapping("/cinema/update")
    public Result updateCinema(@RequestBody Cinema cinema, HttpServletRequest request) {
        HttpSession session = request.getSession();

        // 1. 校验是否员工登录
        String role = (String) session.getAttribute("role");
        if (!"EMP".equals(role)) {
            throw new CustomException("403", "无权操作");
        }

        // 2. 从 Session 获取 cinema_id
        Integer cinemaId = (Integer) session.getAttribute("cinemaId");
        if (cinemaId == null) {
            throw new CustomException("401", "请先登录");
        }

        // 3. 调用 Service 方法（自动绑定 cinema_id）
        cinemaService.updateCinema(cinema, cinemaId);
        return Result.success();
    }

}
