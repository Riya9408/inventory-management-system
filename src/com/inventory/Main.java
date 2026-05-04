package com.inventory;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {

        // 🔥 Apply modern Nimbus look
        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 🚀 Start UI safely
        SwingUtilities.invokeLater(() -> {
            new LoginUI();
        });
    }
}