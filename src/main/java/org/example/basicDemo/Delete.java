package org.example.basicDemo;

import org.example.connection.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class Delete {
    public static void main(String[] args){
        Connection con = DataBaseConnection.getConnection();
        String sql = "delete from Person where fname = (?)";
        Scanner sc = new Scanner(System.in);
        try{
            PreparedStatement ps = con.prepareStatement(sql);
            System.out.print("Enter fname that need to be deleted:");
            ps.setString(1,sc.next());
            int rowsDeleted = ps.executeUpdate();
            System.out.println("Rows deleted: "+rowsDeleted);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
