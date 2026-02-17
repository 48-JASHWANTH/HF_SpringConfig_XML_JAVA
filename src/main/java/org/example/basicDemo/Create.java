package org.example.basicDemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class Create {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String username = "root";
        String password = "Ratnajashwanth@123";
        Connection con = null;

        try{
            con = DriverManager.getConnection(url,username,password);
            String sql = "CREATE TABLE Person(id int primary key auto_increment, fname varchar(20), lname varchar(20))";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.execute();
            System.out.println("Table Created Successfully");
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}