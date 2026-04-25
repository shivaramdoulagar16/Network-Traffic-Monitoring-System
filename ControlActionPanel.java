package com.ntms.ui;

import com.ntms.dao.*;
import com.ntms.model.*;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ControlActionPanel extends JPanel {

    private final ControlActionDAO dao    = new ControlActionDAO();
    private final AdminDAO         admDao = new AdminDAO();
    private final AlertDAO         altDao = new AlertDAO();
    private final Admin currentAdmin;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Admin", "Alert", "Action Type", "Action Time", "Remarks"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    private JComboBox<Admin>  cbAdmin;
    private JComboBox<String> cbAlert;
    private List<Alert>       alertList;
    private final JTextField  tfType    = new JTextField(14);
    private final JTextArea   taRemarks = new JTextArea(3, 28);

    public ControlActionPanel(Admin admin) {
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
        form.setBorder(BorderFactory.createTitledBorder("Control Action Details"));

        try {
            cbAdmin = new JComboBox<>(admDao.getAll().toArray(new Admin[0]));
            alertList = altDao.getAll();
            String[] alertItems = new String[alertList.size() + 1];
            alertItems[0] = "(none)";
            for (int i = 0; i < alertList.size(); i++) {
                alertItems[i + 1] = alertList.get(i).getAlertId() + " - " + alertList.get(i).getAlertType();
            }
            cbAlert = new JComboBox<>(alertItems);
        } catch (Exception ex) {
            cbAdmin = new JComboBox<>();
            cbAlert = new JComboBox<>();
        }

        taRemarks.setLineWrap(true);
        taRemarks.setBorder(BorderFactory.createLineBorder(Color.GRAY));

        form.add(new JLabel("Admin:"));        form.add(cbAdmin);
        form.add(new JLabel("Linked Alert:")); form.add(cbAlert);
        form.add(new JLabel("Action Type:"));  form.add(tfType);
        form.add(new JLabel("Remarks:"));      form.add(new JScrollPane(taRemarks));
        south.add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnAdd    = btn("Add",    new Color(39, 174, 96));
        JButton btnUpdate = btn("Update", new Color(41, 128, 185));
        JButton btnDelete = btn("Delete", new Color(192, 57, 43));
        JButton btnClear  = btn("Clear",  new Color(100, 100, 100));
        btns.add(btnAdd); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnClear);
        south.add(btns, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addAction());
        btnUpdate.addActionListener(e -> updateAction());
        btnDelete.addActionListener(e -> deleteAction());
        btnClear.addActionListener(e -> clearForm());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            for (ControlAction ca : dao.getAll()) {
                tableModel.addRow(new Object[]{
                    ca.getControlId(), ca.getAdminName(), ca.getAlertInfo(),
                    ca.getActionType(), ca.getActionTime(), ca.getRemarks()
                });
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        tfType.setText((String) tableModel.getValueAt(row, 3));
        taRemarks.setText((String) tableModel.getValueAt(row, 5));
    }

    private void addAction() {
        try {
            Admin a = (Admin) cbAdmin.getSelectedItem();
            if (a == null) return;
            ControlAction ca = new ControlAction();
            ca.setAdminId(a.getAdminId());
            ca.setAlertId(getSelectedAlertId());
            ca.setActionType(tfType.getText().trim());
            ca.setRemarks(taRemarks.getText().trim());
            dao.insert(ca); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void updateAction() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        try {
            Admin a = (Admin) cbAdmin.getSelectedItem();
            if (a == null) return;
            ControlAction ca = new ControlAction();
            ca.setControlId((int) tableModel.getValueAt(row, 0));
            ca.setAdminId(a.getAdminId());
            ca.setAlertId(getSelectedAlertId());
            ca.setActionType(tfType.getText().trim());
            ca.setRemarks(taRemarks.getText().trim());
            dao.update(ca); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void deleteAction() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this action?") == JOptionPane.YES_OPTION) {
            try { dao.delete((int) tableModel.getValueAt(row, 0)); loadData(); clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        }
    }

    private int getSelectedAlertId() {
        int idx = cbAlert.getSelectedIndex();
        if (idx <= 0 || alertList == null || alertList.isEmpty()) return 0;
        return alertList.get(idx - 1).getAlertId();
    }

    private void clearForm() { tfType.setText(""); taRemarks.setText(""); table.clearSelection(); }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 12));
        return b;
    }
}
