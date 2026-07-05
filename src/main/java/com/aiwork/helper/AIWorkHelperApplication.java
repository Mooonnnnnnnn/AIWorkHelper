/**
 * @author: 公众号：IT杨秀才
 * @doc:后端，AI知识进阶，后端面试场景题大全：https://golangstar.cn/
 */
package com.aiwork.helper;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.repository.config.EnableMongoRepositories;
import org.springframework.scheduling.annotation.EnableAsync;
@SpringBootApplication
@EnableMongoRepositories
@EnableAsync
public class AIWorkHelperApplication {

    public static void main(String[] args) {
        SpringApplication.run(AIWorkHelperApplication.class, args);
        System.out.println("==============================================");
        System.out.println("AIWorkHelper 启动成功!");
        System.out.println("HTTP API 服务: http://localhost:8888");
        System.out.println("WebSocket 服务: ws://localhost:9000/ws");
        System.out.println("==============================================");
    }
}
