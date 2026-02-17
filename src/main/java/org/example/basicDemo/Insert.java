package org.example.basicDemo;

import org.example.connection.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Insert {
    public static void main(String[] args){
        Connection con = DataBaseConnection.getConnection();
        String sql = "insert into Person(fname,lname) values (?,?)";
        Scanner sc = new Scanner(System.in);
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            System.out.print("Enter fname:");
            ps.setString(1,sc.next());
            System.out.print("Enter fname:");
            ps.setString(2,sc.next());
            int rowsEffected = ps.executeUpdate();
            System.out.println("Rows inserted: "+rowsEffected);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
