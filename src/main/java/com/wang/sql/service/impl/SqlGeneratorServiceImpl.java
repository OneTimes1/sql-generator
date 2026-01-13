package com.wang.sql.service.impl;

import com.wang.sql.DatabaseType;
import com.wang.sql.SqlGenerator;
import com.wang.sql.dto.GeneratorDTO;
import com.wang.sql.service.SqlGeneratorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

@Slf4j
@Service
public class SqlGeneratorServiceImpl implements SqlGeneratorService {

    @Override
    public byte[] generator(GeneratorDTO generatorDTO) {
        int templateId = generatorDTO.getTemplateId();
        String tableName = generatorDTO.getTableName();
        String columnName = generatorDTO.getColumnName();
        String columnType = generatorDTO.getColumnType();
        String comment = generatorDTO.getComment();

        try (ByteArrayOutputStream baos = new ByteArrayOutputStream();
             ZipOutputStream zos = new ZipOutputStream(baos)) {

            DatabaseType mysql = DatabaseType.fromString("mysql");
            DatabaseType oracle = DatabaseType.fromString("oracle");
            SqlGenerator generator = new SqlGenerator();

            String sql_mysql = generator.generateSql(mysql, tableName, columnName, columnType, comment);
            String sql_oracle = generator.generateSql(oracle, tableName, columnName, columnType, comment);

            // 添加MySQL SQL文件到ZIP
            zos.putNextEntry(new ZipEntry("mysql_" + tableName + ".sql"));
            zos.write(sql_mysql.getBytes(StandardCharsets.UTF_8));
            zos.closeEntry();

            // 添加Oracle SQL文件到ZIP
            zos.putNextEntry(new ZipEntry("oracle_" + tableName + ".sql"));
            zos.write(sql_oracle.getBytes(StandardCharsets.UTF_8));
            zos.closeEntry();

            zos.finish();
            return baos.toByteArray();

        } catch (Exception e) {
            log.error("生成SQL脚本时发生错误: {}", e.getMessage());
            throw new RuntimeException("生成SQL脚本失败", e);
        }
    }
}
