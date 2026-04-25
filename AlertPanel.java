package com.ntms.ui;

import com.ntms.dao.*;
import com.ntms.model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AlertPanel extends JPanel {

    private final AlertDAO  dao    = new AlertDAO();
    private final DeviceDAO devDao = new DeviceDAO();
    private final AdminDAO  admDao = new AdminDAO();
    private final Admin currentAdmin;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Device", "Admin", "Alert Type", "Description", "Time"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    private JComboBox<Device> cbDevice;
    private JComboBox<Admin>  cbAdmin;
    private final JTextField  tfType  = new JTextField(14);
    private final JTextArea   taDesc  = new JTextArea(3, 28);

    public AlertPanel(Admin admin) {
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
        table.getSelectionModel().addListSelectionListener(e -> fillForm());
        add(new JScrollPane(table), BorderLayout.CENTER);

        JPanel south = new JPanel(new BorderLayout(6, 6));
        JPanel form  = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        form.setBorder(BorderFactory.createTitledBorder("Alert Details"));

        try {
            cbDevice = new JComboBox<>(devDao.getAll().toArray(new Device[0]));
            cbAdmin  = new JComboBox<>(admDao.getAll().toArray(new Admin[0]));
        } catch (Exception ex) { cbDevice = new JComboBox<>(); cbAdmin = new JComboBox<>(); }

        taDesc.setLineWrap(true); taDesc.setBorder(BorderFactory.createLineBorder(Color.GRAY));
        form.add(new JLabel("Device:"));     form.add(cbDevice);
        form.add(new JLabel("Admin:"));      form.add(cbAdmin);
        form.add(new JLabel("Alert Type:")); form.add(tfType);
        form.add(new JLabel("Description:")); form.add(new JScrollPane(taDesc));
        south.add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnAdd    = btn("Add",    new Color(39, 174, 96));
        JButton btnUpdate = btn("Update", new Color(41, 128, 185));
        JButton btnDelete = btn("Delete", new Color(192, 57, 43));
        JButton btnClear  = btn("Clear",  new Color(100, 100, 100));
        btns.add(btnAdd); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnClear);
        south.add(btns, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addAlert());
        btnUpdate.addActionListener(e -> updateAlert());
        btnDelete.addActionListener(e -> deleteAlert());
        btnClear.addActionListener(e -> clearForm());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            for (Alert a : dao.getAll()) {
                tableModel.addRow(new Object[]{a.getAlertId(), a.getDeviceName(), a.getAdminName(),
                        a.getAlertType(), a.getDescription(), a.getAlertTime()});
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        tfType.setText((String) tableModel.getValueAt(row, 3));
        taDesc.setText((String) tableModel.getValueAt(row, 4));
    }

    private void addAlert() {
        try {
            Device d = (Device) cbDevice.getSelectedItem();
            Admin  a = (Admin)  cbAdmin.getSelectedItem();
            if (d == null || a == null) return;
            Alert al = new Alert();
            al.setDeviceId(d.getDeviceId()); al.setAdminId(a.getAdminId());
            al.setAlertType(tfType.getText().trim()); al.setDescription(taDesc.getText().trim());
            dao.insert(al); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void updateAlert() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        try {
            Device d = (Device) cbDevice.getSelectedItem();
            Admin  a = (Admin)  cbAdmin.getSelectedItem();
            Alert al = new Alert();
            al.setAlertId((int) tableModel.getValueAt(row, 0));
            al.setDeviceId(d.getDeviceId()); al.setAdminId(a.getAdminId());
            al.setAlertType(tfType.getText().trim()); al.setDescription(taDesc.getText().trim());
            dao.update(al); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void deleteAlert() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this alert?") == JOptionPane.YES_OPTION) {
            try { dao.delete((int) tableModel.getValueAt(row, 0)); loadData(); clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        }
    }

    private void clearForm() { tfType.setText(""); taDesc.setText(""); table.clearSelection(); }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 12));
        return b;
    }
}
