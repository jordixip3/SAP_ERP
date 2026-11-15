package com.saperp.modules.fi;

import com.saperp.core.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FIService {

    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return accounts;

        String sql = "SELECT * FROM accounts ORDER BY account_number";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Account acc = new Account(
                        rs.getInt("id"),
                        rs.getString("account_number"),
                        rs.getString("account_name"),
                        rs.getString("account_type"),
                        rs.getDouble("balance"),
                        rs.getString("currency"));
                accounts.add(acc);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching accounts: " + e.getMessage());
        }

        return accounts;
    }

    public boolean addAccount(Account account) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        String sql = "INSERT INTO accounts (account_number, account_name, account_type, balance, currency) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, account.getAccountNumber());
            stmt.setString(2, account.getAccountName());
            stmt.setString(3, account.getAccountType());
            stmt.setDouble(4, account.getBalance());
            stmt.setString(5, account.getCurrency());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error adding account: " + e.getMessage());
            return false;
        }
    }

    public List<Transaction> getAllTransactions() {
        List<Transaction> transactions = new ArrayList<>();
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return transactions;

        String sql = "SELECT t.*, a.account_name FROM transactions t " +
                "LEFT JOIN accounts a ON t.account_id = a.id " +
                "ORDER BY t.transaction_date DESC, t.id DESC";

        try (Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Transaction txn = new Transaction(
                        rs.getInt("id"),
                        rs.getDate("transaction_date"),
                        rs.getInt("account_id"),
                        rs.getString("description"),
                        rs.getDouble("debit"),
                        rs.getDouble("credit"),
                        rs.getString("reference"),
                        rs.getInt("created_by"));
                txn.setAccountName(rs.getString("account_name"));
                transactions.add(txn);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching transactions: " + e.getMessage());
        }

        return transactions;
    }

    public boolean addTransaction(Transaction txn) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return false;

        String sql = "INSERT INTO transactions (transaction_date, account_id, description, " +
                "debit, credit, reference, created_by) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDate(1, txn.getTransactionDate());
            stmt.setInt(2, txn.getAccountId());
            stmt.setString(3, txn.getDescription());
            stmt.setDouble(4, txn.getDebit());
            stmt.setDouble(5, txn.getCredit());
            stmt.setString(6, txn.getReference());
            stmt.setInt(7, txn.getCreatedBy());

            boolean success = stmt.executeUpdate() > 0;

            if (success) {
                updateAccountBalance(txn.getAccountId(), txn.getDebit(), txn.getCredit());
            }

            return success;
        } catch (SQLException e) {
            System.err.println("Error adding transaction: " + e.getMessage());
            return false;
        }
    }

    private void updateAccountBalance(int accountId, double debit, double credit) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return;

        String sql = "UPDATE accounts SET balance = balance + ? - ? WHERE id = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, debit);
            stmt.setDouble(2, credit);
            stmt.setInt(3, accountId);
            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error updating account balance: " + e.getMessage());
        }
    }

    public double getTotalBalance(String accountType) {
        Connection conn = DatabaseConnection.getInstance().getConnection();

        if (conn == null)
            return 0.0;

        String sql = "SELECT SUM(balance) as total FROM accounts WHERE account_type = ?";

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, accountType);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.err.println("Error calculating balance: " + e.getMessage());
        }

        return 0.0;
    }
}
