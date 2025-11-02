package models;

import exceptions.*;
import utils.Colors;
import utils.UI;

public class SavingsAccount extends Account {
    private static final double INTEREST_RATE = 3.5;
    private static final double MIN_BALANCE = 500;

    public SavingsAccount(String name, String email, String password, double initialDeposit) {
        super(name, email, password, initialDeposit);
        this.accountType = "SAVINGS";
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException, InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be positive!");
        if (balance - amount < MIN_BALANCE) {
            throw new InsufficientBalanceException("Minimum balance of ₹" + MIN_BALANCE + " must be maintained!");
        }
        balance -= amount;
        addTransaction("WITHDRAWAL", amount, "SUCCESS", "Cash withdrawal");
        UI.printSuccess("₹" + String.format("%.2f", amount) + " withdrawn successfully!");
    }

    @Override
    public void displayAccountInfo() {
        UI.printHeader("💰 SAVINGS ACCOUNT DETAILS");
        System.out.println(Colors.BRIGHT_WHITE + "    Account Number    : " + Colors.BRIGHT_CYAN + accountNumber + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Account Holder    : " + Colors.BRIGHT_YELLOW + name + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Email             : " + Colors.WHITE + email + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Balance           : " + Colors.BRIGHT_GREEN + "₹" + String.format("%.2f", balance) + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Account Type      : " + Colors.BRIGHT_PURPLE + accountType + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Opened On         : " + Colors.WHITE + creationDate + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Interest Rate     : " + Colors.BRIGHT_GREEN + INTEREST_RATE + "%" + Colors.RESET);
        double projectedInterest = (balance * INTEREST_RATE) / 100;
        System.out.println(Colors.BRIGHT_WHITE + "    Yearly Interest   : " + Colors.BRIGHT_YELLOW + "₹" + String.format("%.2f", projectedInterest) + Colors.RESET);
        UI.printLineDivider();
    }
}