package org.example.dao;

import org.example.connection.DataBaseConnection;
import org.example.entity.Product;
import org.springframework.stereotype.Component;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

@Component

public class ProductDaoImpl implements ProductDao{
    @Override
    public void addProduct(Product p) {
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Insert into Product(name, cost, brand, category, rating, discountPercent) values(?,?,?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getCost());
            ps.setString(3, p.getBrand());
            ps.setString(4, p.getCategory());
            ps.setInt(5, p.getRating());
            ps.setInt(6, p.getDiscountPercent());
            int rowsAffected = ps.executeUpdate();
            System.out.println("Rows inserted: " + rowsAffected);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void updateProduct(Product p) {
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Update Product set name=?, cost=?, brand=?, category=?, rating=?, discountPercent=? where id=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setDouble(2, p.getCost());
            ps.setString(3, p.getBrand());
            ps.setString(4, p.getCategory());
            ps.setInt(5, p.getRating());
            ps.setInt(6, p.getDiscountPercent());
            ps.setInt(7, p.getId());
            int rowsAffected = ps.executeUpdate();
            System.out.println("Rows updated: " + rowsAffected);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void deleteProduct(int id) {
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Delete from Product where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            int rowsDeleted = ps.executeUpdate();
            System.out.println("Rows deleted: " + rowsDeleted);
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public Product findById(int id) {
        Product p = null;
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "Select * from Product where id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                p = mapToProduct(rs);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return p;
    }

    @Override
    public List<Product> getAllProducts() {
        List<Product> plist = new ArrayList<>();
        String sql = "Select * from Product";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Product> sortByCostAsc() {
        List<Product> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "select * from Product order by cost";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Product> sortByCostDesc() {
        List<Product> plist = new ArrayList<>();
        try(Connection con = DataBaseConnection.getConnection()){
            String sql = "select * from Product order by cost desc";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Product> filterByBrand(String brand) {
        List<Product> plist = new ArrayList<>();
        String sql = "Select * from Product where brand = ?";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, brand);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Product> filterByCategory(String category) {
        List<Product> plist = new ArrayList<>();
        String sql = "Select * from Product where category = ?";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Product> searchByNameContains(String keyword) {
        List<Product> plist = new ArrayList<>();
        String sql = "Select * from Product where name LIKE ?";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    @Override
    public List<Product> filterByMinMaxCost(int min, int max) {
        List<Product> plist = new ArrayList<>();
        String sql = "Select * from Product where cost BETWEEN ? AND ?";
        try(Connection con = DataBaseConnection.getConnection()){
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, min);
            ps.setInt(2, max);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Product p = mapToProduct(rs);
                plist.add(p);
            }
        }catch(SQLException e){
            throw new RuntimeException(e);
        }
        return plist;
    }

    private Product mapToProduct(ResultSet rs) throws SQLException{
        int id = rs.getInt("id");
        String name = rs.getString("name");
        double cost = rs.getDouble("cost");
        String brand = rs.getString("brand");
        String category = rs.getString("category");
        int rating = rs.getInt("rating");
        int discountPercent = rs.getInt("discountPercent");
        return new Product(id, name, cost, brand, category, rating, discountPercent);
    }
}
