package com.itshaala.dao;

import com.itshaala.DBUtil.ConnectionUtil;
import com.itshaala.model.Product;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static com.itshaala.constants.MySQLConstants.*;

public class ProductDao {

    // Add Prouduct Method
    public void add(Product product) {
        Connection connection = ConnectionUtil.getConnection();

        try {
            String query = "insert into product(name, price) values(?, ?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, product.getName());

            ps.setInt(2, product.getPrice());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


    }

    // Update Product
    public void update(Product product) {
        Connection connection = ConnectionUtil.getConnection();
        try {
            String query = "update product set name=?, price=? where id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setString(1, product.getName());
            ps.setInt(2, product.getPrice());
            ps.setInt(3, product.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Product Updated");
    }

    // Delete
    public void delete(int id) {
        Connection connection = ConnectionUtil.getConnection();
        try {
            String query = "delete from product where id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println("Product deleted");
    }

    //getById
    public Product getById(int id) {
        Connection connection = ConnectionUtil.getConnection();
        Product product = new Product();

        try {
            String query = "select  * from product where id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1, id);
            ResultSet resultSet = ps.executeQuery();

            while (resultSet.next()) {
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setPrice(resultSet.getInt("price"));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return product;
    }

    // getAll
    public List<Product> getAll() {
        List<Product> productList = new ArrayList<>();
        Connection connection = ConnectionUtil.getConnection();

        try {
            String query = "Select * from product";
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet resultSet = ps.executeQuery();

            while (resultSet.next()){
                Product product = new Product();
                product.setId(resultSet.getInt("id"));
                product.setName(resultSet.getString("name"));
                product.setPrice(resultSet.getInt("price"));
                productList.add(product);
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        } finally {
            try {
                connection.close();
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        return productList;
    }
}
