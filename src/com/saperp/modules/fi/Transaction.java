package com.saperp.modules.fi;

import java.sql.Date;

public class Transaction {
    private int id;
    private Date transactionDate;
    private int accountId;
    private String accountName; // For display purposes
    private String description;
    private double debit;
    private double credit;
    private String reference;
    private int createdBy;

    public Transaction() {
    }

    public Transaction(int id, Date transactionDate, int accountId, String description,
            double debit, double credit, String reference, int createdBy) {
        this.id = id;
        this.transactionDate = transactionDate;
        this.accountId = accountId;
        this.description = description;
        this.debit = debit;
        this.credit = credit;
        this.reference = reference;
        this.createdBy = createdBy;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(Date transactionDate) {
        this.transactionDate = transactionDate;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public String getAccountName() {
        return accountName;
    }

    public void setAccountName(String accountName) {
        this.accountName = accountName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getDebit() {
        return debit;
    }

    public void setDebit(double debit) {
        this.debit = debit;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    public String getReference() {
        return reference;
    }

    public void setReference(String reference) {
        this.reference = reference;
    }

    public int getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(int createdBy) {
        this.createdBy = createdBy;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", date=" + transactionDate +
                ", description='" + description + '\'' +
                ", debit=" + debit +
                ", credit=" + credit +
                '}';
    }
}
