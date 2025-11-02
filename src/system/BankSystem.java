package system;

import java.util.*;
import java.io.*;
import models.*;
import exceptions.*;
import utils.Colors;
import utils.UI;

public class BankSystem {
    private ArrayList<Account> accounts;
    private static final String ADMIN_EMAIL = "admin@nexoforge.com";
    private static final String ADMIN_PASS = "admin123";
    private static final String DATA_FILE = "nexoforge_bank_data.dat";

    public BankSystem() {
        accounts = new ArrayList<>();
        loadData();
    }

    @SuppressWarnings("unchecked")
    private void loadData() {
        try {
            File file = new File(DATA_FILE);
            if (file.exists()) {
                ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
                accounts = (ArrayList<Account>) ois.readObject();
                ois.close();
                UI.printInfo("Previous session data loaded successfully");
            }
        } catch (Exception e) {
            UI.printWarning("No previous data found. Starting fresh session...");
        }
    }

    private void saveData() {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE));
            oos.writeObject(accounts);
            oos.close();
        } catch (Exception e) {
            UI.printError("Failed to save data!");
        }
    }

    public void createAccount(Scanner sc) {
        UI.printHeader("📝 CREATE NEW ACCOUNT");
        
        System.out.print(Colors.BRIGHT_WHITE + "    Enter Full Name      : " + Colors.RESET);
        String name = sc.nextLine();
        
        System.out.print(Colors.BRIGHT_WHITE + "    Enter Email          : " + Colors.RESET);
        String email = sc.nextLine();
        
        System.out.print(Colors.BRIGHT_WHITE + "    Create Password      : " + Colors.RESET);
        String password = sc.nextLine();
        
        System.out.print(Colors.BRIGHT_WHITE + "    Initial Deposit (₹)  : " + Colors.RESET);
        double deposit = sc.nextDouble();
        sc.nextLine();
        
        System.out.println();
        UI.printMenuOption(1, "💰", "Savings Account (3.5% interest p.a.)");
        UI.printMenuOption(2, "🏢", "Current Account (₹10,000 overdraft)");
        System.out.print(Colors.BRIGHT_WHITE + "\n    Select Account Type  : " + Colors.RESET);
        int choice = sc.nextInt();
        sc.nextLine();
        
        Account account = null;
        if (choice == 1) {
            account = new SavingsAccount(name, email, password, deposit);
        } else if (choice == 2) {
            account = new CurrentAccount(name, email, password, deposit);
        }
        
        if (account != null) {
            accounts.add(account);
            saveData();
            System.out.println();
            UI.printSuccess("Account created successfully!");
            UI.printInfo("Your Account Number: " + Colors.BRIGHT_CYAN + account.getAccountNumber() + Colors.RESET);
            delay(800);
        }
    }

    public Account login(Scanner sc) throws AuthenticationFailedException {
        UI.printHeader("🔐 LOGIN TO YOUR ACCOUNT");
        
        System.out.print(Colors.BRIGHT_WHITE + "    Email        : " + Colors.RESET);
        String email = sc.nextLine();
        
        System.out.print(Colors.BRIGHT_WHITE + "    Password     : " + Colors.RESET);
        String password = sc.nextLine();
        
        for (Account acc : accounts) {
            if (acc.getEmail().equals(email) && acc.verifyPassword(password)) {
                System.out.println();
                UI.printSuccess("Login successful! Welcome back, " + acc.getName());
                delay(500);
                return acc;
            }
        }
        throw new AuthenticationFailedException("Invalid email or password!");
    }

    public void userDashboard(Account account, Scanner sc) {
        while (true) {
            System.out.println();
            UI.printSectionDivider();
            System.out.println(Colors.BRIGHT_CYAN + Colors.BOLD + "    👤 " + account.getName() + 
                             Colors.BRIGHT_BLACK + " │ " + Colors.BRIGHT_PURPLE + account.getAccountType() + 
                             " ACCOUNT" + Colors.RESET);
            System.out.println(Colors.BRIGHT_WHITE + "    Account: " + Colors.BRIGHT_CYAN + account.getAccountNumber() + 
                             Colors.BRIGHT_WHITE + " │ Balance: " + Colors.BRIGHT_GREEN + "₹" + 
                             String.format("%.2f", account.getBalance()) + Colors.RESET);
            UI.printSectionDivider();
            
            System.out.println();
            UI.printMenuOption(1, "💵", "Deposit Money");
            UI.printMenuOption(2, "💸", "Withdraw Money");
            UI.printMenuOption(3, "🔄", "Transfer Funds");
            UI.printMenuOption(4, "💰", "View Balance");
            UI.printMenuOption(5, "📊", "Account Details");
            UI.printMenuOption(6, "📜", "Transaction History");
            UI.printMenuOption(7, "🚪", "Logout");
            
            System.out.print(Colors.BRIGHT_WHITE + "\n    Enter Choice : " + Colors.RESET);
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            try {
                switch (choice) {
                    case 1:
                        System.out.print(Colors.BRIGHT_WHITE + "\n    Enter Amount to Deposit (₹) : " + Colors.RESET);
                        double depositAmt = sc.nextDouble();
                        sc.nextLine();
                        account.deposit(depositAmt);
                        saveData();
                        break;
                    case 2:
                        System.out.print(Colors.BRIGHT_WHITE + "\n    Enter Amount to Withdraw (₹) : " + Colors.RESET);
                        double withdrawAmt = sc.nextDouble();
                        sc.nextLine();
                        account.withdraw(withdrawAmt);
                        saveData();
                        break;
                    case 3:
                        transferFunds(account, sc);
                        break;
                    case 4:
                        System.out.println();
                        UI.printInfo("Current Balance: " + Colors.BRIGHT_GREEN + "₹" + String.format("%.2f", account.getBalance()) + Colors.RESET);
                        break;
                    case 5:
                        account.displayAccountInfo();
                        break;
                    case 6:
                        showTransactionHistory(account);
                        break;
                    case 7:
                        UI.printWarning("Logging out...");
                        delay(400);
                        return;
                    default:
                        UI.printError("Invalid choice! Please try again.");
                }
            } catch (InsufficientBalanceException | InvalidAmountException e) {
                UI.printError(e.getMessage());
            }
        }
    }

    private void transferFunds(Account sender, Scanner sc) {
        System.out.print(Colors.BRIGHT_WHITE + "\n    Recipient Account Number : " + Colors.RESET);
        String recipientAcc = sc.nextLine();
        
        Account recipient = null;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(recipientAcc)) {
                recipient = acc;
                break;
            }
        }
        
        if (recipient == null) {
            UI.printError("Account not found!");
            return;
        }
        
        if (recipient == sender) {
            UI.printError("Cannot transfer to the same account!");
            return;
        }
        
        System.out.print(Colors.BRIGHT_WHITE + "    Transfer Amount (₹)      : " + Colors.RESET);
        double amount = sc.nextDouble();
        sc.nextLine();
        
        try {
            sender.withdraw(amount);
            recipient.deposit(amount);
            sender.addTransaction("TRANSFER OUT", amount, "SUCCESS", "To " + recipientAcc);
            recipient.addTransaction("TRANSFER IN", amount, "SUCCESS", "From " + sender.getAccountNumber());
            saveData();
            UI.printSuccess("Transfer successful to " + recipient.getName());
        } catch (Exception e) {
            UI.printError("Transfer failed: " + e.getMessage());
        }
    }

    private void showTransactionHistory(Account account) {
        UI.printHeader("📜 TRANSACTION HISTORY");
        
        if (account.getTransactions().isEmpty()) {
            UI.printWarning("No transactions found");
        } else {
            for (Transaction t : account.getTransactions()) {
                System.out.println(t);
            }
            UI.printLineDivider();
        }
    }

    public void adminDashboard(Scanner sc) {
        System.out.print(Colors.BRIGHT_WHITE + "\n    Admin Email    : " + Colors.RESET);
        String email = sc.nextLine();
        System.out.print(Colors.BRIGHT_WHITE + "    Admin Password : " + Colors.RESET);
        String pass = sc.nextLine();
        
        if (!email.equals(ADMIN_EMAIL) || !pass.equals(ADMIN_PASS)) {
            UI.printError("Invalid admin credentials!");
            return;
        }
        
        while (true) {
            UI.printHeader("🔒 ADMIN CONTROL PANEL");
            
            UI.printMenuOption(1, "👥", "View All Accounts");
            UI.printMenuOption(2, "📊", "View All Transactions");
            UI.printMenuOption(3, "🔍", "Search Account");
            UI.printMenuOption(4, "💰", "Total Bank Balance");
            UI.printMenuOption(5, "🚪", "Back to Main Menu");
            
            System.out.print(Colors.BRIGHT_WHITE + "\n    Enter Choice : " + Colors.RESET);
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    viewAllAccounts();
                    break;
                case 2:
                    viewAllTransactions();
                    break;
                case 3:
                    searchAccount(sc);
                    break;
                case 4:
                    showTotalBalance();
                    break;
                case 5:
                    return;
                default:
                    UI.printError("Invalid choice!");
            }
        }
    }

    private void viewAllAccounts() {
        UI.printHeader("👥 ALL REGISTERED ACCOUNTS");
        for (Account acc : accounts) {
            UI.printLineDivider();
            System.out.println(Colors.BRIGHT_WHITE + "    Name    : " + Colors.BRIGHT_YELLOW + acc.getName() + Colors.RESET);
            System.out.println(Colors.BRIGHT_WHITE + "    Account : " + Colors.BRIGHT_CYAN + acc.getAccountNumber() + Colors.RESET);
            System.out.println(Colors.BRIGHT_WHITE + "    Type    : " + Colors.BRIGHT_PURPLE + acc.getAccountType() + Colors.RESET);
            System.out.println(Colors.BRIGHT_WHITE + "    Balance : " + Colors.BRIGHT_GREEN + "₹" + String.format("%.2f", acc.getBalance()) + Colors.RESET);
        }
        UI.printLineDivider();
    }

    private void viewAllTransactions() {
        UI.printHeader("📊 ALL SYSTEM TRANSACTIONS");
        for (Account acc : accounts) {
            System.out.println(Colors.BRIGHT_YELLOW + "\n    Account: " + acc.getAccountNumber() + " │ " + acc.getName() + Colors.RESET);
            for (Transaction t : acc.getTransactions()) {
                System.out.println(t);
            }
        }
        UI.printLineDivider();
    }

    private void searchAccount(Scanner sc) {
        System.out.print(Colors.BRIGHT_WHITE + "\n    Enter Account Number or Name : " + Colors.RESET);
        String search = sc.nextLine();
        
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equalsIgnoreCase(search) || acc.getName().equalsIgnoreCase(search)) {
                acc.displayAccountInfo();
                return;
            }
        }
        UI.printError("Account not found!");
    }

    private void showTotalBalance() {
        double total = 0;
        for (Account acc : accounts) {
            total += acc.getBalance();
        }
        System.out.println();
        UI.printInfo("Total Bank Balance: " + Colors.BRIGHT_GREEN + "₹" + String.format("%.2f", total) + Colors.RESET);
        UI.printInfo("Total Accounts: " + Colors.BRIGHT_CYAN + accounts.size() + Colors.RESET);
    }

    private void delay(int ms) {
        try { Thread.sleep(ms); } catch (Exception e) {}
    }
}