package ui;

import java.util.*;

/**
 * Console UI helper class for displaying menus and messages
 */
public class ConsoleUI {
    
    public static final String RESET = "\u001B[0m";
    public static final String BOLD = "\u001B[1m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String YELLOW = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String BLUE = "\u001B[34m";
    
    private static Scanner scanner = new Scanner(System.in);
    
    public static void printHeader(String title) {
        System.out.println("\n" + BOLD + CYAN + "╔" + "═".repeat(Math.max(0, title.length() + 4)) + "╗" + RESET);
        System.out.println(BOLD + CYAN + "║  " + title + "  ║" + RESET);
        System.out.println(BOLD + CYAN + "╚" + "═".repeat(Math.max(0, title.length() + 4)) + "╝" + RESET);
    }
    
    public static void printSuccess(String message) {
        System.out.println(GREEN + "✓ " + message + RESET);
    }
    
    public static void printError(String message) {
        System.out.println(RED + "✗ " + message + RESET);
    }
    
    public static void printInfo(String message) {
        System.out.println(BLUE + "ℹ " + message + RESET);
    }
    
    public static void printWarning(String message) {
        System.out.println(YELLOW + "⚠ " + message + RESET);
    }
    
    public static void printLine() {
        System.out.println("─".repeat(70));
    }
    
    public static void printMenu(String[] options) {
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }
    
    public static int getMenuChoice(int maxOption) {
        try {
            System.out.print("\nEnter your choice (1-" + maxOption + "): ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            if (choice >= 1 && choice <= maxOption) {
                return choice;
            }
            printError("Invalid choice! Please try again.");
            return getMenuChoice(maxOption);
        } catch (InputMismatchException e) {
            scanner.nextLine();
            printError("Invalid input! Please enter a number.");
            return getMenuChoice(maxOption);
        }
    }
    
    public static String getStringInput(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine().trim();
    }
    
    public static int getIntInput(String prompt) {
        try {
            System.out.print(prompt + ": ");
            int value = scanner.nextInt();
            scanner.nextLine();
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            printError("Invalid input! Please enter a number.");
            return getIntInput(prompt);
        }
    }
    
    public static double getDoubleInput(String prompt) {
        try {
            System.out.print(prompt + ": ");
            double value = scanner.nextDouble();
            scanner.nextLine();
            return value;
        } catch (InputMismatchException e) {
            scanner.nextLine();
            printError("Invalid input! Please enter a decimal number.");
            return getDoubleInput(prompt);
        }
    }
    
    public static boolean getYesNoInput(String prompt) {
        String response = getStringInput(prompt + " (yes/no)").toLowerCase();
        return response.equals("yes") || response.equals("y");
    }
    
    public static void printTable(List<String[]> rows, String[] headers) {
        if (rows == null || rows.isEmpty()) {
            System.out.println("No data available");
            return;
        }
        
        // Calculate column widths
        int[] colWidths = new int[headers.length];
        for (int i = 0; i < headers.length; i++) {
            colWidths[i] = headers[i].length();
        }
        
        for (String[] row : rows) {
            for (int i = 0; i < row.length && i < headers.length; i++) {
                colWidths[i] = Math.max(colWidths[i], row[i].length());
            }
        }
        
        // Print header
        printLine();
        for (int i = 0; i < headers.length; i++) {
            System.out.printf("%-" + colWidths[i] + "s  ", headers[i]);
        }
        System.out.println();
        printLine();
        
        // Print rows
        for (String[] row : rows) {
            for (int i = 0; i < row.length && i < headers.length; i++) {
                System.out.printf("%-" + colWidths[i] + "s  ", row[i]);
            }
            System.out.println();
        }
        printLine();
    }
    
    public static void pressEnterToContinue() {
        System.out.print("\nPress Enter to continue...");
        scanner.nextLine();
    }
    
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
