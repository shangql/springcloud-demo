package com.example.consumer.controller;

import java.util.LinkedHashMap;
import java.util.Map;

import com.example.consumer.client.ProviderClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 服务消费者示例接口。
 *
 * <p>该控制器演示消费者如何通过 Feign 调用服务提供者，
 * 用于验证注册中心、服务发现和远程调用链路是否正常。</p>
 */
@RestController
@RequestMapping("/consumer")
public class ConsumerController {

    private final ProviderClient providerClient;

    public ConsumerController(ProviderClient providerClient) {
        this.providerClient = providerClient;
    }

    /**
     * 聚合消费者自身信息和提供者响应信息。
     *
     * @return 包含调用链路结果的响应数据
     */
    @GetMapping("/hello")
    public Map<String, Object> hello() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("service", "consumer-service");
        response.put("message", "服务消费者调用成功");
        response.put("provider", providerClient.hello());
        return response;
    }
}
