package com.wang.sql.service.impl;

import com.wang.sql.DatabaseType;
import com.wang.sql.SqlGenerator;
import com.wang.sql.dto.GeneratorDTO;
import com.wang.sql.service.SqlGeneratorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

@Slf4j
@Service
public class SqlGeneratorServiceImpl implements SqlGeneratorService {


    @Override
    public void generator(GeneratorDTO generatorDTO) {
        int templateId = generatorDTO.getTemplateId();
        String tableName = generatorDTO.getTableName();
        String columnName = generatorDTO.getColumnName();
        String columnType = generatorDTO.getColumnType();
        String comment = generatorDTO.getComment();
        try {
            DatabaseType mysql = DatabaseType.fromString("mysql");
            DatabaseType oracle = DatabaseType.fromString("oracle");
            SqlGenerator generator = new SqlGenerator();

            String sql_mysql = generator.generateSql(mysql, tableName, columnName, columnType, comment);
            String sql_oracle = generator.generateSql(oracle, tableName, columnName, columnType, comment);


            System.out.println("生成的SQL脚本:");
            System.out.println("==========================================");
            System.out.println(sql_mysql);
            System.out.println("==========================================");

            System.out.println("生成的SQL脚本:");
            System.out.println("==========================================");
            System.out.println(sql_oracle);
            System.out.println("==========================================");

        } catch (Exception e) {
            log.error("生成SQL脚本时发生错误: {}", e.getMessage());
        }
    }


}
