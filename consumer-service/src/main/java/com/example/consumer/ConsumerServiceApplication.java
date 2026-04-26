package com.example.consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 服务消费者启动类。
 *
 * <p>通过启用 OpenFeign，消费者可以用声明式接口调用提供者服务，
 * 调用时只依赖服务名，不依赖服务实例的具体地址。</p>
 */
@EnableFeignClients
@SpringBootApplication
public class ConsumerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConsumerServiceApplication.class, args);
    }
}
