package com.wang.sql;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;

public class MyTest {

    public static void main(String[] args) {
        if (args.length < 5) {
            printUsage();
            return;
        }

        try {
            // String tableName = args[1];
            // String columnName = args[2];
            // String columnType = args[3];
            // String comment = args[4];
            System.out.println("请输入参数, 多个参数之间通过空格分隔: <表名> <字段名> <字段类型> <注释>");
            Scanner scanner = new Scanner(System.in);
            String params = scanner.nextLine();
            String[] param = params.split(" ");
            String tableName = param[0];
            String columnName = param[1];
            String columnType = param[2];
            String comment = param[3];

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

            writeSqlFiles(sql_mysql,sql_oracle);

        } catch (Exception e) {
            System.err.println("错误: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static void writeSqlFiles(String str1, String str2) {
        String basePath = "D:/";

        try {
            // 写入 MySQL SQL 文件
            writeToFile(basePath + "mysql.sql", str1);

            // 写入 Oracle SQL 文件
            writeToFile(basePath + "oracle.sql", str2);

            System.out.println("SQL文件已成功写入到D盘根目录");
        } catch (Exception e) {
            System.err.println("写入文件时发生错误: " + e.getMessage());
        }
    }

    private static void writeToFile(String filePath, String content) throws Exception {
        Files.write(Paths.get(filePath), content.getBytes(StandardCharsets.UTF_8));
    }


    private static void printUsage() {
        System.out.println("用法: java SqlGeneratorCli <数据库类型> <表名> <字段名> <字段类型> <注释>");
        System.out.println("示例:");
        System.out.println("  java SqlGeneratorCli mysql user age INT '用户年龄'");
        System.out.println("  java SqlGeneratorCli oracle employee salary NUMBER(10,2) '员工薪资'");
        System.out.println();
        System.out.println("支持的数据库类型: mysql, oracle");
    }
}