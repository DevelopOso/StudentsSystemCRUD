package org.example.Connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionDB {
    public static Connection getConnection(){
        Connection connection = null;
        var dataBaseName = "estudiantes_db";
        var url = "jdbc:mysql://localhost:3306/" + dataBaseName;
        var user = "developoso";
        var password = "developoso";
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, user, password);
            System.out.println("Conexion exitosa");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
            return null;
        }
        return connection;
    }

    public static void main(String[] args) {
        var connection = ConnectionDB.getConnection();
        if (connection != null) {
            System.out.println("Conexion exitosa " + connection);
        } else {
            System.out.println("Error de conexion");
        }
    }
}
