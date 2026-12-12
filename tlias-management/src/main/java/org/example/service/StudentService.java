package org.example.service;

import org.example.pojo.PageResult;
import org.example.pojo.Student;
import org.example.pojo.StudentQueryParam;

import java.util.List;

public interface StudentService {
    PageResult<Student> page(StudentQueryParam studentQueryParam);

    void add(Student student);

    Student selectById(Integer id);

    void update(Student student);

    void deleteBatch(List<Integer> ids);

    void violation(Integer id, Integer score);
}
