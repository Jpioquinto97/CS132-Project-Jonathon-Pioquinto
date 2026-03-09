package com.myflashcards.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Deck - represents a collection of flashcards organized by category
 * Uses generics and lambda expressions for filtering
 * 
 * @author Jonathon Pioquinto
 */
public class Deck {

    private String category;
    private ArrayList<Flashcard> cards;

    /**
     * Constructor to initialize a deck with a category name
     * @param category The name/category of this deck
     */
    public Deck(String category) {
        this.category = category;
        this.cards = new ArrayList<>();
    }

    // Getters
    public String getCategory() { return category; }
    public ArrayList<Flashcard> getCards() { return cards; }

    /**
     * Adds a flashcard to the deck
     * @param card The flashcard to add
     */
    public void addCard(Flashcard card) {
        cards.add(card);
    }

    /**
     * Removes a flashcard from the deck by index
     * @param index The index of the card to remove
     */
    public void removeCard(int index) {
        if (index >= 0 && index < cards.size()) {
            cards.remove(index);
        }
    }

    /**
     * Returns the number of cards in the deck
     */
    public int getCardCount() {
        return cards.size();
    }

    /**
     * Shuffles the cards in the deck
     */
    public void shuffle() {
        Collections.shuffle(cards);
    }

    /**
     * Filters cards by difficulty using a lambda expression (Predicate)
     * @param filter A Predicate lambda to filter cards
     * @return A list of matching flashcards
     */
    public List<Flashcard> filterCards(Predicate<Flashcard> filter) {
        return cards.stream()
                .filter(filter)
                .collect(Collectors.toList());
    }

    /**
     * Gets all cards of a specific difficulty using lambda
     * @param difficulty The difficulty to filter by
     * @return A list of cards matching the difficulty
     */
    public List<Flashcard> getCardsByDifficulty(Flashcard.Difficulty difficulty) {
        return filterCards(card -> card.getDifficulty() == difficulty);
    }

    /**
     * Converts deck to a string for file storage
     */
    public String toFileString() {
        StringBuilder sb = new StringBuilder();
        sb.append("DECK:").append(category).append("\n");
        for (Flashcard card : cards) {
            sb.append(card.toFileString()).append("\n");
        }
        return sb.toString();
    }

    /**
     * Override toString for readable output
     */
    @Override
    public String toString() {
        return "Deck: " + category + " (" + cards.size() + " cards)";
    }
}