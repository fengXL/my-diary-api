# my-diary-api 运行镜像
# 构建前先在本地打包: mvn package -DskipTests
# 然后: docker compose up -d --build
# 说明: 本地 Docker Hub 直连不通，使用本地已有的 eclipse-temurin:21-jdk-jammy 基础镜像
#       若已配置 Docker Hub 镜像加速，可改回更小的 eclipse-temurin:21-jre
FROM eclipse-temurin:21-jdk-jammy

LABEL description="my-diary 日记应用后端服务"

ENV TZ=Asia/Shanghai

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
