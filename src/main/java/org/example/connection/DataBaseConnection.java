package org.example.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DataBaseConnection {
    private static Connection connection;
    public static Connection getConnection(){
        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "Ratnajashwanth@123";
        try{
            connection = DriverManager.getConnection(url,username,password);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return connection;
    }

    public static void closeConnection(){
        try {
            connection.close();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
