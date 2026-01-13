package com.wang.sql;

public enum DatabaseType {
    MYSQL("mysql"),
    ORACLE("oracle");

    private final String value;

    DatabaseType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static DatabaseType fromString(String type) {
        if (type == null) {
            throw new IllegalArgumentException("数据库类型不能为空");
        }
        for (DatabaseType dbType : values()) {
            if (dbType.name().equalsIgnoreCase(type) ||
                    dbType.getValue().equalsIgnoreCase(type)) {
                return dbType;
            }
        }
        throw new IllegalArgumentException("不支持的数据库类型: " + type);
    }
}