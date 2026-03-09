package com.myflashcards.app;

import java.util.ArrayList;

/**
 * User - represents a user with their decks and study session history
 * 
 * @author Jonathon Pioquinto
 */
public class User {

    private String username;
    private ArrayList<Deck> decks;
    private ArrayList<String> scoreHistory;

    /**
     * Constructor to initialize a user
     * @param username The user's username
     */
    public User(String username) {
        this.username = username;
        this.decks = new ArrayList<>();
        this.scoreHistory = new ArrayList<>();
    }

    // Getters
    public String getUsername() { return username; }
    public ArrayList<Deck> getDecks() { return decks; }
    public ArrayList<String> getScoreHistory() { return scoreHistory; }

    /**
     * Adds a deck to the user's collection
     * @param deck The deck to add
     */
    public void addDeck(Deck deck) {
        decks.add(deck);
    }

    /**
     * Removes a deck by index
     * @param index The index of the deck to remove
     */
    public void removeDeck(int index) {
        if (index >= 0 && index < decks.size()) {
            decks.remove(index);
        }
    }

    /**
     * Finds a deck by category name
     * @param category The category name to search for
     * @return The matching deck or null if not found
     */
    public Deck getDeckByCategory(String category) {
        for (Deck deck : decks) {
            if (deck.getCategory().equalsIgnoreCase(category)) {
                return deck;
            }
        }
        return null;
    }

    /**
     * Adds a score entry to the user's history
     * @param entry A string describing the session result
     */
    public void addScoreHistory(String entry) {
        scoreHistory.add(entry);
    }

    /**
     * Returns the number of decks the user has
     */
    public int getDeckCount() {
        return decks.size();
    }

    /**
     * Override toString for readable output
     */
    @Override
    public String toString() {
        return "User: " + username + " | Decks: " + decks.size();
    }
}