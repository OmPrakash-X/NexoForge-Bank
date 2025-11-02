package models;

import java.io.Serializable;
import java.time.*;
import java.time.format.*;
import java.util.ArrayList;
import java.util.Base64;
import exceptions.*;
import utils.UI;

public abstract class Account implements Serializable {
    protected String accountNumber;
    protected String name;
    protected String email;
    protected String password;
    protected double balance;
    protected String accountType;
    protected String creationDate;
    protected ArrayList<Transaction> transactions;

    public Account(String name, String email, String password, double initialDeposit) {
        this.accountNumber = "NFB" + (10000 + (int)(Math.random() * 90000));
        this.name = name;
        this.email = email;
        this.password = encodePassword(password);
        this.balance = initialDeposit;
        this.creationDate = LocalDate.now().format(DateTimeFormatter.ofPattern("dd-MMM-yyyy"));
        this.transactions = new ArrayList<>();
        addTransaction("ACCOUNT OPEN", initialDeposit, "SUCCESS", "Initial deposit");
    }

    private String encodePassword(String pwd) {
        return Base64.getEncoder().encodeToString(pwd.getBytes());
    }

    public boolean verifyPassword(String pwd) {
        return password.equals(Base64.getEncoder().encodeToString(pwd.getBytes()));
    }

    public void addTransaction(String type, double amount, String status, String details) {
        transactions.add(new Transaction(type, amount, status, details));
    }

    public abstract void displayAccountInfo();
    public abstract void withdraw(double amount) throws InsufficientBalanceException, InvalidAmountException;

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be positive!");
        balance += amount;
        addTransaction("DEPOSIT", amount, "SUCCESS", "Cash deposit");
        UI.printSuccess("₹" + String.format("%.2f", amount) + " deposited successfully!");
    }

    public String getAccountNumber() { return accountNumber; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public double getBalance() { return balance; }
    public String getAccountType() { return accountType; }
    public ArrayList<Transaction> getTransactions() { return transactions; }
}