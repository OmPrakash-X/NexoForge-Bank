# 🔥 Nexo Forge Bank Management System

A comprehensive Java-based Bank Management System with colorful CLI interface, persistent data storage, and complete banking operations.

## 📁 Project Structure

```
NexoForgeBank/
│
├── src/
│   ├── Main.java                              # Main entry point
│   │
│   ├── exceptions/                            # Custom exception classes
│   │   ├── InsufficientBalanceException.java
│   │   ├── InvalidAmountException.java
│   │   ├── AccountNotFoundException.java
│   │   └── AuthenticationFailedException.java
│   │
│   ├── models/                                # Data models
│   │   ├── Transaction.java
│   │   ├── Account.java
│   │   ├── SavingsAccount.java
│   │   └── CurrentAccount.java
│   │
│   ├── system/                                # Core banking system
│   │   └── BankSystem.java
│   │
│   └── utils/                                 # Utility classes
│       ├── Colors.java
│       └── UI.java
│
└── README.md
```

## ✨ Features

- **Account Management**: Create Savings and Current accounts
- **Transactions**: Deposit, Withdraw, Transfer funds
- **Persistent Storage**: Data saved between sessions
- **Transaction History**: Complete audit trail
- **Admin Panel**: View all accounts and transactions
- **Colorful CLI**: Beautiful terminal interface with emojis
- **Secure Authentication**: Password encryption with Base64

## 🚀 How to Compile

Navigate to the project root directory and run:

```bash
# Compile all Java files
javac -d bin src/**/*.java src/*.java

# Or compile individually by package
javac -d bin src/utils/*.java
javac -d bin src/exceptions/*.java
javac -d bin src/models/*.java
javac -d bin src/system/*.java
javac -d bin src/Main.java
```

## ▶️ How to Run

After compilation:

```bash
# Run from bin directory
cd bin
java Main

# Or run from root directory
java -cp bin Main
```

## 👤 Default Admin Credentials

- **Email**: admin@nexoforge.com
- **Password**: admin123

## 📋 Account Types

### 💰 Savings Account
- Interest Rate: 3.5% per annum
- Minimum Balance: ₹500
- Interest calculation displayed

### 🏢 Current Account
- Overdraft Limit: ₹10,000
- No minimum balance requirement
- Available credit tracking

## 🎯 User Operations

1. **Create Account**: Register with name, email, password
2. **Login**: Access your account securely
3. **Deposit**: Add money to account
4. **Withdraw**: Take money (with balance checks)
5. **Transfer**: Send money to other accounts
6. **View Balance**: Check current balance
7. **Account Details**: View complete account info
8. **Transaction History**: Review all transactions

## 🔒 Admin Operations

1. View all registered accounts
2. View all system transactions
3. Search specific accounts
4. View total bank balance
5. Monitor system activity

## 💾 Data Persistence

All data is automatically saved to `nexoforge_bank_data.dat` file in the project directory. The system loads previous session data on startup.

## 🎨 Features Highlights

- Color-coded output for better readability
- Transaction timestamps
- Unique account numbers (NFB#####)
- Unique transaction IDs (TXN#########)
- Real-time balance updates
- Error handling with custom exceptions

## 👨‍💻 Developer

**Om Prakash Nayak**  
Version: 1.0 | 2025

## 📝 Notes

- The system uses ANSI color codes which work best on Unix/Linux terminals
- Windows users may need Windows Terminal or enable ANSI support
- Data file is created automatically on first account creation
- All amounts are in Indian Rupees (₹)

## 🐛 Troubleshooting

**Colors not displaying properly?**
- Use Windows Terminal (Windows 10/11)
- Or enable ANSI escape codes in your terminal

**Data file not saving?**
- Ensure write permissions in the project directory
- Check available disk space

**Compilation errors?**
- Ensure Java JDK 11+ is installed
- Check all files are in correct directories
- Verify package structure matches folder structure

---

Made with ❤️ by Om Prakash Nayak