package com.ntms.dao;

import com.ntms.db.DBConnection;
import com.ntms.model.Alert;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlertDAO {

    public List<Alert> getAll() throws SQLException {
        List<Alert> list = new ArrayList<>();
        String sql = "SELECT al.*, d.device_name, a.username " +
                     "FROM Alert al " +
                     "JOIN Device d ON al.device_id = d.device_id " +
                     "JOIN Admin  a ON al.admin_id  = a.admin_id " +
                     "ORDER BY al.alert_time DESC";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Alert alert = mapRow(rs);
                alert.setDeviceName(rs.getString("device_name"));
                alert.setAdminName(rs.getString("username"));
                list.add(alert);
            }
        }
        return list;
    }

    public void insert(Alert a) throws SQLException {
        String sql = "INSERT INTO Alert (device_id, admin_id, alert_type, description) VALUES (?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, a.getDeviceId());
            ps.setInt(2, a.getAdminId());
            ps.setString(3, a.getAlertType());
            ps.setString(4, a.getDescription());
            ps.executeUpdate();
        }
    }

    public void update(Alert a) throws SQLException {
        String sql = "UPDATE Alert SET device_id=?, admin_id=?, alert_type=?, description=? WHERE alert_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, a.getDeviceId());
            ps.setInt(2, a.getAdminId());
            ps.setString(3, a.getAlertType());
            ps.setString(4, a.getDescription());
            ps.setInt(5, a.getAlertId());
            ps.executeUpdate();
        }
    }

    public void delete(int alertId) throws SQLException {
        String sql = "DELETE FROM Alert WHERE alert_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, alertId);
            ps.executeUpdate();
        }
    }

    private Alert mapRow(ResultSet rs) throws SQLException {
        Alert a = new Alert();
        a.setAlertId(rs.getInt("alert_id"));
        a.setDeviceId(rs.getInt("device_id"));
        a.setAdminId(rs.getInt("admin_id"));
        a.setAlertType(rs.getString("alert_type"));
        a.setDescription(rs.getString("description"));
        a.setAlertTime(rs.getString("alert_time"));
        return a;
    }
}
