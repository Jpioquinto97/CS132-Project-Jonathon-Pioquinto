package com.myflashcards.app;

import java.util.Scanner;

/**
 * Main - entry point and UI for the MyFlashcards application
 * Handles login, menu display, and user input routing
 * 
 * @author Jonathon Pioquinto
 */
public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printWelcomeBanner();
        User user = login();
        FlashcardApp app = new FlashcardApp(user, scanner);
        showMainMenu(app);
    }

    /**
     * Prints the welcome banner
     */
    private static void printWelcomeBanner() {
        System.out.println("╔══════════════════════════════════╗");
        System.out.println("║       Welcome to MyFlashcards    ║");
        System.out.println("║     Your Personal Study Tool     ║");
        System.out.println("╚══════════════════════════════════╝");
    }

    /**
     * Handles user login and loads saved data
     * @return The logged-in User object
     */
    private static User login() {
        System.out.print("\nEnter your username: ");
        String username = scanner.nextLine().trim();

        while (username.isEmpty()) {
            System.out.print("Username cannot be empty. Enter your username: ");
            username = scanner.nextLine().trim();
        }

        System.out.println("Welcome, " + username + "!");
        return FileManager.loadDecks(username);
    }

    /**
     * Displays the main menu and routes user input
     * @param app The FlashcardApp instance
     */
    private static void showMainMenu(FlashcardApp app) {
        boolean running = true;

        while (running) {
            System.out.println("\n======== MAIN MENU ========");
            System.out.println("1. View Decks");
            System.out.println("2. Create Deck");
            System.out.println("3. Delete Deck");
            System.out.println("4. Add Card to Deck");
            System.out.println("5. View Cards in Deck");
            System.out.println("6. Delete Card from Deck");
            System.out.println("7. Study a Deck");
            System.out.println("8. View Score History");
            System.out.println("9. Save and Exit");
            System.out.print("Choice: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    app.viewDecks();
                    break;
                case "2":
                    app.createDeck();
                    break;
                case "3":
                    app.deleteDeck();
                    break;
                case "4":
                    app.addCard();
                    break;
                case "5":
                    app.viewCards();
                    break;
                case "6":
                    app.deleteCard();
                    break;
                case "7":
                    app.studyDeck();
                    break;
                case "8":
                    app.viewScoreHistory();
                    break;
                case "9":
                    app.saveData();
                    System.out.println("Goodbye, " + "!");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1-9.");
            }
        }

        scanner.close();
    }
}