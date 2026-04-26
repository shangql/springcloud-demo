# Spring Cloud 示例项目

这是一个基于 Maven 多模块组织的 Spring Cloud 示例项目，包含注册中心、网关、服务提供者和服务消费者四个基础模块。

## 技术栈

- Java 17
- Spring Boot 3.5.0
- Spring Cloud 2025.0.0
- Spring Cloud Netflix Eureka
- Spring Cloud Gateway
- Spring Cloud OpenFeign

## 模块说明

| 模块 | 端口 | 说明 |
| --- | --- | --- |
| `discovery-server` | `8761` | Eureka 注册中心 |
| `gateway-server` | `8080` | 统一网关入口 |
| `provider-service` | `8081` | 示例服务提供者 |
| `consumer-service` | `8082` | 示例服务消费者，使用 OpenFeign 调用提供者 |

## 启动顺序

```bash
mvn clean package
mvn -pl discovery-server spring-boot:run
mvn -pl provider-service spring-boot:run
mvn -pl consumer-service spring-boot:run
mvn -pl gateway-server spring-boot:run
```

## 验证接口

```bash
curl http://localhost:8081/provider/hello
curl http://localhost:8082/consumer/hello
curl http://localhost:8080/provider/provider/hello
curl http://localhost:8080/consumer/consumer/hello
```

## 目录结构

```text
springcloud-demo
├── discovery-server
├── gateway-server
├── provider-service
└── consumer-service
```
