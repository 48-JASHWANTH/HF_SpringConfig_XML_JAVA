package org.example.basicDemo;

import org.example.connection.DataBaseConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Select {
    public static void main(String[] args){
        try(Connection con = DataBaseConnection.getConnection();){
            String sql = "select * from Person";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
//                int id1 = rs.getInt(1);
//                String fname1 = rs.getString(2);
//                String lname1 = rs.getString(3);
//                System.out.println("Id: "+id1+" , Name: "+fname1+" "+lname1);

                int id = rs.getInt("id");
                String fname = rs.getString("fname");
                String lname = rs.getString("lname");
                System.out.println("Id: "+id+" , Name: "+fname+" "+lname);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }
}
