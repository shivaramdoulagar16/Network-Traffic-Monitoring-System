/* 
   package com.ntms.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("NTMS — Login");

        // Window settings
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(true);

        initUI();
        setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());

        // 🔷 HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 47, 61));
        header.setPreferredSize(new Dimension(900, 120));

        JLabel title = new JLabel("Network Traffic Monitoring");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel("& Analysis System");
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        header.setLayout(new GridLayout(2, 1));
        header.add(title);
        header.add(subtitle);

        // 🔷 CENTER PANEL
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        // 🔥 LOGIN BUTTON (FIXED COLOR)
        JButton loginButton = new JButton("Login");

        loginButton.setBackground(new Color(52, 152, 219)); // Blue
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setPreferredSize(new Dimension(200, 45));

        // IMPORTANT for Mac (fix color not showing)
        loginButton.setOpaque(true);
        loginButton.setContentAreaFilled(true);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);

        // 🔹 Layout
        gbc.gridx = 0; gbc.gridy = 0;
        centerPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        centerPanel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(passLabel, gbc);

        gbc.gridx = 1;
        centerPanel.add(passwordField, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        centerPanel.add(loginButton, gbc);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // 🔷 LOGIN ACTION
       loginButton.addActionListener(e -> {
    String username = usernameField.getText().trim();
    String password = new String(passwordField.getPassword()).trim();

    System.out.println("Username: '" + username + "'");
    System.out.println("Password: '" + password + "'");

    if (username.equals("admin") && password.equals("admin123")) {
        JOptionPane.showMessageDialog(this, "Login Successful!");
    } else {
        JOptionPane.showMessageDialog(this, "Invalid Credentials!");
    }
});

        // 🔥 OPTIONAL: Hover Effect (nice UI)
        loginButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(41, 128, 185));
            }

            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(52, 152, 219));
            }
        });
    }
}*/
package com.ntms.ui;

import com.ntms.model.Admin;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    public LoginFrame() {
        setTitle("NTMS — Login");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initUI();
        setVisible(true);
    }

    private void initUI() {

        JPanel mainPanel = new JPanel(new BorderLayout());

        // 🔷 HEADER
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 47, 61));
        header.setPreferredSize(new Dimension(900, 120));

        JLabel title = new JLabel("Network Traffic Monitoring");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel subtitle = new JLabel("& Analysis System");
        subtitle.setForeground(Color.LIGHT_GRAY);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);

        header.setLayout(new GridLayout(2, 1));
        header.add(title);
        header.add(subtitle);

        // 🔷 CENTER PANEL
        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(15, 15, 15, 15);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JLabel passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        usernameField = new JTextField(20);
        passwordField = new JPasswordField(20);

        // 🔥 LOGIN BUTTON
        JButton loginButton = new JButton("Login");
        loginButton.setBackground(new Color(52, 152, 219));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setPreferredSize(new Dimension(200, 45));

        // Mac fix
        loginButton.setOpaque(true);
        loginButton.setContentAreaFilled(true);
        loginButton.setBorderPainted(false);
        loginButton.setFocusPainted(false);

        // Layout
        gbc.gridx = 0; gbc.gridy = 0;
        centerPanel.add(userLabel, gbc);

        gbc.gridx = 1;
        centerPanel.add(usernameField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        centerPanel.add(passLabel, gbc);

        gbc.gridx = 1;
        centerPanel.add(passwordField, gbc);

        gbc.gridx = 1; gbc.gridy = 2;
        centerPanel.add(loginButton, gbc);

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        add(mainPanel);

        // ✅ LOGIN ACTION (FIXED)
        loginButton.addActionListener(e -> {

            String username = usernameField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            if (username.equals("admin") && password.equals("admin123")) {

                JOptionPane.showMessageDialog(this, "Login Successful!");

                // ✅ Create Admin object
                Admin admin = new Admin();
                admin.setUsername(username);

                // ✅ Open MainFrame
                new MainFrame(admin);

                // ✅ Close login window
                this.dispose();

            } else {
                JOptionPane.showMessageDialog(this, "Invalid Credentials!");
            }
        });

        // Hover effect
        loginButton.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                loginButton.setBackground(new Color(41, 128, 185));
            }
            public void mouseExited(MouseEvent e) {
                loginButton.setBackground(new Color(52, 152, 219));
            }
        });
    }
}