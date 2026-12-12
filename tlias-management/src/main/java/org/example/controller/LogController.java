package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.*;
import org.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/log")
@RestController
public class LogController {
    @Autowired
    private LogService logService;
    @GetMapping("/page")
    public Result page(@RequestParam Integer page,@RequestParam Integer pageSize){
        log.info("分页查询日志");
        PageResult<OperateLog> pageResult = logService.page(page,pageSize);
        return Result.success(pageResult);
    }
}
