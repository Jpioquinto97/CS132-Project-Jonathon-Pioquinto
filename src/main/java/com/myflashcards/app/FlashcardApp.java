package com.myflashcards.app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * FlashcardApp - core business logic for the MyFlashcards application
 * Handles deck management, study sessions, and score tracking
 *
 * @author Jonathon Pioquinto
 */
public class FlashcardApp {

    private User currentUser;
    private Scanner scanner;

    public FlashcardApp(User user, Scanner scanner) {
        this.currentUser = user;
        this.scanner = scanner;
        if (currentUser.getDeckCount() == 0) {
            loadDefaultDecks();
        }
    }

    private void loadDefaultDecks() {
        System.out.println("Loading default decks...");

        Deck javaDeck = new Deck("Java Basics");
        javaDeck.addCard(new Flashcard("What is a variable?", "A named container that stores a value in memory.", Flashcard.Difficulty.EASY));
        javaDeck.addCard(new Flashcard("What is a loop?", "A control structure that repeats a block of code while a condition is true.", Flashcard.Difficulty.EASY));
        javaDeck.addCard(new Flashcard("What is a class?", "A blueprint for creating objects that defines fields and methods.", Flashcard.Difficulty.MEDIUM));
        javaDeck.addCard(new Flashcard("What is inheritance?", "A mechanism where a child class acquires the properties and methods of a parent class.", Flashcard.Difficulty.MEDIUM));
        javaDeck.addCard(new Flashcard("What is a lambda expression?", "A short block of code that takes in parameters and returns a value, used to implement functional interfaces.", Flashcard.Difficulty.HARD));
        javaDeck.addCard(new Flashcard("What is a functional interface?", "An interface with exactly one abstract method, used as the target type for lambda expressions.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(javaDeck);

        Deck historyDeck = new Deck("U.S. History");
        historyDeck.addCard(new Flashcard("What year did the US declare independence?", "1776", Flashcard.Difficulty.EASY));
        historyDeck.addCard(new Flashcard("Who was the first President?", "George Washington", Flashcard.Difficulty.EASY));
        historyDeck.addCard(new Flashcard("What was the Civil War fought over?", "Primarily slavery and states rights, from 1861 to 1865.", Flashcard.Difficulty.MEDIUM));
        historyDeck.addCard(new Flashcard("What was the Manhattan Project?", "A secret WWII research program that developed the first nuclear weapons.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(historyDeck);

        Deck mathDeck = new Deck("Math");
        mathDeck.addCard(new Flashcard("What is the Pythagorean theorem?", "a squared + b squared = c squared", Flashcard.Difficulty.EASY));
        mathDeck.addCard(new Flashcard("What is the area of a circle?", "A = pi * r squared", Flashcard.Difficulty.EASY));
        mathDeck.addCard(new Flashcard("What is a prime number?", "A number greater than 1 with no divisors other than 1 and itself.", Flashcard.Difficulty.MEDIUM));
        mathDeck.addCard(new Flashcard("What is the quadratic formula?", "x = (-b plus or minus sqrt(b²-4ac)) / 2a", Flashcard.Difficulty.HARD));
        currentUser.addDeck(mathDeck);

        Deck scienceDeck = new Deck("Science");
        scienceDeck.addCard(new Flashcard("What is photosynthesis?", "Plants convert sunlight, water, and CO2 into glucose and oxygen.", Flashcard.Difficulty.EASY));
        scienceDeck.addCard(new Flashcard("What is Newtons second law?", "Force equals mass times acceleration: F = ma.", Flashcard.Difficulty.EASY));
        scienceDeck.addCard(new Flashcard("What is DNA?", "Deoxyribonucleic acid - carries genetic instructions for living organisms.", Flashcard.Difficulty.MEDIUM));
        scienceDeck.addCard(new Flashcard("What is the theory of relativity?", "Space and time are linked, and mass and energy are equivalent: E=mc squared.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(scienceDeck);

        Deck geoDeck = new Deck("Geography");
        geoDeck.addCard(new Flashcard("What is the capital of France?", "Paris", Flashcard.Difficulty.EASY));
        geoDeck.addCard(new Flashcard("What is the longest river in the world?", "The Nile River in Africa.", Flashcard.Difficulty.EASY));
        geoDeck.addCard(new Flashcard("What are the seven continents?", "Africa, Antarctica, Asia, Australia, Europe, North America, South America.", Flashcard.Difficulty.MEDIUM));
        geoDeck.addCard(new Flashcard("What is the Ring of Fire?", "A region around the Pacific Ocean with high volcanic and seismic activity.", Flashcard.Difficulty.HARD));
        currentUser.addDeck(geoDeck);

        System.out.println("5 default decks loaded!");
    }

    public void createDeck() {
        System.out.print("Enter deck category name: ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) { System.out.println("Category name cannot be empty."); return; }
        if (currentUser.getDeckByCategory(category) != null) { System.out.println("A deck with that category already exists."); return; }
        currentUser.addDeck(new Deck(category));
        System.out.println("Deck '" + category + "' created successfully.");
    }

    public void viewDecks() {
        if (currentUser.getDeckCount() == 0) { System.out.println("You have no decks yet."); return; }
        System.out.println("\n======== YOUR DECKS ========");
        ArrayList<Deck> decks = currentUser.getDecks();
        for (int i = 0; i < decks.size(); i++) {
            System.out.println((i + 1) + ". " + decks.get(i));
        }
    }

    public void deleteDeck() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print("Enter deck number to delete (0 to cancel): ");
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice == 0) return;
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println("Invalid deck number."); return; }
            String name = currentUser.getDecks().get(choice - 1).getCategory();
            currentUser.removeDeck(choice - 1);
            System.out.println("Deck '" + name + "' deleted.");
        } catch (NumberFormatException e) { System.out.println("Invalid input."); }
    }

    public void addCard() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print("Select deck number: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println("Invalid deck number."); return; }
            Deck deck = currentUser.getDecks().get(choice - 1);
            System.out.print("Enter question: ");
            String question = scanner.nextLine().trim();
            if (question.isEmpty()) { System.out.println("Question cannot be empty."); return; }
            System.out.print("Enter answer: ");
            String answer = scanner.nextLine().trim();
            if (answer.isEmpty()) { System.out.println("Answer cannot be empty."); return; }
            System.out.println("Select difficulty: 1. EASY  2. MEDIUM  3. HARD");
            System.out.print("Choice: ");
            Flashcard.Difficulty difficulty;
            switch (scanner.nextLine().trim()) {
                case "1": difficulty = Flashcard.Difficulty.EASY; break;
                case "2": difficulty = Flashcard.Difficulty.MEDIUM; break;
                case "3": difficulty = Flashcard.Difficulty.HARD; break;
                default: System.out.println("Defaulting to MEDIUM."); difficulty = Flashcard.Difficulty.MEDIUM;
            }
            deck.addCard(new Flashcard(question, answer, difficulty));
            System.out.println("Card added successfully.");
        } catch (NumberFormatException e) { System.out.println("Invalid input."); }
    }

    public void viewCards() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print("Select deck number: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println("Invalid deck number."); return; }
            Deck deck = currentUser.getDecks().get(choice - 1);
            ArrayList<Flashcard> cards = deck.getCards();
            if (cards.isEmpty()) { System.out.println("This deck has no cards yet."); return; }
            System.out.println("\n======== " + deck.getCategory().toUpperCase() + " ========");
            for (int i = 0; i < cards.size(); i++) {
                System.out.println((i + 1) + ". " + cards.get(i));
            }
        } catch (NumberFormatException e) { System.out.println("Invalid input."); }
    }

    public void deleteCard() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print("Select deck number: ");
        try {
            int deckChoice = Integer.parseInt(scanner.nextLine().trim());
            if (deckChoice < 1 || deckChoice > currentUser.getDeckCount()) { System.out.println("Invalid deck number."); return; }
            Deck deck = currentUser.getDecks().get(deckChoice - 1);
            if (deck.getCards().isEmpty()) { System.out.println("This deck has no cards."); return; }
            viewCards();
            System.out.print("Enter card number to delete (0 to cancel): ");
            int cardChoice = Integer.parseInt(scanner.nextLine().trim());
            if (cardChoice == 0) return;
            if (cardChoice < 1 || cardChoice > deck.getCardCount()) { System.out.println("Invalid card number."); return; }
            deck.removeCard(cardChoice - 1);
            System.out.println("Card deleted.");
        } catch (NumberFormatException e) { System.out.println("Invalid input."); }
    }

    public void studyDeck() {
        viewDecks();
        if (currentUser.getDeckCount() == 0) return;
        System.out.print("Select deck number: ");
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice < 1 || choice > currentUser.getDeckCount()) { System.out.println("Invalid deck number."); return; }
            Deck deck = currentUser.getDecks().get(choice - 1);
            if (deck.getCards().isEmpty()) { System.out.println("This deck has no cards yet."); return; }
            System.out.println("\nStudy Mode:");
            System.out.println("1. Study all cards");
            System.out.println("2. Study shuffled");
            System.out.println("3. Study by difficulty");
            System.out.print("Choice: ");
            List<Flashcard> studyCards = new ArrayList<>(deck.getCards());
            switch (scanner.nextLine().trim()) {
                case "1": break;
                case "2":
                    deck.shuffle();
                    studyCards = new ArrayList<>(deck.getCards());
                    System.out.println("Cards shuffled!");
                    break;
                case "3":
                    System.out.println("Select difficulty: 1. EASY  2. MEDIUM  3. HARD");
                    System.out.print("Choice: ");
                    Flashcard.Difficulty diff;
                    switch (scanner.nextLine().trim()) {
                        case "1": diff = Flashcard.Difficulty.EASY; break;
                        case "2": diff = Flashcard.Difficulty.MEDIUM; break;
                        case "3": diff = Flashcard.Difficulty.HARD; break;
                        default: diff = Flashcard.Difficulty.MEDIUM;
                    }
                    studyCards = deck.getCardsByDifficulty(diff);
                    if (studyCards.isEmpty()) { System.out.println("No cards found with that difficulty."); return; }
                    break;
                default: System.out.println("Invalid choice. Studying all cards.");
            }
            runStudySession(deck.getCategory(), studyCards);
        } catch (NumberFormatException e) { System.out.println("Invalid input."); }
    }

    private void runStudySession(String deckName, List<Flashcard> cards) {
        int correct = 0;
        int total = cards.size();
        System.out.println("\n======== STUDYING: " + deckName.toUpperCase() + " ========");
        System.out.println("Total cards: " + total);
        System.out.println("Press Enter to flip each card, then grade yourself.\n");
        for (int i = 0; i < cards.size(); i++) {
            Flashcard card = cards.get(i);
            System.out.println("Card " + (i + 1) + " of " + total);
            System.out.println("Difficulty: " + card.getDifficulty());
            System.out.println("Q: " + card.getQuestion());
            System.out.print("Press Enter to reveal answer...");
            scanner.nextLine();
            System.out.println("A: " + card.getAnswer());
            System.out.print("Did you get it right? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            if (response.equals("y")) { correct++; System.out.println("Nice work!"); }
            else { System.out.println("Keep practicing!"); }
            System.out.println("------------------------");
        }
        double percentage = ((double) correct / total) * 100;
        System.out.println("\n======== SESSION COMPLETE ========");
        System.out.println("Score: " + correct + "/" + total);
        System.out.printf("Percentage: %.1f%%%n", percentage);
        if (percentage == 100) System.out.println("Perfect score! Excellent work!");
        else if (percentage >= 70) System.out.println("Good job! Keep it up!");
        else System.out.println("Keep studying, you will get there!");
        String historyEntry = "Deck: " + deckName + " | Score: " + correct + "/" + total + String.format(" (%.1f%%)", percentage);
        currentUser.addScoreHistory(historyEntry);
    }

    public void viewScoreHistory() {
        ArrayList<String> history = currentUser.getScoreHistory();
        if (history.isEmpty()) { System.out.println("No study sessions recorded yet."); return; }
        System.out.println("\n======== SCORE HISTORY ========");
        for (int i = 0; i < history.size(); i++) {
            System.out.println((i + 1) + ". " + history.get(i));
        }
    }

    public void saveData() {
        FileManager.saveDecks(currentUser);
    }
}
