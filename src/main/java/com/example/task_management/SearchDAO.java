package com.example.task_management;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class SearchDAO {
    public static final String DB_URL = "jdbc:sqlite:tasks.db";

    private Connection connect() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    public void CreateTable(){
        String sql = """
                CREATE TABLE IF NOT EXISTS Tasks(
                id INTEGER PRIMARY KEY NOT NULL ,
                content TEXT NOT NULL,
                priority INTEGER,
                progress TEXT
                )""";

        try (Connection conn = connect();
             Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(sql);
            System.out.println("Tasksテーブルの作成が完了しました。");
        } catch (SQLException e) {
            System.err.println("テーブル作成エラー：" + e.getMessage());
        }
    }

    public void InsertColumn(String content, String priority, String progress){
        String checkSql = "SELECT COUNT(*) FROM Tasks "
                + "WHERE  = ?";
    }
}
