# my-diary-api

my-diary 日记应用后端服务。前端项目位于 `D:\MyStudy\vue-new\my-diary`（Vue 3 + Element Plus）。

## 技术栈

| 组件 | 版本 | 说明 |
| --- | --- | --- |
| JDK | 21 | |
| Spring Boot | 3.5.x | Web / Validation |
| MyBatis | spring-boot-starter 3.0.x | ORM，XML 写在 `resources/mapper` 下 |
| PageHelper | 2.1.x | 物理分页插件 |
| MySQL | 8.0 | 直连本地或服务器的 MySQL（不用 docker-compose 编排） |
| springdoc-openapi | 2.8.x | OpenAPI 文档，可导入 Apifox |
| Docker | 可选 | 应用本身可容器化部署到服务器 |

## 目录结构

```
my-diary-api
├── db/
│   └── init.sql              # 数据库初始化脚本（手动执行一次即可）
├── src/main/java/com/mydiary
│   ├── MyDiaryApplication.java   # 启动类
│   ├── common
│   │   ├── constant/AppConst.java   # 全局常量（静态内部类按业务分组）
│   │   ├── exception/               # 业务异常 + 全局异常处理器
│   │   └── result/                  # Result 统一响应 + ResultCode 响应码
│   ├── config/               # 配置类（MyBatis 扫描、跨域、OpenAPI）
│   ├── controller/           # 控制层（接口统一前缀 /api）
│   ├── service/              # 业务层接口 + impl 实现
│   ├── mapper/               # MyBatis Mapper 接口
│   ├── entity/               # 数据库实体类
│   ├── dto/                  # 请求参数对象
│   └── vo/                   # 返回视图对象
├── src/main/resources
│   ├── application.yml       # 公共配置（MyBatis、分页插件）
│   ├── application-dev.yml   # 开发环境（连本地 MySQL）★ 修改连接信息在这里
│   ├── application-prod.yml  # 生产环境（连服务器 MySQL）★ 部署前修改
│   └── mapper/               # Mapper XML 文件
└── Dockerfile                # 应用镜像（可选，用于部署）
```

## 统一响应格式

```json
{
  "code": 0,
  "message": "成功",
  "data": {}
}
```

`code = 0` 表示成功；业务代码中抛出 `BusinessException` 即可由全局异常处理器自动包装。

## 快速开始

1. **初始化数据库**（本地或服务器的 MySQL 8 中执行一次）：

   ```bash
   mysql -uroot -p < db/init.sql
   ```
   脚本会创建 `my_diary` 数据库（utf8mb4），业务表 DDL 后续统一加在这个文件里。

2. **修改连接信息**：打开 `src/main/resources/application-dev.yml`，把数据源的地址、账号、密码改成你的本地 MySQL（占位默认值：`localhost:3306`，`root` / `123456`）。

3. **启动应用**：

   ```bash
   # IDE 中直接运行 MyDiaryApplication，或：
   mvn spring-boot:run
   ```

启动成功后：

- 健康检查：http://localhost:8080/api/health
- 接口文档 Swagger UI：http://localhost:8080/swagger-ui.html
- OpenAPI JSON（导入 Apifox 用）：http://localhost:8080/v3/api-docs

开发环境默认已开启 MyBatis SQL 日志（`com.mydiary.mapper` 为 debug 级别）。

## 部署（Docker 可选）

应用本身可打成镜像部署到服务器，MySQL 直连服务器上已安装的 MySQL：

```bash
# 1. 打包并构建镜像
mvn package -DskipTests
docker build -t my-diary-api .

# 2. 运行（环境变量覆盖 prod 配置中的连接信息）
docker run -d --name my-diary-api -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=prod \
  -e MYSQL_HOST=<服务器MySQL地址> \
  -e MYSQL_USERNAME=<账号> \
  -e MYSQL_PASSWORD=<密码> \
  my-diary-api
```

连接信息支持环境变量覆盖：`MYSQL_HOST` / `MYSQL_PORT` / `MYSQL_DATABASE` / `MYSQL_USERNAME` / `MYSQL_PASSWORD`，也可以直接改 `application-prod.yml`。

## 约定

1. 所有接口路径以 `/api` 为前缀（常量见 `AppConst.Web.API_PREFIX`）
2. 禁止魔法值，常量统一放 `AppConst`（按静态内部类分组）或配置文件
3. 业务失败直接 `throw new BusinessException(...)`，不要在 Controller 里手工拼错误 Result
4. 参数校验使用 `jakarta.validation` 注解（`@NotNull`、`@NotBlank` 等），校验失败自动返回 400
