package org.example.dao;

import org.example.connection.DataBaseConnection;
import org.example.entity.Person;
import org.springframework.stereotype.Component;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class PersonDaoImpl implements PersonDao{
    @Override
    public List<Person> findAll() {
        List<Person> plist = new ArrayList();
        String sql = "Select * from Person";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Person p = mapToPerson(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public Person findById(int id) {
        String sql = "Select * from Person where id = ?";
        Person p = null;
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                p = mapToPerson(rs);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return p;
    }

    @Override
    public void deleteById(int id) {
        String sql = "Delete from Person where id = (?)";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            int rowsDeleted = ps.executeUpdate();
            System.out.println("Rows deleted: "+rowsDeleted);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Person> findByFnameContaining(String s) {
        List<Person> plist = new ArrayList<>();
        String sql = "Select * from Person where fname like ?";
        try(Connection con = DataBaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%"+s+"%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Person p = mapToPerson(rs);
                plist.add(p);
            }
        }catch(SQLException e){
                throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public void addPerson(Person p) {
        String sql = "Insert into Person(fname,lname) values(?,?)";
        try(Connection con = DataBaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,p.getFname());
            ps.setString(2,p.getLname());
            int rowsAffected = ps.executeUpdate();
            System.out.println("Rows inserted "+rowsAffected);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Person> sortPersons() {
        List<Person> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Person order by fname";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Person p = mapToPerson(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public Boolean isExistsById(int id) {
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Person";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                return true;
            }
            return false;
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }


    private Person mapToPerson(ResultSet rs) throws SQLException{
        int id = rs.getInt("id");
        String fname = rs.getString("fname");
        String lname = rs.getString("lname");
        return new Person(id,fname,lname);
    }
}
