package com.myflashcards.app;

import java.io.*;
import java.util.ArrayList;

/**
 * FileManager - handles saving and loading user decks to/from files
 * Saves data to userdata/username_decks.txt
 * 
 * @author Jonathon Pioquinto
 */
public class FileManager {

    private static final String DATA_DIR = "userdata";

    /**
     * Saves all of a user's decks to a file
     * @param user The user whose decks to save
     */
    public static void saveDecks(User user) {
        // Create userdata directory if it doesn't exist
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdir();
        }

        String filename = DATA_DIR + "/" + user.getUsername() + "_decks.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            // Save score history first
            writer.write("HISTORY\n");
            for (String entry : user.getScoreHistory()) {
                writer.write(entry + "\n");
            }
            writer.write("END_HISTORY\n");

            // Save each deck
            for (Deck deck : user.getDecks()) {
                writer.write(deck.toFileString());
                writer.write("END_DECK\n");
            }

            System.out.println("Data saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    /**
     * Loads a user's decks from a file
     * @param username The username to load data for
     * @return A User object with loaded decks, or a new User if no file exists
     */
    public static User loadDecks(String username) {
        User user = new User(username);
        String filename = DATA_DIR + "/" + username + "_decks.txt";
        File file = new File(filename);

        if (!file.exists()) {
            System.out.println("No saved data found. Starting fresh.");
            return user;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            Deck currentDeck = null;
            boolean readingHistory = false;

            while ((line = reader.readLine()) != null) {
                if (line.equals("HISTORY")) {
                    readingHistory = true;
                } else if (line.equals("END_HISTORY")) {
                    readingHistory = false;
                } else if (readingHistory) {
                    user.addScoreHistory(line);
                } else if (line.startsWith("DECK:")) {
                    currentDeck = new Deck(line.substring(5));
                } else if (line.equals("END_DECK")) {
                    if (currentDeck != null) {
                        user.addDeck(currentDeck);
                        currentDeck = null;
                    }
                } else if (currentDeck != null && !line.isEmpty()) {
                    try {
                        currentDeck.addCard(Flashcard.fromFileString(line));
                    } catch (Exception e) {
                        System.out.println("Skipping malformed card: " + line);
                    }
                }
            }

            System.out.println("Data loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }

        return user;
    }
}