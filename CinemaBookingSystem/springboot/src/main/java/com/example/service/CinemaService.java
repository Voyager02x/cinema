package com.example.service;


import cn.hutool.core.util.StrUtil;
import com.example.entity.Cinema;
import com.example.exception.CustomException;
import com.example.mapper.CinemaMapper;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {

    @Resource
    private CinemaMapper cinemaMapper;

    public void add(Cinema cinema) {
        if (StrUtil.isBlank(cinema.getName())) { //名字没填
            throw new CustomException("500", "影院名称不能为空");
        }
        //*设置角色
        cinema.setRole("CINEMA");   //管理员角色
        cinema.setStatus("待审核");
        cinemaMapper.insert(cinema);
    }

    public void update(Cinema cinema) {
        cinemaMapper.updateById(cinema);
    }

    public void deleteById(Integer id) {
        cinemaMapper.deleteById(id);
    }

    public void deleteBatch(List<Integer> ids) {
        for (Integer id : ids) {
            this.deleteById(id);
        }
    }

    public List<Cinema> selectAll(Cinema cinema) {
        return cinemaMapper.selectAll(cinema);
    }

    public Cinema selectById(Integer id) {
        return cinemaMapper.selectById(id);
    }

    public PageInfo<Cinema> selectPage(Cinema cinema,Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        List<Cinema> list = cinemaMapper.selectAll(cinema);
        return PageInfo.of(list);
    }

    public void updateCinema(Cinema cinema, Integer cinemaId) {
        // 1. 参数校验
        if (cinemaId == null) {
            throw new IllegalArgumentException("影院ID不能为空");
        }
        if (cinema == null) {
            throw new IllegalArgumentException("影院数据不能为空");
        }

        // 2. 设置要更新的影院ID（防止前端篡改）
        cinema.setId(cinemaId); // 强制覆盖前端可能传递的ID

        // 3. 调用Mapper执行更新
        int rows = cinemaMapper.updateByCinemaId(cinema, cinemaId);

        // 4. 检查是否更新成功
        if (rows == 0) {
            throw new RuntimeException("更新失败：影院不存在或无权修改");
        }
    }
}
