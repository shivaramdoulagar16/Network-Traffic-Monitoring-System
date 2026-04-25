package com.ntms.ui;

import com.ntms.dao.AdminDAO;
import com.ntms.model.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminPanel extends JPanel {

    private final AdminDAO dao = new AdminDAO();
    private final Admin currentAdmin;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Username", "Password", "Email"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    private final JTextField tfUser  = new JTextField(14);
    private final JTextField tfPass  = new JTextField(14);
    private final JTextField tfEmail = new JTextField(18);

    public AdminPanel(Admin admin) {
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
        form.setBorder(BorderFactory.createTitledBorder("Admin Details"));
        form.add(new JLabel("Username:")); form.add(tfUser);
        form.add(new JLabel("Password:")); form.add(tfPass);
        form.add(new JLabel("Email:"));    form.add(tfEmail);
        south.add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnAdd    = btn("Add",    new Color(39, 174, 96));
        JButton btnUpdate = btn("Update", new Color(41, 128, 185));
        JButton btnDelete = btn("Delete", new Color(192, 57, 43));
        JButton btnClear  = btn("Clear",  new Color(100, 100, 100));
        btns.add(btnAdd); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnClear);
        south.add(btns, BorderLayout.EAST);
        add(south, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addAdmin());
        btnUpdate.addActionListener(e -> updateAdmin());
        btnDelete.addActionListener(e -> deleteAdmin());
        btnClear.addActionListener(e -> clearForm());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            for (Admin a : dao.getAll()) {
                tableModel.addRow(new Object[]{a.getAdminId(), a.getUsername(), a.getPassword(), a.getEmail()});
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        tfUser.setText ((String) tableModel.getValueAt(row, 1));
        tfPass.setText ((String) tableModel.getValueAt(row, 2));
        tfEmail.setText((String) tableModel.getValueAt(row, 3));
    }

    private void addAdmin() {
        try {
            Admin a = new Admin(0, tfUser.getText().trim(), tfPass.getText().trim(), tfEmail.getText().trim());
            dao.insert(a); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void updateAdmin() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        try {
            Admin a = new Admin((int) tableModel.getValueAt(row, 0),
                    tfUser.getText().trim(), tfPass.getText().trim(), tfEmail.getText().trim());
            dao.update(a); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void deleteAdmin() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this admin?") == JOptionPane.YES_OPTION) {
            try { dao.delete((int) tableModel.getValueAt(row, 0)); loadData(); clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        }
    }

    private void clearForm() { tfUser.setText(""); tfPass.setText(""); tfEmail.setText(""); table.clearSelection(); }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 12));
        return b;
    }
}
