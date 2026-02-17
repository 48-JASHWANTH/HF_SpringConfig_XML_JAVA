package org.example.dao;

import org.example.connection.DataBaseConnection;
import org.example.entity.Person;
import org.example.entity.Phone;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component
public class PhoneDaoImpl implements PhoneDao{
    @Override
    public void addPhone(Phone ph) {
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Insert into Phone(name, brand, cost, camPix, purchaseDate) values(?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1,ph.getName());
            ps.setString(2,ph.getBrand());
            ps.setDouble(3,ph.getCost());
            ps.setInt(4,ph.getCamPix());
            ps.setDate(5,ph.getPurchaseDate());
            int rowsEffected = ps.executeUpdate();
            System.out.println("Rows inserted "+rowsEffected);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void removePhone(int id) {
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Delete from Phone where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            int rowsDeleted = ps.executeUpdate();
            System.out.println("Rows deleted: "+rowsDeleted);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Phone> displayPhones() {
        List<Phone> plist = new ArrayList();
        String sql = "Select * from Phone";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public Phone findByPhoneId(int id) {
        Phone p = null;
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Select * from Phone where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                p = mapToPhone(rs);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return p;
    }

    @Override
    public List<Phone> sortByPrice() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by cost";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> sortByPriceDesc() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by cost desc";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> sortByBrand() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by brand";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> sortByBrandDesc() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by brand desc";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> sortByName() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by name";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> sortByNameDesc() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by name desc";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> sortByPurchaseDate() {
        List<Phone> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()) {
            String sql = "select * from Phone order by purchaseDate";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> filterByBrand(String brand) {
        List<Phone> plist = new ArrayList<>();
        String sql = "Select * from Phone where brand = ?";
        try(Connection con = DataBaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, brand);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Phone> filterByName(String name) {

        List<Phone> plist = new ArrayList<>();
        String sql = "Select * from Phone where brand = ?";
        try(Connection con = DataBaseConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Phone p = mapToPhone(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    private Phone mapToPhone(ResultSet rs) throws SQLException{
        int id = rs.getInt("id");
        String name = rs.getString("name");
        String brand = rs.getString("brand");
        int cost = rs.getInt("cost");
        int camPix = rs.getInt("camPix");
        Date purchaseDate = rs.getDate("purchaseDate");
        return new Phone(id,name,brand,cost,camPix,purchaseDate);
    }

}
