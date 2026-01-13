package com.wang.sql;

public class ColumnInfo {
    private String tableName;
    private String columnName;
    private String columnType;
    private String comment;

    public ColumnInfo() {}

    public ColumnInfo(String tableName, String columnName, String columnType, String comment) {
        this.tableName = tableName;
        this.columnName = columnName;
        this.columnType = columnType;
        this.comment = comment;
    }

    // Getters and Setters
    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }

    public String getColumnName() { return columnName; }
    public void setColumnName(String columnName) { this.columnName = columnName; }

    public String getColumnType() { return columnType; }
    public void setColumnType(String columnType) { this.columnType = columnType; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public String[] toParamsArray() {
        return new String[]{tableName, columnName, columnType, comment};
    }

    @Override
    public String toString() {
        return String.format("ColumnInfo{tableName='%s', columnName='%s', columnType='%s', comment='%s'}",
                tableName, columnName, columnType, comment);
    }
}