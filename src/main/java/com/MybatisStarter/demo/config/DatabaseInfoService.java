package com.MybatisStarter.demo.config;

import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * 数据库信息服务类
 * 用于启动时显示数据源连接信息
 *
 * @author WilliamsLi
 */
@Component
@Order(1) // 确保在 DatabaseInitializer 之前执行
public class DatabaseInfoService implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseInfoService.class);

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(String... args) throws Exception {
        logger.info("=== 数据源连接信息 ===");

        // 显示 master 数据源信息
        showDataSourceInfo("master", "student");

        // 显示 slave1 数据源信息
        showDataSourceInfo("slave1", "family");

        logger.info("========================");
    }

    private void showDataSourceInfo(String dsName, String tableName) {
        try {
            DynamicDataSourceContextHolder.push(dsName);
            try (Connection connection = dataSource.getConnection()) {
                DatabaseMetaData metaData = connection.getMetaData();
                logger.info("{} 数据源 - URL: {}", dsName, metaData.getURL());
                logger.info("{} 数据源 - 数据库: {} {}", dsName,
                    metaData.getDatabaseProductName(), metaData.getDatabaseProductVersion());
                logger.info("{} 数据源 - 用户: {}", dsName, metaData.getUserName());

                // 检查表状态
                checkTableStatus(connection, dsName, tableName);

            }
        } catch (Exception e) {
            logger.error("获取 {} 数据源信息失败", dsName, e);
        } finally {
            DynamicDataSourceContextHolder.clear();
        }
    }

    private void checkTableStatus(Connection connection, String dsName, String tableName) {
        try {
            // 检查表是否存在
            String checkTableSql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE TABLE_NAME = ?";
            try (PreparedStatement ps = connection.prepareStatement(checkTableSql)) {
                ps.setString(1, tableName.toUpperCase());
                ResultSet rs = ps.executeQuery();
                if (rs.next() && rs.getInt(1) > 0) {
                    // 表存在，检查数据条数
                    String countSql = "SELECT COUNT(*) FROM " + tableName;
                    try (PreparedStatement countPs = connection.prepareStatement(countSql)) {
                        ResultSet countRs = countPs.executeQuery();
                        if (countRs.next()) {
                            int count = countRs.getInt(1);
                            logger.info("{} 数据源 - 表 {} 状态: 已初始化，包含 {} 条数据", dsName, tableName, count);
                        }
                    }
                } else {
                    logger.info("{} 数据源 - 表 {} 状态: 未初始化", dsName, tableName);
                }
            }
        } catch (Exception e) {
            logger.info("{} 数据源 - 表 {} 状态: 未初始化 ({})", dsName, tableName, e.getMessage());
        }
    }
}

