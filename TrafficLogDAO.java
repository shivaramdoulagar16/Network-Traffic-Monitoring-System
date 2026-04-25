package com.ntms.dao;

import com.ntms.db.DBConnection;
import com.ntms.model.TrafficLog;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrafficLogDAO {

    public List<TrafficLog> getAll() throws SQLException {
        List<TrafficLog> list = new ArrayList<>();
        String sql = "SELECT tl.*, d.device_name, a.username " +
                     "FROM Traffic_Log tl " +
                     "JOIN Device d ON tl.device_id = d.device_id " +
                     "JOIN Admin  a ON tl.admin_id  = a.admin_id " +
                     "ORDER BY tl.log_time DESC";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                TrafficLog t = mapRow(rs);
                t.setDeviceName(rs.getString("device_name"));
                t.setAdminName(rs.getString("username"));
                list.add(t);
            }
        }
        return list;
    }

    public void insert(TrafficLog t) throws SQLException {
        String sql = "INSERT INTO Traffic_Log (device_id, admin_id, data) VALUES (?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, t.getDeviceId());
            ps.setInt(2, t.getAdminId());
            ps.setString(3, t.getData());
            ps.executeUpdate();
        }
    }

    public void update(TrafficLog t) throws SQLException {
        String sql = "UPDATE Traffic_Log SET device_id=?, admin_id=?, data=? WHERE log_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, t.getDeviceId());
            ps.setInt(2, t.getAdminId());
            ps.setString(3, t.getData());
            ps.setInt(4, t.getLogId());
            ps.executeUpdate();
        }
    }

    public void delete(int logId) throws SQLException {
        String sql = "DELETE FROM Traffic_Log WHERE log_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, logId);
            ps.executeUpdate();
        }
    }

    private TrafficLog mapRow(ResultSet rs) throws SQLException {
        TrafficLog t = new TrafficLog();
        t.setLogId(rs.getInt("log_id"));
        t.setDeviceId(rs.getInt("device_id"));
        t.setAdminId(rs.getInt("admin_id"));
        t.setLogTime(rs.getString("log_time"));
        t.setData(rs.getString("data"));
        return t;
    }
}
