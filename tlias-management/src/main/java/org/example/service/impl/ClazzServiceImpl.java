package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.exception.ClassHasStudentException;
import org.example.mapper.ClazzMapper;
import org.example.mapper.StudentMapper;
import org.example.pojo.*;
import org.example.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ClazzServiceImpl implements ClazzService {
    @Autowired
    private ClazzMapper clazzMapper;
    @Autowired
    private StudentMapper studentMapper;

    /**
     * 分页查询班级
     * @param clazzQueryParam
     * @return
     */
    @Override
    public PageResult<Clazz> page(ClazzQueryParam clazzQueryParam) {
        //仅仅对其后的第一个查询生效
        PageHelper.startPage(clazzQueryParam.getPage(), clazzQueryParam.getPageSize());
        List<Clazz> clazzList = clazzMapper.list(clazzQueryParam);
        LocalDate today = LocalDate.now();

        // stream 遍历设置状态
        clazzList.stream().forEach(clazz -> {
            LocalDate beginDate = clazz.getBeginDate();
            LocalDate endDate = clazz.getEndDate();
            if (beginDate == null || endDate == null) {
                clazz.setStatus("未知");
            } else if (today.isBefore(beginDate)) {
                clazz.setStatus("未开班");
            } else if (today.isAfter(endDate)) {
                clazz.setStatus("已结课");
            } else {
                clazz.setStatus("在读");
            }
        });

        Page<Clazz> p = (Page<Clazz>)clazzList;
        return new PageResult<Clazz>(p.getTotal(), p.getResult());
    }
    /**
     * 添加班级信息
     */
    @Override
    public void add(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.insert(clazz);
    }
    /**
     * 根据id查询班级信息
     */
    @Override
    public Clazz getById(Integer id) {
        return clazzMapper.selectById(id);
    }
    /**
     * 修改班级
     */
    @Override
    public void update(Clazz clazz) {
        clazz.setUpdateTime(LocalDateTime.now());
        clazzMapper.updateById(clazz);
    }
    /**
     * 删除班级
     */
    @Override
    public void delete(Integer id) {
        // 1. 查询这个班级下有没有学生
        Long count = studentMapper.countByClazzId(id);
        // 2. 判断：数量>0，抛出我们刚刚写的自定义异常
        if(count > 0){
            throw new ClassHasStudentException("对不起, 该班级下有学生, 不能直接删除");
        }
        clazzMapper.deleteById(id);
    }
    /**
     * 查询所有班级
     */
    @Override
    public List<Clazz> list() {
        return clazzMapper.selectAll();
    }
}
