package com.ntms.ui;

import com.ntms.dao.*;
import com.ntms.model.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class DashboardPanel extends JPanel {

    private final Admin admin;

    public DashboardPanel(Admin admin) {
        this.admin = admin;
        setLayout(new BorderLayout());
        setBackground(new Color(245, 247, 250));
        buildUI();
    }

    private void buildUI() {
        JLabel heading = new JLabel("System Dashboard", SwingConstants.CENTER);
        heading.setFont(new Font("SansSerif", Font.BOLD, 20));
        heading.setBorder(new EmptyBorder(24, 0, 16, 0));
        add(heading, BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(2, 3, 20, 20));
        cards.setBackground(new Color(245, 247, 250));
        cards.setBorder(new EmptyBorder(10, 40, 40, 40));

        try {
            int devices  = new DeviceDAO().getAll().size();
            int logs     = new TrafficLogDAO().getAll().size();
            int alerts   = new AlertDAO().getAll().size();
            int actions  = new ControlActionDAO().getAll().size();
            int admins   = new AdminDAO().getAll().size();

            cards.add(makeCard("Devices",         String.valueOf(devices),  new Color(41,  128, 185)));
            cards.add(makeCard("Traffic Logs",    String.valueOf(logs),     new Color(39,  174,  96)));
            cards.add(makeCard("Alerts",          String.valueOf(alerts),   new Color(192,  57,  43)));
            cards.add(makeCard("Control Actions", String.valueOf(actions),  new Color(142,  68, 173)));
            cards.add(makeCard("Admins",          String.valueOf(admins),   new Color(211, 84,   0)));
            cards.add(makeCard("Logged in as",    admin.getUsername(),      new Color(52,  73,  94)));
        } catch (Exception ex) {
            cards.add(new JLabel("Could not load stats: " + ex.getMessage()));
        }

        add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel("Network Traffic Monitoring and Analysis System  |  DBMS Project",
                                   SwingConstants.CENTER);
        footer.setFont(new Font("SansSerif", Font.ITALIC, 11));
        footer.setForeground(Color.GRAY);
        footer.setBorder(new EmptyBorder(0, 0, 12, 0));
        add(footer, BorderLayout.SOUTH);
    }

    private JPanel makeCard(String label, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setFont(new Font("SansSerif", Font.PLAIN, 13));
        lbl.setForeground(new Color(200, 230, 255));

        JLabel val = new JLabel(value, SwingConstants.CENTER);
        val.setFont(new Font("SansSerif", Font.BOLD, 34));
        val.setForeground(Color.WHITE);

        card.add(lbl, BorderLayout.NORTH);
        card.add(val, BorderLayout.CENTER);
        return card;
    }
}
