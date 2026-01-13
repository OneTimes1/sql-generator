package com.wang.sql.dto;

import lombok.Data;

@Data
public class GeneratorDTO {
    private int templateId;
    private String tableName;
    private String columnName;
    private String columnType;
    private String comment;
}
