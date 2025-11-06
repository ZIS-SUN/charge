package com.evcharge;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * 高校校园电动车智能充电平台 - 主启动类
 *
 * @author evcharge
 * @since 2025-11-05
 */
@SpringBootApplication
@MapperScan("com.evcharge.mapper")
@EnableTransactionManagement
public class EvChargeApplication {

    public static void main(String[] args) {
        SpringApplication.run(EvChargeApplication.class, args);
        System.out.println("========================================");
        System.out.println("电动车充电平台后端启动成功！");
        System.out.println("接口文档地址：http://localhost:8080/doc.html");
        System.out.println("========================================");
    }
}



