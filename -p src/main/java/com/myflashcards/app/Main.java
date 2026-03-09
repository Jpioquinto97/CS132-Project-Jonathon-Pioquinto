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

    // Color codes
    static final String RESET      = "\u001B[0m";
    static final String BOLD       = "\u001B[1m";
    static final String BLUE       = "\u001B[34m";
    static final String CYAN       = "\u001B[36m";
    static final String GREEN      = "\u001B[32m";
    static final String YELLOW     = "\u001B[33m";
    static final String BOLD_BLUE  = "\u001B[1;34m";
    static final String BOLD_CYAN  = "\u001B[1;36m";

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
        System.out.println(BOLD_BLUE + "╔══════════════════════════════════════╗" + RESET);
        System.out.println(BOLD_BLUE + "║  " + BOLD_CYAN + "  ★  Welcome to MyFlashcards  ★   " + BOLD_BLUE + "║" + RESET);
        System.out.println(BOLD_BLUE + "║  " + CYAN + "      Your Personal Study Tool      " + BOLD_BLUE + "║" + RESET);
        System.out.println(BOLD_BLUE + "╚══════════════════════════════════════╝" + RESET);
    }

    /**
     * Handles user login and loads saved data
     */
    private static User login() {
        System.out.print(CYAN + "\nEnter your username: " + RESET);
        String username = scanner.nextLine().trim();
        while (username.isEmpty()) {
            System.out.print(YELLOW + "Username cannot be empty. Enter your username: " + RESET);
            username = scanner.nextLine().trim();
        }
        System.out.println(GREEN + "Welcome, " + username + "!" + RESET);
        return FileManager.loadDecks(username);
    }

    /**
     * Displays the main menu and routes user input
     */
    private static void showMainMenu(FlashcardApp app) {
        boolean running = true;

        while (running) {
            System.out.println(BOLD_BLUE + "\n╔══════════════════════════════════════╗" + RESET);
            System.out.println(BOLD_BLUE + "║          " + BOLD_CYAN + "★  MAIN MENU  ★          " + BOLD_BLUE + "║" + RESET);
            System.out.println(BOLD_BLUE + "╚══════════════════════════════════════╝" + RESET);

            System.out.println(CYAN + " 1." + RESET + " View Decks");
            System.out.println(CYAN + " 2." + RESET + " Create Deck");
            System.out.println(CYAN + " 3." + RESET + " Delete Deck");
            System.out.println(CYAN + " 4." + RESET + " Add Card to Deck");
            System.out.println(CYAN + " 5." + RESET + " View Cards in Deck");
            System.out.println(CYAN + " 6." + RESET + " Delete Card from Deck");
            System.out.println(CYAN + " 7." + RESET + " Study a Deck");
            System.out.println(CYAN + " 8." + RESET + " View Card Stats");
            System.out.println(CYAN + " 9." + RESET + " View Score History");
            System.out.println(CYAN + "10." + RESET + " Save and Exit");
            System.out.print(CYAN + "Choice: " + RESET);

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1": app.viewDecks(); break;
                case "2": app.createDeck(); break;
                case "3": app.deleteDeck(); break;
                case "4": app.addCard(); break;
                case "5": app.viewCards(); break;
                case "6": app.deleteCard(); break;
                case "7": app.studyDeck(); break;
                case "8": app.viewCardStats(); break;
                case "9": app.viewScoreHistory(); break;
                case "10":
                    app.saveData();
                    System.out.println(GREEN + "Goodbye!" + RESET);
                    running = false;
                    break;
                default:
                    System.out.println(YELLOW + "Invalid choice. Please enter 1-10." + RESET);
            }
        }
        scanner.close();
    }
}