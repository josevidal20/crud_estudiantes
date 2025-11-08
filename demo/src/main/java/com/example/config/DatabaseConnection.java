package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private DatabaseConnection() {
    }

    
    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DBConfig.getDriver());
        } catch (ClassNotFoundException e) {
            System.err.println(" Error");
            throw new SQLException("Driver no encontrado " + e.getMessage());
        }

        Connection connection = DriverManager.getConnection(
            DBConfig.getUrl(), 
            DBConfig.getUser(), 
            DBConfig.getPassword()
        );
        
        System.out.println(" Conexión exitosa");
        return connection;
    }

    
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println(" Error en la conexión" + e.getMessage());
            }
        }
    }
}