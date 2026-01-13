package com.wang.sql;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

public class SqlGenerator {

    /**
     * 从 resources/templates 目录读取模板文件
     */
    private String loadTemplate(DatabaseType dbType) throws IOException {
        String templateFile = String.format("templates/%s-add-column.sql", dbType.getValue());

        try (InputStream inputStream = getClass().getClassLoader().getResourceAsStream(templateFile);
             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {

            return reader.lines().collect(Collectors.joining("\n"));

        } catch (NullPointerException e) {
            throw new IOException("找不到模板文件: " + templateFile, e);
        }
    }

    /**
     * 替换模板中的占位符 #{0}, #{1}, #{2}, #{3}
     */
    private String replacePlaceholders(String template, String[] params) {
        if (params == null || params.length != 4) {
            throw new IllegalArgumentException("参数数组必须包含4个元素: [表名, 字段名, 字段类型, 注释]");
        }

        String result = template;
        for (int i = 0; i < params.length; i++) {
            String placeholder = "#{" + i + "}";
            String value = params[i] != null ? params[i] : "";

            // 转义单引号，防止SQL注入
            value = escapeSql(value);

            result = result.replace(placeholder, value);
        }

        return result;
    }

    /**
     * 转义SQL字符串中的特殊字符
     */
    private String escapeSql(String str) {
        if (str == null) return "";
        // 转义单引号
        return str.replace("'", "''");
    }

    /**
     * 生成SQL的主方法
     */
    public String generateSql(DatabaseType dbType, ColumnInfo columnInfo) throws IOException {
        // 1. 加载模板
        String template = loadTemplate(dbType);

        // 2. 获取参数数组
        String[] params = columnInfo.toParamsArray();

        // 3. 替换占位符
        return replacePlaceholders(template, params);
    }

    /**
     * 简化的生成方法
     */
    public String generateSql(DatabaseType dbType,
                              String tableName,
                              String columnName,
                              String columnType,
                              String comment) throws IOException {
        ColumnInfo columnInfo = new ColumnInfo(tableName, columnName, columnType, comment);
        return generateSql(dbType, columnInfo);
    }

    /**
     * 批量生成SQL（多个字段）
     */
    public String generateBatchSql(DatabaseType dbType, ColumnInfo... columnInfos) throws IOException {
        if (columnInfos == null || columnInfos.length == 0) {
            throw new IllegalArgumentException("至少需要一个字段信息");
        }

        StringBuilder sqlBuilder = new StringBuilder();
        for (ColumnInfo columnInfo : columnInfos) {
            String sql = generateSql(dbType, columnInfo);
            sqlBuilder.append(sql).append("\n\n");
        }

        return sqlBuilder.toString();
    }
}