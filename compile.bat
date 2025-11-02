@echo off
echo Compiling Nexo Forge Bank...
mkdir bin 2>nul
javac -d bin src/utils/Colors.java src/utils/UI.java src/exceptions/InsufficientBalanceException.java src/exceptions/InvalidAmountException.java src/exceptions/AccountNotFoundException.java src/exceptions/AuthenticationFailedException.java src/models/Transaction.java src/models/Account.java src/models/SavingsAccount.java src/models/CurrentAccount.java src/system/BankSystem.java src/Main.java
if %errorlevel% equ 0 (
    echo Compilation successful!
    echo Running application...
    java -cp bin Main
) else (
    echo Compilation failed!
)