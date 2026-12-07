package com.mycompany.quanlycuahangdienthoai;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectSQL {

    private static final String URL =
            "jdbc:sqlserver://localhost:1433;"
            + "databaseName=QL_CuaHangDienThoai;"
            + "encrypt=true;"
            + "trustServerCertificate=true;"
            + "integratedSecurity=true;";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    public static void main(String[] args) {
        try (Connection conn = getConnection()) {
            System.out.println("KET NOI SQL SERVER THANH CONG!");
            System.out.println("DATABASE: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("KET NOI THAT BAI!");
            e.printStackTrace();
        }
    }
}