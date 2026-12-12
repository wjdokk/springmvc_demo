package org.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.server.servlet.context.ServletComponentScan;

@ServletComponentScan
@SpringBootApplication
@MapperScan("org.example.mapper")
public class TliasManagementApplication {

    public static void main(String[] args) {
        SpringApplication.run(TliasManagementApplication.class, args);
    }

}
