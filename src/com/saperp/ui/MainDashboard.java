package com.saperp.ui;

import com.saperp.modules.security.User;
import com.saperp.ui.panels.HRPanel;
import com.saperp.ui.panels.FIPanel;
import com.saperp.ui.panels.MMPanel;
import com.saperp.reports.HRReportGenerator;
import com.saperp.reports.FIReportGenerator;
import com.saperp.reports.MMReportGenerator;
import javax.swing.*;
import java.awt.*;
import java.io.File;

public class MainDashboard extends JFrame {

    private User user;
    private CardLayout cardLayout;
    private JPanel contentPanel;

    public MainDashboard(User user) {
        this.user = user;
        setTitle("SAP ERP - " + user.getRole() + " [" + user.getUsername() + "]");
        setSize(1280, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();

        // Modules Menu
        JMenu modulesMenu = new JMenu("Modules");

        JMenuItem homeItem = new JMenuItem("Home");
        homeItem.addActionListener(e -> showPanel("HOME"));

        JMenuItem hrItem = new JMenuItem("Human Resources (HR)");
        hrItem.addActionListener(e -> showPanel("HR"));

        JMenuItem fiItem = new JMenuItem("Financials (FI)");
        fiItem.addActionListener(e -> showPanel("FI"));

        JMenuItem mmItem = new JMenuItem("Materials Mgmt (MM)");
        mmItem.addActionListener(e -> showPanel("MM"));

        modulesMenu.add(homeItem);
        modulesMenu.addSeparator();
        modulesMenu.add(hrItem);
        modulesMenu.add(fiItem);
        modulesMenu.add(mmItem);

        // Reports Menu
        JMenu reportsMenu = new JMenu("Reports");

        JMenuItem hrReportItem = new JMenuItem("HR - Employee List");
        hrReportItem.addActionListener(e -> generateHRReport());

        JMenuItem fiReportItem = new JMenuItem("FI - Balance Sheet");
        fiReportItem.addActionListener(e -> generateFIReport());

        JMenuItem mmReportItem = new JMenuItem("MM - Inventory Report");
        mmReportItem.addActionListener(e -> generateMMReport());

        reportsMenu.add(hrReportItem);
        reportsMenu.add(fiReportItem);
        reportsMenu.add(mmReportItem);

        // System Menu
        JMenu sysMenu = new JMenu("System");
        JMenuItem logoutItem = new JMenuItem("Log Off");
        logoutItem.addActionListener(e -> {
            this.dispose();
            new LoginFrame().setVisible(true);
        });
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        sysMenu.add(logoutItem);
        sysMenu.add(exitItem);

        menuBar.add(modulesMenu);
        menuBar.add(reportsMenu);
        menuBar.add(sysMenu);
        setJMenuBar(menuBar);

        // Content Panel with CardLayout
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);

        // Home Panel
        JPanel homePanel = new JPanel(new GridBagLayout());
        homePanel.setBackground(new Color(60, 100, 140)); // SAP Blue-ish
        JLabel logo = new JLabel("SAP ERP SYSTEM");
        logo.setFont(new Font("Arial", Font.BOLD, 36));
        logo.setForeground(Color.WHITE);
        homePanel.add(logo);

        // Add panels
        contentPanel.add(homePanel, "HOME");
        contentPanel.add(new HRPanel(), "HR");
        contentPanel.add(new FIPanel(user), "FI");
        contentPanel.add(new MMPanel(), "MM");

        add(contentPanel);

        // Show home panel by default
        showPanel("HOME");
    }

    private void showPanel(String panelName) {
        cardLayout.show(contentPanel, panelName);
    }

    private void generateHRReport() {
        try {
            HRReportGenerator generator = new HRReportGenerator();
            generator.generateEmployeeListReport();
            JOptionPane.showMessageDialog(this, "HR Report generated successfully!\nFile: " + generator.getFilename(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            openPDF(generator.getFilename());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void generateFIReport() {
        try {
            FIReportGenerator generator = new FIReportGenerator();
            generator.generateBalanceSheetReport();
            JOptionPane.showMessageDialog(this, "FI Report generated successfully!\nFile: " + generator.getFilename(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            openPDF(generator.getFilename());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void generateMMReport() {
        try {
            MMReportGenerator generator = new MMReportGenerator();
            generator.generateInventoryReport();
            JOptionPane.showMessageDialog(this, "MM Report generated successfully!\nFile: " + generator.getFilename(),
                    "Success", JOptionPane.INFORMATION_MESSAGE);
            openPDF(generator.getFilename());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error generating report: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    private void openPDF(String filename) {
        try {
            File pdfFile = new File(filename);
            if (pdfFile.exists()) {
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(pdfFile);
                }
            }
        } catch (Exception e) {
            System.err.println("Could not open PDF: " + e.getMessage());
        }
    }
}
