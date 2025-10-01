# Magme Web 项目升级说明

## 项目概述

本项目已从老旧的技术栈升级到现代化的Spring Boot 3.5.6架构。

## 技术栈升级对比

### 升级前
- **框架**: Struts 2 + Spring 2.5 + iBatis 2
- **构建工具**: Maven
- **数据库**: MySQL + C3P0连接池
- **日志**: Log4j 1.x
- **视图**: FreeMarker + JSP
- **Java版本**: Java 8

### 升级后
- **框架**: Spring Boot 3.5.6 + Spring MVC + MyBatis 3
- **构建工具**: Maven
- **数据库**: MySQL 8.0 + HikariCP连接池
- **日志**: Logback
- **视图**: FreeMarker
- **Java版本**: Java 17

## 项目结构

```
src/
├── main/
│   ├── java/
│   │   └── cn/magme/
│   │       ├── MagmeWebApplication.java          # Spring Boot启动类
│   │       ├── common/                           # 公共类
│   │       │   ├── SystemProp.java              # 系统属性配置
│   │       │   ├── QQConfig.java                # QQ登录配置
│   │       │   ├── ThirdConfig.java             # 第三方登录配置
│   │       │   └── JsonResult.java              # JSON结果封装
│   │       ├── config/                          # 配置类
│   │       │   ├── WebConfig.java               # Web配置
│   │       │   ├── DatabaseConfig.java          # 数据库配置
│   │       │   ├── CacheConfig.java             # 缓存配置
│   │       │   └── SystemPropConfig.java        # 系统属性配置
│   │       ├── controller/                      # 控制器
│   │       │   ├── IndexController.java         # 首页控制器
│   │       │   └── UserController.java          # 用户控制器
│   │       ├── dao/                             # 数据访问层
│   │       │   └── AdminDao.java                # 管理员DAO
│   │       ├── service/                         # 服务层
│   │       │   ├── AdminService.java            # 管理员服务接口
│   │       │   └── impl/
│   │       │       └── AdminServiceImpl.java    # 管理员服务实现
│   │       ├── pojo/                            # 实体类
│   │       │   └── Admin.java                   # 管理员实体
│   │       ├── interceptor/                     # 拦截器
│   │       │   ├── AuthInterceptor.java         # 认证拦截器
│   │       │   └── ExceptionInterceptor.java    # 异常拦截器
│   │       └── exception/                       # 异常处理
│   │           ├── GlobalExceptionHandler.java  # 全局异常处理器
│   │           └── BusinessException.java       # 业务异常
│   └── resources/
│       ├── application.yml                      # 主配置文件
│       ├── application-dev.yml                  # 开发环境配置
│       ├── application-prod.yml                 # 生产环境配置
│       ├── logback-spring.xml                   # 日志配置
│       └── mapper/                              # MyBatis映射文件
│           └── AdminMapper.xml                  # 管理员映射文件
└── test/
    └── java/                                    # 测试代码
```

## 主要升级内容

### 1. 框架升级
- **Struts 2 → Spring MVC**: 使用`@Controller`和`@RequestMapping`注解
- **Spring 2.5 → Spring Boot 3.5.6**: 自动配置和启动器
- **iBatis 2 → MyBatis 3**: 现代化的ORM框架

### 2. 配置升级
- **XML配置 → 注解配置**: 使用`@Configuration`和`@Bean`注解
- **Properties → YAML**: 更易读的配置文件格式
- **Log4j → Logback**: 更强大的日志框架

### 3. 数据库升级
- **C3P0 → HikariCP**: 高性能连接池
- **MySQL 5.x → MySQL 8.0**: 最新数据库版本

### 4. 代码结构优化
- **Action → Controller**: 更清晰的MVC结构
- **XML配置 → 注解配置**: 减少配置文件
- **手动配置 → 自动配置**: Spring Boot自动配置

## 运行说明

### 环境要求
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### 启动步骤

1. **配置数据库**
   ```yaml
   spring:
     datasource:
       url: jdbc:mysql://localhost:3306/magmecn?useUnicode=true&characterEncoding=UTF8&zeroDateTimeBehavior=convertToNull&useSSL=false&serverTimezone=UTC
       username: your_username
       password: your_password
   ```

2. **运行应用**
   ```bash
   mvn spring-boot:run
   ```

3. **访问应用**
   - 开发环境: http://localhost:8080
   - 生产环境: 根据配置的端口访问

### 环境配置

- **开发环境**: `mvn spring-boot:run -Dspring.profiles.active=dev`
- **生产环境**: `mvn spring-boot:run -Dspring.profiles.active=prod`

## API接口

### 用户相关接口

- `POST /user/validateUserJson` - 用户验证
- `POST /user/registerJson` - 用户注册
- `POST /user/loginJson` - 用户登录
- `POST /user/logoutJson` - 用户登出
- `GET /user/visit` - 用户访问页面

### 首页相关接口

- `GET /` - 首页
- `GET /index` - 首页
- `GET /preview` - 预览页面
- `GET /publish` - 发布页面

## 配置说明

### 数据库配置
```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://localhost:3306/magmecn
    username: username
    password: password
    hikari:
      maximum-pool-size: 500
      minimum-idle: 5
```

### 缓存配置
```yaml
spring:
  cache:
    type: simple
    cache-names:
      - userCache
      - publicationCache
      - issueCache
```

### 日志配置
```yaml
logging:
  level:
    cn.magme: DEBUG
    org.springframework: INFO
  file:
    name: logs/magmecn-web.log
```

## 迁移指南

### 从Struts2 Action迁移到Spring MVC Controller

1. **类注解变更**
   ```java
   // 旧代码
   @Action(value = "index")
   public class IndexAction extends BaseAction {
   
   // 新代码
   @Controller
   @RequestMapping("/")
   public class IndexController {
   ```

2. **方法映射变更**
   ```java
   // 旧代码
   public String execute() {
       return SUCCESS;
   }
   
   // 新代码
   @GetMapping("/")
   public String index(Model model) {
       return "index";
   }
   ```

3. **JSON响应变更**
   ```java
   // 旧代码
   public String loginJson() {
       JsonResult result = new JsonResult();
       return "json";
   }
   
   // 新代码
   @PostMapping("/loginJson")
   @ResponseBody
   public JsonResult loginJson(@RequestParam String username) {
       return JsonResult.success("登录成功");
   }
   ```

## 注意事项

1. **Java版本**: 必须使用Java 17或更高版本
2. **数据库**: 确保MySQL版本为8.0或更高
3. **配置文件**: 使用YAML格式的配置文件
4. **依赖管理**: 使用Spring Boot的依赖管理
5. **日志配置**: 使用Logback替代Log4j

## 故障排除

### 常见问题

1. **启动失败**: 检查Java版本和数据库连接
2. **配置错误**: 检查application.yml文件格式
3. **依赖冲突**: 检查Maven依赖版本
4. **数据库连接**: 检查数据库配置和网络连接

### 日志查看

```bash
# 查看应用日志
tail -f logs/magmecn-web.log

# 查看错误日志
tail -f logs/magmecn-web-error.log
```

## 联系信息

如有问题，请联系开发团队。