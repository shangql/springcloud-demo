package com.example.provider.controller;

import java.time.OffsetDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 服务提供者示例接口。
 *
 * <p>这里使用简单的 Map 返回结果，便于初始项目快速验证链路；
 * 真实业务中建议改为统一响应对象，便于扩展错误码、链路追踪编号和分页信息。</p>
 */
@RestController
@RequestMapping("/provider")
public class ProviderController {

    /**
     * 返回服务提供者的健康问候信息。
     *
     * @return 包含服务名、消息和当前时间的响应数据
     */
    @GetMapping("/hello")
    public Map<String, String> hello() {
        Map<String, String> response = new LinkedHashMap<>();
        response.put("service", "provider-service");
        response.put("message", "服务提供者调用成功");
        response.put("time", OffsetDateTime.now().toString());
        return response;
    }
}
