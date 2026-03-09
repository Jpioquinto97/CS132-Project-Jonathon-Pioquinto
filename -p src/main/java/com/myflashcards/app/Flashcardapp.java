package com.myflashcards.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * FlashcardApp - core business logic for the MyFlashcards application
 * Handles deck management, study sessions, score tracking, and stats
 *
 * @author Jonathon Pioquinto
 */
public class FlashcardApp {

    // ==================== ANSI COLOR CODES ====================
    public static final String RESET   = "\u001B[0m";
    public static final String BOLD    = "\u001B[1m";
    public static final String BLUE    = "\u001B[34m";
    public static final String CYAN    = "\u001B[36m";
    public static final String GREEN   = "\u001B[32m";
    public static final String RED     = "\u001B[31m";
    public static final String YELLOW  = "\u001B[33m";
    public static final String WHITE   = "\u001B[37m";
    public static final String BOLD_BLUE = "\u001B[1;34m";
    public static final String BOLD_CYAN = "\u001B[1;36m";

    private User currentUser;
    private Scanner scanner;
    private int currentStreak;
    private int bestStreak;

    /**
     * Constructor to initialize the app with a user
     */
    public FlashcardApp(User user, Scanner scanner) {
        this.currentUser = user;
        this.scanner = scanner;
        this.currentStreak = 0;
        this.bestStreak = 0;
        if (currentUser.getDeckCount() == 0) {
            loadDefaultDecks();
        }
    }

    /**
     * Loads default decks for new users
     */
    private void loadDefaultDecks() {
        System.out.println(CYAN + "Loading default decks..." + RESET);

        Deck javaDeck = new Deck("Java Basics");
        javaDeck.addCard(new Flashcard("What is a variable?", "A named container that stores a value in memory.", "Think of it like a labeled box.", Flashcard.Difficulty.EASY));
        javaDeck.addCard(new Flashcard("What is a loop?", "A control structure that repeats a block of code while a condition is true.", "Think: do this WHILE something is true.", Flashcard.Difficulty.EASY));
        javaDeck.addCard(new Flashcard("What is a class?", "A blueprint for creating objects that defines fields and methods.", "Think of it like a blueprint for a house.", Flashcard.Difficulty.MEDIUM));
        javaDeck.addCard(new Flashcard("What is inheritance?", "A mechanism where a child class acquires the properties and methods of a parent class.", "Think: child inherits traits from parent.", Flashcard.Difficulty.MEDIUM));
        javaDeck.addCard(new Flashcard("What is a lambda expression?", "A short block of code that takes in parameters and returns a value, used to implement functional interfaces.", "Think: an anonymous mini-method.", Flashcard.Difficulty.HARD));
        javaDeck.addCard(new Flashcard("What is a functional interface?", "An interface with exactly one abstract method, used as the target type for lambda expressions.", "SAM = Single Abstract Method.", Flashcard.Difficulty.HARD));
        javaDeck.addCard(new Flashcard("What is exception handling?", "A mechanism to handle runtime errors using try, catch, and finally blocks.", "Try the risky code, catch the error.", Flashcard.Difficulty.MEDIUM));
        currentUser.addDeck(javaDeck);

        Deck historyDeck = new Deck("U.S. History");
        historyDeck.addCard(new Flashcard("What year did the US declare independence?", "1776", "Think: 1776, the year of the Declaration.", Flashcard.Difficulty.EASY));
        historyDeck.addCard(new Flashcard("Who was the first President?", "George Washington", "He was the general of the Continental Army.", Flashcard.Difficulty.EASY));
        historyDeck.addCard(new Flashcard("What was the Civil War fought over?", "Primarily slavery and states rights, from 1861 to 1865.", "It divided the North and South.", Flashcard.Difficulty.MEDIUM));
        historyDeck.addCard(new Flashcard("What was the Manhattan Project?", "A secret WWII research program that developed the first nuclear weapons.", "It was named after Manhattan, NY.", Flashcard.Difficulty.HARD));
        historyDeck.addCard(new Flashcard("What caused the Great Depression?", "The 1929 stock market crash, bank failures, and reduced consumer spending.", "Black Tuesday - October 29, 1929.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(historyDeck);

        Deck mathDeck = new Deck("Math");
        mathDeck.addCard(new Flashcard("What is the Pythagorean theorem?", "a squared + b squared = c squared", "c is always the hypotenuse (longest side).", Flashcard.Difficulty.EASY));
        mathDeck.addCard(new Flashcard("What is the area of a circle?", "A = pi * r squared", "r is the radius, not the diameter.", Flashcard.Difficulty.EASY));
        mathDeck.addCard(new Flashcard("What is a prime number?", "A number greater than 1 with no divisors other than 1 and itself.", "Examples: 2, 3, 5, 7, 11, 13...", Flashcard.Difficulty.MEDIUM));
        mathDeck.addCard(new Flashcard("What is the quadratic formula?", "x = (-b plus or minus sqrt(b squared - 4ac)) / 2a", "Used to solve ax squared + bx + c = 0.", Flashcard.Difficulty.HARD));
        mathDeck.addCard(new Flashcard("What is a derivative in calculus?", "A measure of how a function changes as its input changes; the slope of a curve at a point.", "Think: rate of change.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(mathDeck);

        Deck scienceDeck = new Deck("Science");
        scienceDeck.addCard(new Flashcard("What is photosynthesis?", "Plants convert sunlight, water, and CO2 into glucose and oxygen.", "Sun + water + CO2 = food + O2.", Flashcard.Difficulty.EASY));
        scienceDeck.addCard(new Flashcard("What is Newtons second law?", "Force equals mass times acceleration: F = ma.", "More mass or acceleration = more force.", Flashcard.Difficulty.EASY));
        scienceDeck.addCard(new Flashcard("What is DNA?", "Deoxyribonucleic acid - carries genetic instructions for living organisms.", "The blueprint of life.", Flashcard.Difficulty.MEDIUM));
        scienceDeck.addCard(new Flashcard("What is the theory of relativity?", "Space and time are linked, and mass and energy are equivalent: E = mc squared.", "Einstein's most famous contribution.", Flashcard.Difficulty.HARD));
        scienceDeck.addCard(new Flashcard("What is CRISPR?", "A gene-editing technology that allows scientists to modify DNA sequences.", "Think: molecular scissors for DNA.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(scienceDeck);

        Deck geoDeck = new Deck("Geography");
        geoDeck.addCard(new Flashcard("What is the capital of France?", "Paris", "Home of the Eiffel Tower.", Flashcard.Difficulty.EASY));
        geoDeck.addCard(new Flashcard("What is the longest river in the world?", "The Nile River in Africa.", "Flows northward through Egypt.", Flashcard.Difficulty.EASY));
        geoDeck.addCard(new Flashcard("What are the seven continents?", "Africa, Antarctica, Asia, Australia, Europe, North America, South America.", "Count them: 7 landmasses.", Flashcard.Difficulty.MEDIUM));
        geoDeck.addCard(new Flashcard("What is the capital of Australia?", "Canberra (not Sydney or Melbourne).", "Many people guess wrong on this one!", Flashcard.Difficulty.MEDIUM));
        geoDeck.addCard(new Flashcard("What is the Ring of Fire?", "A region around the Pacific Ocean with high volcanic and seismic activity.", "Think: volcanoes ringing the Pacific.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(geoDeck);

        System.out.println(GREEN + "5 default decks loaded!" + RESET);
    }

    // ==================== DECK MANAGEMENT ====================

    public void createDeck() {
        System.out.print(CYAN + "Enter deck category name: " + RESET);
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) { System.out.println(RED + "Category name cannot be empty." + RESET); return; }
        if (currentUser.getDeckByCategory(category) != null) { System.out.println(RED + "A deck with that category already exists." + RESET); return; }
        currentUser.addDeck(new Deck(category));
        System.out.println(GREEN + "Deck '" + category + "' created successfully." + RESET);
    }

    public void viewDecks() {
        if (currentUser.getDeckCount() == 0) { System.out.println(RED + "You have no decks yet." + RESET); return; }
        System.out.println(BOLD_BLUE + "\n======== YOUR DECKS ========" + RESET);
        ArrayList<Deck> decks = currentUser.getDecks();
        for (int i = 0; i < decks.size(); i++) {
            System.out.println(CYAN + (i + 1) + ". " + RESET + decks.get(i));
        }
    }

    public void deleteDeck() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print(CYAN + "Enter deck number to delete (0 to cancel): " + RESET);
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice == 0) return;
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println(RED + "Invalid deck number." + RESET); return; }
            System.out.print(YELLOW + "Are you sure you want to delete this deck? (y/n): " + RESET);
            if (!scanner.nextLine().trim().equalsIgnoreCase("y")) { System.out.println("Delete cancelled."); return; }
            String name = currentUser.getDecks().get(choice - 1).getCategory();
            currentUser.removeDeck(choice - 1);
            System.out.println(GREEN + "Deck '" + name + "' deleted." + RESET);
        } catch (NumberFormatException e) { System.out.println(RED + "Invalid input." + RESET); }
    }

    // ==================== CARD MANAGEMENT ====================

    public void addCard() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print(CYAN + "Select deck number: " + RESET);
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println(RED + "Invalid deck number." + RESET); return; }
            Deck deck = currentUser.getDecks().get(choice - 1);
            System.out.print(CYAN + "Enter question: " + RESET);
            String question = scanner.nextLine().trim();
            if (question.isEmpty()) { System.out.println(RED + "Question cannot be empty." + RESET); return; }
            System.out.print(CYAN + "Enter answer: " + RESET);
            String answer = scanner.nextLine().trim();
            if (answer.isEmpty()) { System.out.println(RED + "Answer cannot be empty." + RESET); return; }
            System.out.print(CYAN + "Enter hint (or press Enter to skip): " + RESET);
            String hint = scanner.nextLine().trim();
            if (hint.isEmpty()) hint = "No hint available.";
            System.out.println(CYAN + "Select difficulty: " + RESET + "1. " + GREEN + "EASY" + RESET + "  2. " + YELLOW + "MEDIUM" + RESET + "  3. " + RED + "HARD" + RESET);
            System.out.print(CYAN + "Choice: " + RESET);
            Flashcard.Difficulty difficulty;
            switch (scanner.nextLine().trim()) {
                case "1": difficulty = Flashcard.Difficulty.EASY; break;
                case "2": difficulty = Flashcard.Difficulty.MEDIUM; break;
                case "3": difficulty = Flashcard.Difficulty.HARD; break;
                default: System.out.println(YELLOW + "Defaulting to MEDIUM." + RESET); difficulty = Flashcard.Difficulty.MEDIUM;
            }
            deck.addCard(new Flashcard(question, answer, hint, difficulty));
            System.out.println(GREEN + "Card added successfully." + RESET);
        } catch (NumberFormatException e) { System.out.println(RED + "Invalid input." + RESET); }
    }

    public void viewCards() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print(CYAN + "Select deck number: " + RESET);
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println(RED + "Invalid deck number." + RESET); return; }
            Deck deck = currentUser.getDecks().get(choice - 1);
            ArrayList<Flashcard> cards = deck.getCards();
            if (cards.isEmpty()) { System.out.println(RED + "This deck has no cards yet." + RESET); return; }
            System.out.println(BOLD_BLUE + "\n======== " + deck.getCategory().toUpperCase() + " ========" + RESET);
            for (int i = 0; i < cards.size(); i++) {
                Flashcard card = cards.get(i);
                String diffColor = getDifficultyColor(card.getDifficulty());
                System.out.println(CYAN + (i + 1) + ". " + RESET + card.getQuestion() +
                        " [" + diffColor + card.getDifficulty() + RESET + "]" +
                        (card.getTotalAttempts() > 0 ? YELLOW + " (" + String.format("%.0f", card.getSuccessRate()) + "% success)" + RESET : ""));
            }
        } catch (NumberFormatException e) { System.out.println(RED + "Invalid input." + RESET); }
    }

    public void deleteCard() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print(CYAN + "Select deck number: " + RESET);
        try {
            int deckChoice = Integer.parseInt(scanner.nextLine().trim());
            if (deckChoice < 1 || deckChoice > currentUser.getDeckCount()) { System.out.println(RED + "Invalid deck number." + RESET); return; }
            Deck deck = currentUser.getDecks().get(deckChoice - 1);
            if (deck.getCards().isEmpty()) { System.out.println(RED + "This deck has no cards." + RESET); return; }
            viewCards();
            System.out.print(CYAN + "Enter card number to delete (0 to cancel): " + RESET);
            int cardChoice = Integer.parseInt(scanner.nextLine().trim());
            if (cardChoice == 0) return;
            if (cardChoice < 1 || cardChoice > deck.getCardCount()) { System.out.println(RED + "Invalid card number." + RESET); return; }
            System.out.print(YELLOW + "Are you sure? (y/n): " + RESET);
            if (!scanner.nextLine().trim().equalsIgnoreCase("y")) { System.out.println("Delete cancelled."); return; }
            deck.removeCard(cardChoice - 1);
            System.out.println(GREEN + "Card deleted." + RESET);
        } catch (NumberFormatException e) { System.out.println(RED + "Invalid input." + RESET); }
    }

    // ==================== STUDY MODE ====================

    public void studyDeck() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print(CYAN + "Select deck number: " + RESET);
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println(RED + "Invalid deck number." + RESET); return; }
            Deck deck = currentUser.getDecks().get(choice - 1);
            if (deck.getCards().isEmpty()) { System.out.println(RED + "This deck has no cards yet." + RESET); return; }
            System.out.println(BOLD_CYAN + "\nStudy Mode:" + RESET);
            System.out.println(CYAN + "1." + RESET + " Study all cards");
            System.out.println(CYAN + "2." + RESET + " Study shuffled");
            System.out.println(CYAN + "3." + RESET + " Study by difficulty");
            System.out.println(CYAN + "4." + RESET + " Review weak cards");
            System.out.print(CYAN + "Choice: " + RESET);
            List<Flashcard> studyCards = new ArrayList<>(deck.getCards());
            switch (scanner.nextLine().trim()) {
                case "1": break;
                case "2":
                    deck.shuffle();
                    studyCards = new ArrayList<>(deck.getCards());
                    System.out.println(GREEN + "Cards shuffled!" + RESET);
                    break;
                case "3":
                    System.out.println("1. " + GREEN + "EASY" + RESET + "  2. " + YELLOW + "MEDIUM" + RESET + "  3. " + RED + "HARD" + RESET);
                    System.out.print(CYAN + "Choice: " + RESET);
                    Flashcard.Difficulty diff;
                    switch (scanner.nextLine().trim()) {
                        case "1": diff = Flashcard.Difficulty.EASY; break;
                        case "2": diff = Flashcard.Difficulty.MEDIUM; break;
                        case "3": diff = Flashcard.Difficulty.HARD; break;
                        default: diff = Flashcard.Difficulty.MEDIUM;
                    }
                    studyCards = deck.getCardsByDifficulty(diff);
                    if (studyCards.isEmpty()) { System.out.println(RED + "No cards found with that difficulty." + RESET); return; }
                    break;
                case "4":
                    // Lambda to filter weak cards
                    studyCards = deck.filterCards(card -> card.isWeak());
                    if (studyCards.isEmpty()) { System.out.println(YELLOW + "No weak cards found! You are doing great." + RESET); return; }
                    System.out.println(YELLOW + studyCards.size() + " weak cards found. Let's work on them!" + RESET);
                    break;
                default:
                    System.out.println(YELLOW + "Invalid choice. Studying all cards." + RESET);
            }
            runStudySession(deck.getCategory(), studyCards);
        } catch (NumberFormatException e) { System.out.println(RED + "Invalid input." + RESET); }
    }

    /**
     * Runs the actual study session with hints, streaks, and progress bar
     */
    private void runStudySession(String deckName, List<Flashcard> cards) {
        int correct = 0;
        int total = cards.size();
        currentStreak = 0;

        System.out.println(BOLD_BLUE + "\n======== STUDYING: " + deckName.toUpperCase() + " ========" + RESET);
        System.out.println(WHITE + "Total cards: " + total + RESET);
        System.out.println(WHITE + "Press Enter to flip. Type 'h' for a hint." + RESET + "\n");

        for (int i = 0; i < cards.size(); i++) {