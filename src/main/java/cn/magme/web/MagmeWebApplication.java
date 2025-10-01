package cn.magme.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.transaction.annotation.EnableTransactionManagement;

/**
 * Spring Boot 主启动类
 * 
 * @author magme
 * @version 1.0
 */
@SpringBootApplication
@EnableCaching
@EnableAsync
@EnableScheduling
@EnableTransactionManagement
@ComponentScan(basePackages = "cn.magme")
@EntityScan(basePackages = "cn.magme.web.entity")
public class MagmeWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(MagmeWebApplication.class, args);
    }
}