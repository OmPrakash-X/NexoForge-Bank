package models;

import exceptions.*;
import utils.Colors;
import utils.UI;

public class CurrentAccount extends Account {
    private static final double OVERDRAFT_LIMIT = 10000;

    public CurrentAccount(String name, String email, String password, double initialDeposit) {
        super(name, email, password, initialDeposit);
        this.accountType = "CURRENT";
    }

    @Override
    public void withdraw(double amount) throws InsufficientBalanceException, InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Amount must be positive!");
        if (balance - amount < -OVERDRAFT_LIMIT) {
            throw new InsufficientBalanceException("Overdraft limit of ₹" + OVERDRAFT_LIMIT + " exceeded!");
        }
        balance -= amount;
        addTransaction("WITHDRAWAL", amount, "SUCCESS", "Cash withdrawal");
        UI.printSuccess("₹" + String.format("%.2f", amount) + " withdrawn successfully!");
    }

    @Override
    public void displayAccountInfo() {
        UI.printHeader("🏢 CURRENT ACCOUNT DETAILS");
        System.out.println(Colors.BRIGHT_WHITE + "    Account Number    : " + Colors.BRIGHT_CYAN + accountNumber + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Account Holder    : " + Colors.BRIGHT_YELLOW + name + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Email             : " + Colors.WHITE + email + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Balance           : " + Colors.BRIGHT_GREEN + "₹" + String.format("%.2f", balance) + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Account Type      : " + Colors.BRIGHT_PURPLE + accountType + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Opened On         : " + Colors.WHITE + creationDate + Colors.RESET);
        System.out.println(Colors.BRIGHT_WHITE + "    Overdraft Limit   : " + Colors.BRIGHT_RED + "₹" + OVERDRAFT_LIMIT + Colors.RESET);
        double availableCredit = balance + OVERDRAFT_LIMIT;
        System.out.println(Colors.BRIGHT_WHITE + "    Available Credit  : " + Colors.BRIGHT_YELLOW + "₹" + String.format("%.2f", availableCredit) + Colors.RESET);
        UI.printLineDivider();
    }
}