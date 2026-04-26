package com.example.consumer.client;

import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 服务提供者远程调用客户端。
 *
 * <p>Feign 会根据服务名 provider-service 结合注册中心完成服务发现，
 * 并把接口方法自动转换为 HTTP 调用。</p>
 */
@FeignClient(name = "provider-service")
public interface ProviderClient {

    /**
     * 调用服务提供者的问候接口。
     *
     * @return 服务提供者返回的响应数据
     */
    @GetMapping("/provider/hello")
    Map<String, String> hello();
}
