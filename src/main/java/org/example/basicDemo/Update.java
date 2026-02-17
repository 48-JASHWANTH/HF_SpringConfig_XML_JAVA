package org.example.basicDemo;

import org.example.connection.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Update {
    public static void main(String[] args){
        Connection con = DataBaseConnection.getConnection();
        String sql = "update Person set fname = (?) where fname = (?)";
        Scanner sc = new Scanner(System.in);
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            System.out.print("Enter fname that need to be changed:");
            ps.setString(2,sc.next());
            System.out.print("Enter fname that to be changed to:");
            ps.setString(1,sc.next());
            int rowsEffected = ps.executeUpdate();
            System.out.println("Rows updated: "+rowsEffected);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
