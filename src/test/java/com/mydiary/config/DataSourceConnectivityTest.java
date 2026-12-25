package com.mydiary.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * 数据库连通性冒烟测试（走 dev 配置，需要本地 MySQL 在线且已执行 db/init.sql）
 * <p>注意：应用启动不会主动连数据库（HikariCP 懒加载），健康检查也不查库，
 * 因此用本测试真实验证 JDBC 连接是否可用</p>
 *
 * @author my-diary
 */
@SpringBootTest
class DataSourceConnectivityTest {

    @Autowired
    private DataSource dataSource;

    @Test
    void databaseShouldBeReachable() throws SQLException {
        try (Connection connection = dataSource.getConnection();
             PreparedStatement statement = connection.prepareStatement("SELECT 1")) {
            try (ResultSet resultSet = statement.executeQuery()) {
                assertTrue(resultSet.next());
                assertEquals(1, resultSet.getInt(1));
            }
        }
    }
}
