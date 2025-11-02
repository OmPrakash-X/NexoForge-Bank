import java.util.*;
import system.BankSystem;
import utils.UI;
import utils.Colors;
import models.Account;
import exceptions.AuthenticationFailedException;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankSystem bank = new BankSystem();
        
        // Splash Screen
        UI.printBanner();
        UI.loading("Initializing system");
        
        while (true) {
            UI.printSectionDivider();
            System.out.println(Colors.BRIGHT_CYAN + Colors.BOLD + "                    NEXO FORGE BANK - MAIN MENU" + Colors.RESET);
            UI.printSectionDivider();
            
            System.out.println();
            UI.printMenuOption(1, "📝", "Create New Account");
            UI.printMenuOption(2, "🔑", "Login to Account");
            UI.printMenuOption(3, "🔒", "Admin Access");
            UI.printMenuOption(4, "❌", "Exit System");
            
            System.out.print(Colors.BRIGHT_WHITE + "\n    Enter Your Choice : " + Colors.RESET);
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            switch (choice) {
                case 1:
                    bank.createAccount(sc);
                    break;
                case 2:
                    try {
                        Account loggedIn = bank.login(sc);
                        bank.userDashboard(loggedIn, sc);
                    } catch (AuthenticationFailedException e) {
                        UI.printError(e.getMessage());
                    }
                    break;
                case 3:
                    bank.adminDashboard(sc);
                    break;
                case 4:
                    System.out.println(Colors.BRIGHT_GREEN + "\n    ╔══════════════════════════════════════════════════════════╗");
                    System.out.println("    ║                                                          ║");
                    System.out.println("    ║" + Colors.BOLD + Colors.BRIGHT_WHITE + "     Thank you for banking with Nexo Forge Bank 💰     " + Colors.RESET + Colors.BRIGHT_GREEN + "    ║");
                    System.out.println("    ║" + Colors.BRIGHT_YELLOW + "          Your trust is our greatest asset! ✨             " + Colors.BRIGHT_GREEN + "║");
                    System.out.println("    ║" + Colors.BRIGHT_CYAN + "            Session ended successfully ✓                  " + Colors.BRIGHT_GREEN + "║");
                    System.out.println("    ║                                                          ║");
                    System.out.println("    ╚══════════════════════════════════════════════════════════╝\n" + Colors.RESET);
                    sc.close();
                    System.exit(0);
                default:
                    UI.printError("Invalid choice! Please select 1-4.");
            }
        }
    }
}