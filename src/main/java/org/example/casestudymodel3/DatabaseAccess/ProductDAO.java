package org.example.casestudymodel3.DatabaseAccess;

import org.example.casestudymodel3.model.Product;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDAO {
    private Connection conn;

    public ProductDAO(Connection conn) {
        this.conn = conn;
    }

    // lấy tất cả sản phẩm đang hoạt động trong cơ sở dữ liệu
    public List<Product> getAllActiveProducts() throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE is_active = TRUE";
        Statement st = conn.createStatement();
        ResultSet rs = st.executeQuery(sql);
        while (rs.next()) {
            list.add(mapRowToProduct(rs));
        }
        return list;
    }

    // lấy tất cả sản phẩm trong cơ sở dữ liệu
    public Product getProductById(int id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id = ?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            return mapRowToProduct(rs);
        }
        return null;
    }

    // thêm sản phẩm vào cơ sở dữ liệu
    public void addProduct(Product p) throws SQLException {
        String sql = "INSERT INTO products (name, price, image, description, category_id, is_active) VALUES (?, ?, ?, ?, ?, ?)";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setString(3, p.getImage());
        ps.setString(4, p.getDescription());
        ps.setInt(5, p.getCategoryId());
        ps.setBoolean(6, p.isActive());
        ps.executeUpdate();
    }

    // cập nhật sản phẩm trong cơ sở dữ liệu
    public void updateProduct(Product p) throws SQLException {
        String sql = "UPDATE products SET name=?, price=?, image=?, description=?, category_id=?, is_active=? WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setDouble(2, p.getPrice());
        ps.setString(3, p.getImage());
        ps.setString(4, p.getDescription());
        ps.setInt(5, p.getCategoryId());
        ps.setBoolean(6, p.isActive());
        ps.setInt(7, p.getId());
        ps.executeUpdate();
    }

    // xóa sản phẩm khỏi cơ sở dữ liệu
    public void deleteProduct(int id) throws SQLException {
        String sql = "UPDATE products SET is_active = FALSE WHERE id=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, id);
        ps.executeUpdate();
    }


    public Product mapRowToProduct(ResultSet rs) throws SQLException {
        Product product = new Product();

        product.setId(rs.getInt("id"));
        product.setName(rs.getString("name"));
        product.setPrice(rs.getDouble("price"));
        product.setDescription(rs.getString("description"));
        product.setImage(rs.getString("image"));
        product.setCategoryId(rs.getInt("category_id"));
        product.setActive(rs.getBoolean("is_active"));

        return product;
    }

}
