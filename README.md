# Spring Boot 学习练习

使用 Java 21、Spring Boot 3.5 和 Maven 练习 REST 接口、请求参数、校验、异常处理和日志。当前为本地学习项目。

## 当前练习

- `GET /hello?name=小明`：返回问候语。
- `name` 是必填参数，不能为空或纯空格；不符合条件时返回 HTTP 400。
- 使用 MockMvc 测试正常请求、缺参、空字符串和纯空格。

## 运行

需要 JDK 21。Windows 在项目目录中执行：

```powershell
.\mvnw.cmd spring-boot:run
```

启动后访问 `http://localhost:8080/hello?name=小明`。运行自动化测试：

```powershell
.\mvnw.cmd test
```

学习过程和已验证内容见 [学习记录](学习记录.md)。

Spring Boot 3.5 用于与后续 Spring AI 1.0 学习衔接；该版本系列已结束开源支持，不建议直接用于新生产项目。
