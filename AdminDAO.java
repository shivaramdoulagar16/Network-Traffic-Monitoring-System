package com.ntms.dao;

import com.ntms.db.DBConnection;
import com.ntms.model.Admin;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAO {

    public Admin login(String username, String password) throws SQLException {
        String sql = "SELECT * FROM Admin WHERE username=? AND password=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapRow(rs);
            }
        }
        return null;
    }

    public List<Admin> getAll() throws SQLException {
        List<Admin> list = new ArrayList<>();
        String sql = "SELECT * FROM Admin ORDER BY admin_id";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public void insert(Admin a) throws SQLException {
        String sql = "INSERT INTO Admin (username, password, email) VALUES (?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, a.getUsername());
            ps.setString(2, a.getPassword());
            ps.setString(3, a.getEmail());
            ps.executeUpdate();
        }
    }

    public void update(Admin a) throws SQLException {
        String sql = "UPDATE Admin SET username=?, password=?, email=? WHERE admin_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, a.getUsername());
            ps.setString(2, a.getPassword());
            ps.setString(3, a.getEmail());
            ps.setInt(4, a.getAdminId());
            ps.executeUpdate();
        }
    }

    public void delete(int adminId) throws SQLException {
        String sql = "DELETE FROM Admin WHERE admin_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, adminId);
            ps.executeUpdate();
        }
    }

    private Admin mapRow(ResultSet rs) throws SQLException {
        return new Admin(
            rs.getInt("admin_id"),
            rs.getString("username"),
            rs.getString("password"),
            rs.getString("email")
        );
    }
}
