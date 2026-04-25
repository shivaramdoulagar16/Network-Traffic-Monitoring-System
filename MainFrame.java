/*package com.ntms.ui;

import com.ntms.model.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Admin currentAdmin;

    public MainFrame(Admin admin) {
        this.currentAdmin = admin;
        setTitle("NTMS — Welcome, " + admin.getUsername());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);
        buildUI();
    }

    private void buildUI() {
        // ── Top bar ─────────────────────────────────────────
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(30, 40, 55));
        topBar.setBorder(new EmptyBorder(10, 18, 10, 18));

        JLabel appTitle = new JLabel("Network Traffic Monitoring & Analysis System");
        appTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        appTitle.setForeground(Color.WHITE);
        topBar.add(appTitle, BorderLayout.WEST);

        JLabel userLabel = new JLabel("Logged in: " + currentAdmin.getUsername() + "  ");
        userLabel.setForeground(new Color(160, 200, 240));
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
        JButton btnLogout = new JButton("Logout");
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBackground(new Color(180, 60, 60));
        btnLogout.setFocusPainted(false);
        btnLogout.addActionListener(e -> { dispose(); new LoginFrame().setVisible(true); });

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        right.setBackground(new Color(30, 40, 55));
        right.add(userLabel);
        right.add(btnLogout);
        topBar.add(right, BorderLayout.EAST);

        // ── Tabs ────────────────────────────────────────────
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabs.addTab("Dashboard",       new DashboardPanel(currentAdmin));
        tabs.addTab("Devices",         new DevicePanel(currentAdmin));
        tabs.addTab("Traffic Logs",    new TrafficLogPanel(currentAdmin));
        tabs.addTab("Alerts",          new AlertPanel(currentAdmin));
        tabs.addTab("Control Actions", new ControlActionPanel(currentAdmin));
        tabs.addTab("Admins",          new AdminPanel(currentAdmin));

        // ── Layout ──────────────────────────────────────────
        setLayout(new BorderLayout());
        add(topBar, BorderLayout.NORTH);
        add(tabs,   BorderLayout.CENTER);
    }
}

package com.ntms.ui;

import com.ntms.model.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Admin currentAdmin;

    public MainFrame(Admin admin) {
        this.currentAdmin = admin;

        setTitle("NTMS — Welcome, " + admin.getUsername());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);

        buildUI();

        // ✅ IMPORTANT (without this, window won't show)
        setVisible(true);
    }

    private void buildUI() {

        // 🔷 TOP BAR
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(30, 40, 55));
        topBar.setBorder(new EmptyBorder(10, 18, 10, 18));

        JLabel appTitle = new JLabel("Network Traffic Monitoring & Analysis System");
        appTitle.setFont(new Font("SansSerif", Font.BOLD, 15));
        appTitle.setForeground(Color.WHITE);
        topBar.add(appTitle, BorderLayout.WEST);

        JLabel userLabel = new JLabel("Logged in: " + currentAdmin.getUsername() + "  ");
        userLabel.setForeground(new Color(160, 200, 240));
        userLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));

        JButton btnLogout = new JButton("Logout");
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBackground(new Color(180, 60, 60));
        btnLogout.setFocusPainted(false);
        btnLogout.setOpaque(true);
        btnLogout.setContentAreaFilled(true);

        btnLogout.addActionListener(e -> {
            dispose();
            new LoginFrame();
        });

        JPanel right = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        right.setBackground(new Color(30, 40, 55));
        right.add(userLabel);
        right.add(btnLogout);

        topBar.add(right, BorderLayout.EAST);

        // 🔷 TABS
        JTabbedPane tabs = new JTabbedPane();
        tabs.setFont(new Font("SansSerif", Font.PLAIN, 13));

        tabs.addTab("Dashboard", new DashboardPanel(currentAdmin));
        tabs.addTab("Devices", new DevicePanel(currentAdmin));
        tabs.addTab("Traffic Logs", new TrafficLogPanel(currentAdmin));
        tabs.addTab("Alerts", new AlertPanel(currentAdmin));
        tabs.addTab("Control Actions", new ControlActionPanel(currentAdmin));
        tabs.addTab("Admins", new AdminPanel(currentAdmin));

        // 🔷 MAIN LAYOUT
        setLayout(new BorderLayout());
        add(topBar, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }
}*/
package com.ntms.ui;

import com.ntms.model.Admin;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainFrame extends JFrame {

    private final Admin currentAdmin;

    public MainFrame(Admin admin) {
        this.currentAdmin = admin;

        // ✅ GLOBAL BUTTON STYLE FIX
        UIManager.put("Button.background", new Color(0, 123, 255));
        UIManager.put("Button.foreground", Color.WHITE);
        UIManager.put("Button.font", new Font("SansSerif", Font.BOLD, 12));
        UIManager.put("Button.border", BorderFactory.createEmptyBorder(8, 16, 8, 16));

        setTitle("NTMS — Welcome, " + admin.getUsername());
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000, 680);
        setLocationRelativeTo(null);

        buildUI();
        setVisible(true);
    }

    private void buildUI() {

        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(new Color(30, 40, 55));
        topBar.setBorder(new EmptyBorder(10, 18, 10, 18));

        JLabel title = new JLabel("Network Traffic Monitoring & Analysis System");
        title.setForeground(Color.WHITE);
        topBar.add(title, BorderLayout.WEST);

        JButton logout = new JButton("Logout");
        logout.addActionListener(e -> {
            dispose();
            new LoginFrame().setVisible(true);
        });

        JPanel right = new JPanel();
        right.setBackground(new Color(30, 40, 55));
        right.add(logout);

        topBar.add(right, BorderLayout.EAST);

        JTabbedPane tabs = new JTabbedPane();

tabs.addTab("Dashboard", new DashboardPanel(currentAdmin));
tabs.addTab("Devices", new DevicePanel(currentAdmin));
tabs.addTab("Traffic Logs", new TrafficLogPanel(currentAdmin));
tabs.addTab("Alerts", new AlertPanel(currentAdmin));
tabs.addTab("Control Actions", new ControlActionPanel(currentAdmin));
tabs.addTab("Admins", new AdminPanel(currentAdmin));

        setLayout(new BorderLayout());
        add(topBar, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }
}