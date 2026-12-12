package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.anno.Log;
import org.example.pojo.*;
import org.example.service.ClazzService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RequestMapping("/clazzs")
@RestController
public class ClazzController {
    /**
     * 班级列表查询
     */
    @Autowired
    private ClazzService clazzService;
    @GetMapping
    public Result page(ClazzQueryParam clazzQueryParam){
        log.info("分页查询：{}",clazzQueryParam);
        PageResult<Clazz> pageResult = clazzService.page(clazzQueryParam);
        return Result.success(pageResult);
    }
    /**
     * 添加班级
     */
    @Log
    @PostMapping//把json格式字符串封装到对象中
    public Result add(@RequestBody Clazz clazz){
        //System.out.println("添加部门"+dept);
        log.info("添加班级{}",clazz);
        clazzService.add(clazz);
        return Result.success();
    }
    /**
     * 根据id查询班级
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        log.info("根据id查询班级{}",id);
        Clazz clazz = clazzService.getById(id);
        return Result.success(clazz);
    }
    /**
     * 修改班级
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Clazz clazz){
        log.info("修改班级{}",clazz);
        clazzService.update(clazz);
        return Result.success();
    }
    /**
     * 删除班级
     */
    @Log
    @DeleteMapping("/{id}")
    public Result delete(@PathVariable Integer id){
        log.info("删除班级{}",id);
        clazzService.delete(id);
        return Result.success();
    }
    /**
     * 查询所有班级
     */
    @GetMapping("/list")
    public Result list(){
        log.info("查询所有班级");
        return Result.success(clazzService.list());
    }
}
