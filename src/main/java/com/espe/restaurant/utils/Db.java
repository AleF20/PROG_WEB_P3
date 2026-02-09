package com.espe.restaurant.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Db {
    private static final String URL = "jdbc:mysql://localhost:3306/restaurante_db?useSSL=false&serverTimezone=UTC";
    private static final String USER ="root";
    private static final String PASS ="";

    public Db() {
    }

    // Metodo estatico para
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL,USER,PASS);
    }
    public static void closeConnection(Connection conn){
        try {
            if (conn != null && !conn.isClosed()) {
                conn.close();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
