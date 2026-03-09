package com.myflashcards.app;

/**
 * Flashcard - represents a single flashcard with a question, answer, and difficulty
 * 
 * @author Jonathon Pioquinto
 */
public class Flashcard {

    // Enum for difficulty levels
    public enum Difficulty {
        EASY, MEDIUM, HARD
    }

    private String question;
    private String answer;
    private Difficulty difficulty;

    /**
     * Constructor to initialize a flashcard
     * @param question The question on the front of the card
     * @param answer The answer on the back of the card
     * @param difficulty The difficulty level of the card
     */
    public Flashcard(String question, String answer, Difficulty difficulty) {
        this.question = question;
        this.answer = answer;
        this.difficulty = difficulty;
    }

    // Getters
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public Difficulty getDifficulty() { return difficulty; }

    // Setters
    public void setQuestion(String question) { this.question = question; }
    public void setAnswer(String answer) { this.answer = answer; }
    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

    /**
     * Override toString for readable output
     */
    @Override
    public String toString() {
        return "Q: " + question + " | Difficulty: " + difficulty;
    }

    /**
     * Converts flashcard to pipe-separated string for file storage
     */
    public String toFileString() {
        return question + "|" + answer + "|" + difficulty;
    }

    /**
     * Creates a Flashcard from a pipe-separated string
     * @param line The line from the file
     * @return A new Flashcard object
     */
    public static Flashcard fromFileString(String line) {
        String[] parts = line.split("\\|");
        return new Flashcard(parts[0], parts[1], Difficulty.valueOf(parts[2]));
    }
}