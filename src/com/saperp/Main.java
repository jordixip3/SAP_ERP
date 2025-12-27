package com.saperp;

import com.saperp.core.DatabaseConnection;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args) {
        System.out.println("Starting SAP ERP System...");

        // 1. Initialize DB Connection
        DatabaseConnection db = DatabaseConnection.getInstance();

        // Simulation Mode: Allow start even without DB for UI demo
        boolean isConnected = db.getConnection() != null;
        System.out.println("DB Connected: " + isConnected);

        javax.swing.SwingUtilities.invokeLater(() -> {
            new com.saperp.ui.LoginFrame().setVisible(true);
        });
    }
}
