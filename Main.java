package com.ntms;

import com.ntms.ui.LoginFrame;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Use system look-and-feel for native OS appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
