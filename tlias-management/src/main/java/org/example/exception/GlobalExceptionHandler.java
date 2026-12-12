package org.example.exception;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Result;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler
    public Result handleException(Exception e){
        log.error("程序出错了",e);
        return Result.error("出错了，联系管理员");
    }
    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e){
        log.error("程序出错了",e);
        String message = e.getMessage();
        int i = message.indexOf("Duplicate entry");
        String errMsg = message.substring(i);
        String[] arr = errMsg.split(" ");
        return Result.error(arr[2] + " 已存在");
    }
    // 新增：捕获班级有学生的自定义异常
    @ExceptionHandler(ClassHasStudentException.class)
    public Result handleClassHasStudentException(ClassHasStudentException e){
        // 这个不用打印error日志，属于业务提示，不是系统bug
        return Result.error(e.getMessage());
    }
    // 新增：捕获部门有员工的自定义异常
    @ExceptionHandler(DeptHasStudentException.class)
    public Result handleDeptHasStudentException(DeptHasStudentException e){
        // 这个不用打印error日志，属于业务提示，不是系统bug
        return Result.error(e.getMessage());
    }
}
