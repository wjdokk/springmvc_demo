package org.example.controller;

import lombok.extern.slf4j.Slf4j;
import org.example.pojo.Emp;
import org.example.pojo.LoginResult;
import org.example.pojo.Result;
import org.example.service.EmpService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping
public class LoginController {
    @Autowired
    private EmpService empService;
    @PostMapping("/login")
    public Result login(@RequestBody Emp emp){
        log.info("登录：{}",emp);
        LoginResult loginResult = empService.login(emp);
        if(loginResult != null){
            return Result.success(loginResult);
        }
        return Result.error("用户名或密码错误");
    }

    @PostMapping("/query")
    public Result query(@RequestBody Emp emp) {
        log.info("查询：{}", emp);
        return Result.success();
    }
    @PostMapping("/logout")
    public Result logout(){
        log.info("退出登录");
       return Result.success();

    }
}
