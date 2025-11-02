package utils;

public class UI {
    
    public static void printBanner() {
        System.out.println(Colors.BRIGHT_CYAN + "\n");
        System.out.println("    ╔══════════════════════════════════════════════════════════╗");
        System.out.println("    ║                                                          ║");
        System.out.println("    ║" + Colors.BOLD + Colors.BRIGHT_WHITE + "        🔥 NEXO FORGE BANK MANAGEMENT SYSTEM 🔥        " + Colors.RESET + Colors.BRIGHT_CYAN + "     ║");
        System.out.println("    ║                                                          ║");
        System.out.println("    ║" + Colors.BRIGHT_YELLOW + "              Forging Your Financial Future               " + Colors.BRIGHT_CYAN + "║");
        System.out.println("    ║                                                          ║");
        System.out.println("    ║" + Colors.BRIGHT_GREEN + "              Developed by: Om Prakash Nayak              " + Colors.BRIGHT_CYAN + "║");
        System.out.println("    ║" + Colors.BRIGHT_PURPLE + "                  Version: 1.0 | 2025                     " + Colors.BRIGHT_CYAN + "║");
        System.out.println("    ║                                                          ║");
        System.out.println("    ╚══════════════════════════════════════════════════════════╝");
        System.out.println(Colors.RESET);
    }
    
    public static void printHeader(String title) {
        System.out.println(Colors.BRIGHT_CYAN + "\n    ╔══════════════════════════════════════════════════════════╗");
        System.out.println("    ║" + centerText(title, 58) + " ║");
        System.out.println("    ╚══════════════════════════════════════════════════════════╝" + Colors.RESET);
    }
    
    public static void printSectionDivider() {
        System.out.println(Colors.BRIGHT_BLACK + "    ════════════════════════════════════════════════════════════" + Colors.RESET);
    }
    
    public static void printLineDivider() {
        System.out.println(Colors.BRIGHT_BLACK + "    ────────────────────────────────────────────────────────────" + Colors.RESET);
    }
    
    public static void printSuccess(String message) {
        System.out.println(Colors.BRIGHT_GREEN + "    ✓ " + message + Colors.RESET);
    }
    
    public static void printError(String message) {
        System.out.println(Colors.BRIGHT_RED + "    ✗ " + message + Colors.RESET);
    }
    
    public static void printWarning(String message) {
        System.out.println(Colors.BRIGHT_YELLOW + "    ⚠ " + message + Colors.RESET);
    }
    
    public static void printInfo(String message) {
        System.out.println(Colors.BRIGHT_CYAN + "    ℹ " + message + Colors.RESET);
    }
    
    private static String centerText(String text, int width) {
        int padding = (width - text.length()) / 2;
        String leftPad = " ".repeat(Math.max(0, padding));
        String rightPad = " ".repeat(Math.max(0, width - text.length() - padding));
        return leftPad + text + rightPad;
    }
    
    public static void printMenuOption(int num, String emoji, String text) {
        System.out.println(Colors.BRIGHT_WHITE + "    [" + Colors.BRIGHT_CYAN + num + Colors.BRIGHT_WHITE + "]  " + 
                          emoji + "  " + Colors.WHITE + text + Colors.RESET);
    }
    
    public static void loading(String text) {
        System.out.print(Colors.BRIGHT_CYAN + "    " + text);
        for (int i = 0; i < 3; i++) {
            try { Thread.sleep(300); } catch (Exception e) {}
            System.out.print(".");
        }
        System.out.println(Colors.RESET + "\n");
    }
}