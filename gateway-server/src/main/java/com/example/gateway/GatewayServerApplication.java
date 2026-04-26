package com.example.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 网关服务启动类。
 *
 * <p>网关作为系统统一入口，负责把外部请求转发到内部微服务，
 * 后续可以继续扩展鉴权、限流、灰度发布和统一日志等横切能力。</p>
 */
@SpringBootApplication
public class GatewayServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(GatewayServerApplication.class, args);
    }
}
