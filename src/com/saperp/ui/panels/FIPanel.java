package com.saperp.ui.panels;

import com.saperp.modules.fi.*;
import com.saperp.modules.security.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;

public class FIPanel extends JPanel {

    private FIService fiService;
    private User currentUser;
    private JTabbedPane tabbedPane;

    // Accounts tab
    private JTable accountsTable;
    private DefaultTableModel accountsModel;
    private JTextField accNumberField, accNameField;
    private JComboBox<String> accTypeCombo;

    // Transactions tab
    private JTable transactionsTable;
    private DefaultTableModel transactionsModel;
    private JComboBox<Account> accountCombo;
    private JTextField descField, debitField, creditField, refField, datefield;

    public FIPanel(User user) {
        this.currentUser = user;
        this.fiService = new FIService();

        setLayout(new BorderLayout());

        tabbedPane = new JTabbedPane();
        tabbedPane.addTab("Accounts", createAccountsPanel());
        tabbedPane.addTab("Transactions", createTransactionsPanel());
        tabbedPane.addTab("Balance Sheet", createBalancePanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    private JPanel createAccountsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        String[] columns = { "ID", "Account Number", "Account Name", "Type", "Balance", "Currency" };
        accountsModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        accountsTable = new JTable(accountsModel);
        JScrollPane scrollPane = new JScrollPane(accountsTable);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("New Account"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Account Number:"), gbc);
        gbc.gridx = 1;
        accNumberField = new JTextField(15);
        formPanel.add(accNumberField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Account Name:"), gbc);
        gbc.gridx = 1;
        accNameField = new JTextField(15);
        formPanel.add(accNameField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Type:"), gbc);
        gbc.gridx = 1;
        accTypeCombo = new JComboBox<>(new String[] { "ASSET", "LIABILITY", "EQUITY", "REVENUE", "EXPENSE" });
        formPanel.add(accTypeCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        JButton addAccBtn = new JButton("Add Account");
        addAccBtn.addActionListener(e -> addAccount());
        formPanel.add(addAccBtn, gbc);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.EAST);

        loadAccounts();
        return panel;
    }

    private JPanel createTransactionsPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        String[] columns = { "ID", "Date", "Account", "Description", "Debit", "Credit", "Reference" };
        transactionsModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        transactionsTable = new JTable(transactionsModel);
        JScrollPane scrollPane = new JScrollPane(transactionsTable);

        // Form
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createTitledBorder("New Transaction"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0;
        gbc.gridy = 0;
        formPanel.add(new JLabel("Date (YYYY-MM-DD):"), gbc);
        gbc.gridx = 1;
        datefield = new JTextField(15);
        datefield.setText(new Date(System.currentTimeMillis()).toString());
        formPanel.add(datefield, gbc);

        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(new JLabel("Account:"), gbc);
        gbc.gridx = 1;
        accountCombo = new JComboBox<>();
        formPanel.add(accountCombo, gbc);

        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        descField = new JTextField(15);
        formPanel.add(descField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(new JLabel("Debit:"), gbc);
        gbc.gridx = 1;
        debitField = new JTextField(15);
        debitField.setText("0.00");
        formPanel.add(debitField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(new JLabel("Credit:"), gbc);
        gbc.gridx = 1;
        creditField = new JTextField(15);
        creditField.setText("0.00");
        formPanel.add(creditField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(new JLabel("Reference:"), gbc);
        gbc.gridx = 1;
        refField = new JTextField(15);
        formPanel.add(refField, gbc);

        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        JButton addTxnBtn = new JButton("Add Transaction");
        addTxnBtn.addActionListener(e -> addTransaction());
        formPanel.add(addTxnBtn, gbc);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(formPanel, BorderLayout.EAST);

        loadAccountsCombo();
        loadTransactions();
        return panel;
    }

    private JPanel createBalancePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        int row = 0;

        gbc.gridx = 0;
        gbc.gridy = row++;
        gbc.gridwidth = 2;
        JLabel title = new JLabel("Balance Sheet Summary");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(title, gbc);

        gbc.gridwidth = 1;
        gbc.gridy = row++;
        panel.add(new JLabel(" "), gbc); // Spacer

        // Assets
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Total Assets:"), gbc);
        gbc.gridx = 1;
        double assets = fiService.getTotalBalance("ASSET");
        panel.add(new JLabel(String.format("%.2f EUR", assets)), gbc);
        row++;

        // Liabilities
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Total Liabilities:"), gbc);
        gbc.gridx = 1;
        double liabilities = fiService.getTotalBalance("LIABILITY");
        panel.add(new JLabel(String.format("%.2f EUR", liabilities)), gbc);
        row++;

        // Equity
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Total Equity:"), gbc);
        gbc.gridx = 1;
        double equity = fiService.getTotalBalance("EQUITY");
        panel.add(new JLabel(String.format("%.2f EUR", equity)), gbc);
        row++;

        // Revenue
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Total Revenue:"), gbc);
        gbc.gridx = 1;
        double revenue = fiService.getTotalBalance("REVENUE");
        panel.add(new JLabel(String.format("%.2f EUR", revenue)), gbc);
        row++;

        // Expenses
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel("Total Expenses:"), gbc);
        gbc.gridx = 1;
        double expenses = fiService.getTotalBalance("EXPENSE");
        panel.add(new JLabel(String.format("%.2f EUR", expenses)), gbc);

        return panel;
    }

    private void loadAccounts() {
        accountsModel.setRowCount(0);
        for (Account acc : fiService.getAllAccounts()) {
            accountsModel.addRow(new Object[] {
                    acc.getId(),
                    acc.getAccountNumber(),
                    acc.getAccountName(),
                    acc.getAccountType(),
                    String.format("%.2f", acc.getBalance()),
                    acc.getCurrency()
            });
        }
    }

    private void loadAccountsCombo() {
        accountCombo.removeAllItems();
        for (Account acc : fiService.getAllAccounts()) {
            accountCombo.addItem(acc);
        }
    }

    private void loadTransactions() {
        transactionsModel.setRowCount(0);
        for (Transaction txn : fiService.getAllTransactions()) {
            transactionsModel.addRow(new Object[] {
                    txn.getId(),
                    txn.getTransactionDate(),
                    txn.getAccountName(),
                    txn.getDescription(),
                    String.format("%.2f", txn.getDebit()),
                    String.format("%.2f", txn.getCredit()),
                    txn.getReference()
            });
        }
    }

    private void addAccount() {
        try {
            Account acc = new Account();
            acc.setAccountNumber(accNumberField.getText().trim());
            acc.setAccountName(accNameField.getText().trim());
            acc.setAccountType((String) accTypeCombo.getSelectedItem());
            acc.setBalance(0.0);
            acc.setCurrency("EUR");

            if (fiService.addAccount(acc)) {
                JOptionPane.showMessageDialog(this, "Account added successfully!");
                loadAccounts();
                loadAccountsCombo();
                accNumberField.setText("");
                accNameField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add account", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addTransaction() {
        try {
            Account selectedAccount = (Account) accountCombo.getSelectedItem();
            if (selectedAccount == null) {
                JOptionPane.showMessageDialog(this, "Please select an account", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Transaction txn = new Transaction();
            txn.setTransactionDate(Date.valueOf(datefield.getText().trim()));
            txn.setAccountId(selectedAccount.getId());
            txn.setDescription(descField.getText().trim());
            txn.setDebit(Double.parseDouble(debitField.getText().trim()));
            txn.setCredit(Double.parseDouble(creditField.getText().trim()));
            txn.setReference(refField.getText().trim());
            txn.setCreatedBy(currentUser.getId());

            if (fiService.addTransaction(txn)) {
                JOptionPane.showMessageDialog(this, "Transaction added successfully!");
                loadTransactions();
                loadAccounts(); // Refresh accounts to show updated balances
                descField.setText("");
                debitField.setText("0.00");
                creditField.setText("0.00");
                refField.setText("");
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add transaction", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
