package com.saperp.modules.fi;

public class Account {
    private int id;
    private String accountNumber;
    private String accountName;
    private String accountType; // ASSET, LIABILITY, EQUITY, REVENUE, EXPENSE
    private double balance;
    private String currency;

    public Account() {
        this.currency = "EUR";
    }

    public Account(int id, String accountNumber, String accountName, String accountType,
            double balance, String currency) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.accountType = accountType;
        this.balance = balance;
        this.currency = currency;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    @Override
    public String toString() {
        return accountNumber + " - " + accountName + " (" + String.format("%.2f", balance) + " " + currency + ")";
    }
}
