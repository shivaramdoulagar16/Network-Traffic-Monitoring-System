package com.ntms.dao;

import com.ntms.db.DBConnection;
import com.ntms.model.ControlAction;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ControlActionDAO {

    public List<ControlAction> getAll() throws SQLException {
        List<ControlAction> list = new ArrayList<>();
        String sql = "SELECT ca.*, a.username, al.alert_type " +
                     "FROM Control_Action ca " +
                     "JOIN Admin  a  ON ca.admin_id = a.admin_id " +
                     "LEFT JOIN Alert al ON ca.alert_id = al.alert_id " +
                     "ORDER BY ca.action_time DESC";
        try (Statement st = DBConnection.getConnection().createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                ControlAction ca = mapRow(rs);
                ca.setAdminName(rs.getString("username"));
                ca.setAlertInfo(rs.getString("alert_type"));
                list.add(ca);
            }
        }
        return list;
    }

    public void insert(ControlAction ca) throws SQLException {
        String sql = "INSERT INTO Control_Action (admin_id, alert_id, action_type, remarks) VALUES (?,?,?,?)";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, ca.getAdminId());
            if (ca.getAlertId() > 0) ps.setInt(2, ca.getAlertId()); else ps.setNull(2, Types.INTEGER);
            ps.setString(3, ca.getActionType());
            ps.setString(4, ca.getRemarks());
            ps.executeUpdate();
        }
    }

    public void update(ControlAction ca) throws SQLException {
        String sql = "UPDATE Control_Action SET admin_id=?, alert_id=?, action_type=?, remarks=? WHERE control_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, ca.getAdminId());
            if (ca.getAlertId() > 0) ps.setInt(2, ca.getAlertId()); else ps.setNull(2, Types.INTEGER);
            ps.setString(3, ca.getActionType());
            ps.setString(4, ca.getRemarks());
            ps.setInt(5, ca.getControlId());
            ps.executeUpdate();
        }
    }

    public void delete(int controlId) throws SQLException {
        String sql = "DELETE FROM Control_Action WHERE control_id=?";
        try (PreparedStatement ps = DBConnection.getConnection().prepareStatement(sql)) {
            ps.setInt(1, controlId);
            ps.executeUpdate();
        }
    }

    private ControlAction mapRow(ResultSet rs) throws SQLException {
        ControlAction ca = new ControlAction();
        ca.setControlId(rs.getInt("control_id"));
        ca.setAdminId(rs.getInt("admin_id"));
        ca.setAlertId(rs.getInt("alert_id"));
        ca.setActionType(rs.getString("action_type"));
        ca.setActionTime(rs.getString("action_time"));
        ca.setRemarks(rs.getString("remarks"));
        return ca;
    }
}
