package com.ntms.ui;

import com.ntms.dao.*;
import com.ntms.model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TrafficLogPanel extends JPanel {

    private final TrafficLogDAO dao    = new TrafficLogDAO();
    private final DeviceDAO     devDao = new DeviceDAO();
    private final AdminDAO      admDao = new AdminDAO();
    private final Admin currentAdmin;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Device", "Admin", "Log Time", "Data"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    private JComboBox<Device> cbDevice;
    private JComboBox<Admin>  cbAdmin;
    private final JTextArea   taData = new JTextArea(3, 30);

    public TrafficLogPanel(Admin admin) {
        this.currentAdmin = admin;
        setLayout(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(12, 12, 12, 12));
        buildUI();
        loadData();
    }

    private void buildUI() {
        table.setRowHeight(26);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ── Form ─────────────────────────────────────────────
        JPanel south = new JPanel(new BorderLayout(6, 6));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        form.setBorder(BorderFactory.createTitledBorder("Traffic Log Entry"));

        try {
            List<Device> devices = devDao.getAll();
            List<Admin>  admins  = admDao.getAll();
            cbDevice = new JComboBox<>(devices.toArray(new Device[0]));
            cbAdmin  = new JComboBox<>(admins.toArray(new Admin[0]));
        } catch (Exception ex) {
            cbDevice = new JComboBox<>(); cbAdmin = new JComboBox<>();
        }

        taData.setLineWrap(true); taData.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        form.add(new JLabel("Device:")); form.add(cbDevice);
        form.add(new JLabel("Admin:"));  form.add(cbAdmin);
        form.add(new JLabel("Data:"));   form.add(new JScrollPane(taData));
        south.add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnAdd    = btn("Add",    new Color(39, 174, 96));
        JButton btnUpdate = btn("Update", new Color(41, 128, 185));
        JButton btnDelete = btn("Delete", new Color(192, 57, 43));
        JButton btnClear  = btn("Clear",  new Color(100, 100, 100));
        btns.add(btnAdd); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnClear);
        south.add(btns, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addLog());
        btnUpdate.addActionListener(e -> updateLog());
        btnDelete.addActionListener(e -> deleteLog());
        btnClear.addActionListener(e -> clearForm());
        table.getSelectionModel().addListSelectionListener(e -> fillForm());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            for (TrafficLog t : dao.getAll()) {
                tableModel.addRow(new Object[]{t.getLogId(), t.getDeviceName(), t.getAdminName(), t.getLogTime(), t.getData()});
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        taData.setText((String) tableModel.getValueAt(row, 4));
    }

    private void addLog() {
        try {
            Device d = (Device) cbDevice.getSelectedItem();
            Admin  a = (Admin)  cbAdmin.getSelectedItem();
            if (d == null || a == null) return;
            TrafficLog t = new TrafficLog(0, d.getDeviceId(), a.getAdminId(), null, taData.getText().trim());
            dao.insert(t); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void updateLog() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        try {
            Device d = (Device) cbDevice.getSelectedItem();
            Admin  a = (Admin)  cbAdmin.getSelectedItem();
            TrafficLog t = new TrafficLog((int) tableModel.getValueAt(row, 0),
                    d.getDeviceId(), a.getAdminId(), null, taData.getText().trim());
            dao.update(t); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void deleteLog() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this log?") == JOptionPane.YES_OPTION) {
            try { dao.delete((int) tableModel.getValueAt(row, 0)); loadData(); clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        }
    }

    private void clearForm() { taData.setText(""); table.clearSelection(); }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 12));
        return b;
    }
}
