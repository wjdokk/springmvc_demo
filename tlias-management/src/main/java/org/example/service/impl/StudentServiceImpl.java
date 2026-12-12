package org.example.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import org.example.mapper.StudentMapper;
import org.example.pojo.Emp;
import org.example.pojo.PageResult;
import org.example.pojo.Student;
import org.example.pojo.StudentQueryParam;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {
    @Autowired
    private StudentMapper studentMapper;
    /**
     * 学员列表查询
     * @param studentQueryParam
     * @return
     */
    @Override
    public PageResult<Student> page(StudentQueryParam studentQueryParam) {
        PageHelper.startPage(studentQueryParam.getPage(), studentQueryParam.getPageSize());
        List<Student> studentList = studentMapper.list(studentQueryParam);
        Page<Student> p = (Page<Student>)studentList;
        return new PageResult<Student>(p.getTotal(), p.getResult());
    }
    /**
     * 添加学员
     */
    @Override
    public void add(Student student) {
        student.setCreateTime(LocalDateTime.now());
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.add(student);
    }
    /**
     * 根据id查询学员
     */
    @Override
    public Student selectById(Integer id) {
        return studentMapper.selectById(id);
    }
    /**
     * 修改学员
     */
    @Override
    public void update(Student student) {
        student.setUpdateTime(LocalDateTime.now());
        studentMapper.update(student);
    }
    /**
     * 批量删除学员
     */
    @Override
    public void deleteBatch(List<Integer> ids) {
        studentMapper.deleteBatch(ids);
    }
    /**
     * 学员违纪处理
     */
    @Override
    public void violation(Integer id, Integer score) {
        //1. 获取违纪次数和总违纪分数
        Student s = studentMapper.selectById(id);
        int violationCount = s.getViolationCount()+1;
        int violationScore = s.getViolationScore() + score;
        s.setViolationCount((short) violationCount);
        s.setViolationScore((short) violationScore);
        s.setUpdateTime(LocalDateTime.now());
        studentMapper.update(s);
    }
}
