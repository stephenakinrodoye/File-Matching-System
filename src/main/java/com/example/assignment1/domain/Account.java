package com.example.assignment1.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Account {
    private int accountNumber;
    private String name;
    private BigDecimal balance;

    public Account() { } // JAXB needs a no-arg ctor

    public Account(int accountNumber, String name, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    // --- Required combine(TransactionRecord) ---
    public void combine(TransactionRecord tr) {
        if (tr == null) return;
        if (this.accountNumber == tr.getAccountNumber()) {
            this.balance = this.balance.add(tr.getAmount());
        }
    }

    public int getAccountNumber() { return accountNumber; }
    public void setAccountNumber(int accountNumber) { this.accountNumber = accountNumber; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }

    @Override
    public String toString() {
        return accountNumber + " " + name + " " + balance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Account)) return false;
        Account account = (Account) o;
        return accountNumber == account.accountNumber;
    }

    @Override
    public int hashCode() {
        return Objects.hash(accountNumber);
    }
}

