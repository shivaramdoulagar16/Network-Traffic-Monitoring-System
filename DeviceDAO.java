package com.ntms.dao;

import com.ntms.db.DBConnection;
import com.ntms.model.Device;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DeviceDAO {

    public List<Device> getAll() throws SQLException {
        List<Device> list = new ArrayList<>();
        String sql = "SELECT * FROM Device ORDER BY device_id";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) list.add(mapRow(rs));
        }
        return list;
    }

    public void insert(Device d) throws SQLException {
        String sql = "INSERT INTO Device (device_name, mac_address, ip_address) VALUES (?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, d.getDeviceName());
            ps.setString(2, d.getMacAddress());
            ps.setString(3, d.getIpAddress());
            ps.executeUpdate();
        }
    }

    public void update(Device d) throws SQLException {
        String sql = "UPDATE Device SET device_name=?, mac_address=?, ip_address=? WHERE device_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setString(1, d.getDeviceName());
            ps.setString(2, d.getMacAddress());
            ps.setString(3, d.getIpAddress());
            ps.setInt(4, d.getDeviceId());
            ps.executeUpdate();
        }
    }

    public void delete(int deviceId) throws SQLException {
        String sql = "DELETE FROM Device WHERE device_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, deviceId);
            ps.executeUpdate();
        }
    }

    private Device mapRow(ResultSet rs) throws SQLException {
        return new Device(
            rs.getInt("device_id"),
            rs.getString("device_name"),
            rs.getString("mac_address"),
            rs.getString("ip_address")
        );
    }
}
