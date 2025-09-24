package com.MybatisStarter.demo.config;

import com.baomidou.dynamic.datasource.toolkit.DynamicDataSourceContextHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.annotation.Order;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ScriptUtils;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * 数据库初始化配置类
 * 用于在应用启动时初始化多个数据源的表结构和数据
 *
 * @author WilliamsLi
 */
@Component
@Order(2)
public class DatabaseInitializer implements ApplicationRunner {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseInitializer.class);

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        logger.info("开始检查数据库初始化状态...");

        try {
            // 检查并初始化 master 数据源
            initializeDataSourceIfNeeded("master", "student", "schema-master.sql", "data-master.sql");

            // 检查并初始化 slave1 数据源
            initializeDataSourceIfNeeded("slave1", "family", "schema-slave1.sql", "data-slave1.sql");

            logger.info("数据库初始化检查完成！");
        } catch (Exception e) {
            logger.error("数据库初始化过程中发生错误", e);
            throw e;
        }
    }

    /**
     * 检查并初始化指定数据源
     *
     * @param dsName     数据源名称
     * @param tableName  表名
     * @param schemaFile 表结构脚本文件
     * @param dataFile   数据初始化脚本文件
     */
    private void initializeDataSourceIfNeeded(String dsName, String tableName, String schemaFile, String dataFile) {
        logger.info("开始检查 {} 数据源初始化状态...", dsName);

        try {
            // 设置当前数据源上下文
            DynamicDataSourceContextHolder.push(dsName);

            try (Connection connection = dataSource.getConnection()) {
                logger.info("连接到 {} 数据源: {}", dsName, connection.getMetaData().getURL());

                // 检查表是否存在且有数据
                if (isTableExistsAndHasData(connection, tableName)) {
                    logger.info("{} 数据源的表 {} 已存在且包含数据，跳过初始化", dsName, tableName);
                    return;
                }

                logger.info("正在初始化 {} 数据源...", dsName);

                // 执行 schema 创建
                if (resourceExists(schemaFile)) {
                    ScriptUtils.executeSqlScript(connection, new ClassPathResource(schemaFile));
                    logger.info("成功执行 {} 数据源的表结构脚本: {}", dsName, schemaFile);
                } else {
                    logger.warn("表结构脚本文件不存在: {}", schemaFile);
                }

                // 执行数据初始化
                if (resourceExists(dataFile)) {
                    ScriptUtils.executeSqlScript(connection, new ClassPathResource(dataFile));
                    logger.info("成功执行 {} 数据源的数据初始化脚本: {}", dsName, dataFile);
                } else {
                    logger.warn("数据初始化脚本文件不存在: {}", dataFile);
                }

                logger.info("{} 数据源初始化完成", dsName);

            } catch (Exception e) {
                logger.error("初始化 {} 数据源时发生错误: {}", dsName, e.getMessage(), e);
                throw new RuntimeException("初始化 " + dsName + " 数据源失败", e);
            }
        } finally {
            // 清理数据源上下文
            DynamicDataSourceContextHolder.clear();
        }
    }

    /**
     * 检查表是否存在且包含数据
     *
     * @param connection 数据库连接
     * @param tableName  表名
     * @return 如果表存在且包含数据返回true，否则返回false
     */
    private boolean isTableExistsAndHasData(Connection connection, String tableName) {
        try {
            // 检查表是否存在
            String checkTableSql = "SELECT COUNT(*) FROM INFORMATION_SCHEMA.TABLES WHERE UPPER(TABLE_NAME) = UPPER(?)";
            try (PreparedStatement ps = connection.prepareStatement(checkTableSql)) {
                ps.setString(1, tableName);
                try (ResultSet rs = ps.executeQuery()) {
                    if (rs.next() && rs.getInt(1) > 0) {
                        // 表存在，检查是否有数据
                        String countSql = "SELECT COUNT(*) FROM " + tableName;
                        try (PreparedStatement countPs = connection.prepareStatement(countSql);
                             ResultSet countRs = countPs.executeQuery()) {
                            if (countRs.next()) {
                                int count = countRs.getInt(1);
                                logger.info("表 {} 存在，包含 {} 条数据", tableName, count);
                                return count > 0;
                            }
                        }
                    }
                }
            }
        } catch (SQLException e) {
            logger.debug("检查表 {} 时发生异常，可能表不存在: {}", tableName, e.getMessage());
            return false;
        }
        return false;
    }

    /**
     * 检查资源文件是否存在
     *
     * @param resourcePath 资源文件路径
     * @return 如果文件存在返回true，否则返回false
     */
    private boolean resourceExists(String resourcePath) {
        try {
            ClassPathResource resource = new ClassPathResource(resourcePath);
            return resource.exists() && resource.isReadable();
        } catch (Exception e) {
            logger.debug("检查资源文件 {} 时发生异常: {}", resourcePath, e.getMessage());
            return false;
        }
    }
}
