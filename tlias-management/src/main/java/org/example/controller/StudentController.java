package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.example.anno.Log;
import org.example.pojo.*;
import org.example.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/students")
@RestController
public class StudentController {
    @Autowired
    private StudentService studentService;
    /**
     * 学员列表查询
     */
    @GetMapping
    public Result page(StudentQueryParam studentQueryParam){
        log.info("分页查询：{}",studentQueryParam);
        PageResult<Student> pageResult = studentService.page(studentQueryParam);
        return Result.success(pageResult);
    }
    /**
     * 添加学员
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Student student){
        log.info("添加学员：{}",student);
        studentService.add(student);
        return Result.success();
    }
    /**
     * 根据id查询学员
     */
    @GetMapping("/{id}")
    public Result selectById(@PathVariable Integer id){
        log.info("根据id查询学员：{}",id);
        Student student = studentService.selectById(id);
        return Result.success(student);
    }
    /**
     * 修改学员
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Student student){
        log.info("修改学员：{}",student);
        studentService.update(student);
        return Result.success();
    }
    /**
     * 删除学员
     */
    @Log
    @DeleteMapping("/{ids}")
    public Result delete(@PathVariable List<Integer> ids){
        log.info("删除学员：{}",ids);
        studentService.deleteBatch(ids);
        return Result.success();
    }
    /**
     * 学员违纪处理
     */
    @PutMapping("/violation/{id}/{score}")
    public Result violation(@PathVariable Integer id, @PathVariable Integer score){
        log.info("学员违纪处理：{}，{}",id,score);
        studentService.violation(id,score);
        return Result.success();
    }
}
