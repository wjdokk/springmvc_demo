package org.example.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.example.anno.Log;
import org.example.pojo.Dept;
import org.example.pojo.Result;
import org.example.service.DeptService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController {
    //private static final Logger log = LoggerFactory.getLogger(DeptController.class);
    @Autowired
    private DeptService deptService;
    @GetMapping
    public Result list(){
        //System.out.println("查询全部部门数据");
        log.info("查询全部部门数据");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }
//HttpServletRequest方法
    //    @DeleteMapping
//    public Result delete(HttpServletRequest req){
//        String idStr = req.getParameter("id");
//        int id = Integer.parseInt(idStr);
//        System.out.println("根据id删除部门"+id);
//        return Result.success();
//    }
    //@RequestParam
    @Log
    @DeleteMapping
    public Result delete(Integer id){
        //System.out.println("根据id删除部门"+id);
        log.info("根据id删除部门{}",id);
        deptService.deleteById(id);
        return Result.success();
    }
    @Log
    @PostMapping//把json格式字符串封装到对象中
    public Result add(@RequestBody Dept dept){
        //System.out.println("添加部门"+dept);
        log.info("添加部门{}",dept);
        deptService.add(dept);
        return Result.success();
    }
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id){
        //System.out.println("根据id查询部门"+id);
        log.info("根据id查询部门{}",id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }
    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept){
        //System.out.println("修改部门"+dept);
        log.info("修改部门{}",dept);
        deptService.update(dept);
        return Result.success();
    }
}
