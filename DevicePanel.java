/*package com.ntms.ui;

import com.ntms.dao.DeviceDAO;
import com.ntms.model.Admin;
import com.ntms.model.Device;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DevicePanel extends JPanel {

    private final DeviceDAO dao = new DeviceDAO();
    private final Admin currentAdmin;

    private final DefaultTableModel tableModel = new DefaultTableModel(
            new String[]{"ID", "Device Name", "MAC Address", "IP Address"}, 0) {
        public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable table = new JTable(tableModel);

    private final JTextField tfName = new JTextField(16);
    private final JTextField tfMac  = new JTextField(16);
    private final JTextField tfIp   = new JTextField(16);

    public DevicePanel(Admin admin) {
        this.currentAdmin = admin;
        setLayout(new BorderLayout(8, 8));
        setBorder(new EmptyBorder(12, 12, 12, 12));
        buildUI();
        loadData();
    }

    private void buildUI() {
        // ── Table ───────────────────────────────────────────
        table.setRowHeight(26);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getSelectionModel().addListSelectionListener(e -> fillForm());
        add(new JScrollPane(table), BorderLayout.CENTER);

        // ── Form ────────────────────────────────────────────
        JPanel south = new JPanel(new BorderLayout(6, 6));

        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 4));
        form.setBorder(BorderFactory.createTitledBorder("Device Details"));
        form.add(new JLabel("Name:")); form.add(tfName);
        form.add(new JLabel("MAC:"));  form.add(tfMac);
        form.add(new JLabel("IP:"));   form.add(tfIp);
        south.add(form, BorderLayout.CENTER);

        JPanel btns = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 4));
        JButton btnAdd    = btn("Add",    new Color(39, 174, 96));
        JButton btnUpdate = btn("Update", new Color(41, 128, 185));
        JButton btnDelete = btn("Delete", new Color(192, 57, 43));
        JButton btnClear  = btn("Clear",  new Color(100, 100, 100));
        btns.add(btnAdd); btns.add(btnUpdate); btns.add(btnDelete); btns.add(btnClear);
        south.add(btns, BorderLayout.EAST);

        add(south, BorderLayout.SOUTH);

        btnAdd.addActionListener(e -> addDevice());
        btnUpdate.addActionListener(e -> updateDevice());
        btnDelete.addActionListener(e -> deleteDevice());
        btnClear.addActionListener(e -> clearForm());
    }

    private void loadData() {
        tableModel.setRowCount(0);
        try {
            for (Device d : dao.getAll()) {
                tableModel.addRow(new Object[]{d.getDeviceId(), d.getDeviceName(), d.getMacAddress(), d.getIpAddress()});
            }
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, ex.getMessage()); }
    }

    private void fillForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        tfName.setText((String) tableModel.getValueAt(row, 1));
        tfMac.setText ((String) tableModel.getValueAt(row, 2));
        tfIp.setText  ((String) tableModel.getValueAt(row, 3));
    }

    private void addDevice() {
        try {
            Device d = new Device(0, tfName.getText().trim(), tfMac.getText().trim(), tfIp.getText().trim());
            dao.insert(d); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void updateDevice() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        try {
            Device d = new Device((int) tableModel.getValueAt(row, 0),
                    tfName.getText().trim(), tfMac.getText().trim(), tfIp.getText().trim());
            dao.update(d); loadData(); clearForm();
        } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
    }

    private void deleteDevice() {
        int row = table.getSelectedRow();
        if (row < 0) { JOptionPane.showMessageDialog(this, "Select a row first."); return; }
        if (JOptionPane.showConfirmDialog(this, "Delete this device?") == JOptionPane.YES_OPTION) {
            try { dao.delete((int) tableModel.getValueAt(row, 0)); loadData(); clearForm();
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage()); }
        }
    }

    private void clearForm() { tfName.setText(""); tfMac.setText(""); tfIp.setText(""); table.clearSelection(); }

    private JButton btn(String text, Color bg) {
        JButton b = new JButton(text);
        b.setBackground(bg); b.setForeground(Color.WHITE);
        b.setFocusPainted(false); b.setFont(new Font("SansSerif", Font.BOLD, 12));
        return b;
    }
}
*/
package com.ntms.ui;

import com.ntms.model.Admin;

import javax.swing.*;
import java.awt.*;

public class DevicePanel extends JPanel {

    private final Admin currentAdmin;

    public DevicePanel(Admin admin) {
        this.currentAdmin = admin;

        setLayout(new BorderLayout());

        // 🔹 Form Panel
        JPanel form = new JPanel();
        form.setLayout(new GridLayout(3, 2, 10, 10));

        JTextField nameField = new JTextField();
        JTextField macField = new JTextField();
        JTextField ipField = new JTextField();

        form.add(new JLabel("Device Name:"));
        form.add(nameField);
        form.add(new JLabel("MAC Address:"));
        form.add(macField);
        form.add(new JLabel("IP Address:"));
        form.add(ipField);

        // 🔹 Buttons Panel
        JPanel buttons = new JPanel();

        JButton addBtn = createButton("Add", new Color(0, 123, 255));
        JButton updateBtn = createButton("Update", new Color(40, 167, 69));
        JButton deleteBtn = createButton("Delete", new Color(220, 53, 69));

        buttons.add(addBtn);
        buttons.add(updateBtn);
        buttons.add(deleteBtn);

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    // ✅ COMMON BUTTON STYLE METHOD
    private JButton createButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setOpaque(true);
        btn.setContentAreaFilled(true);
        btn.setBorderPainted(false);
        return btn;
    }
}