package com.myflashcards.app;

/**
 * Flashcard - represents a single flashcard with a question, answer, difficulty,
 * hint, and performance tracking stats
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
    private String hint;
    private Difficulty difficulty;
    private int timesCorrect;
    private int timesWrong;

    /**
     * Constructor with hint
     */
    public Flashcard(String question, String answer, String hint, Difficulty difficulty) {
        this.question = question;
        this.answer = answer;
        this.hint = hint;
        this.difficulty = difficulty;
        this.timesCorrect = 0;
        this.timesWrong = 0;
    }

    /**
     * Constructor without hint for backward compatibility
     */
    public Flashcard(String question, String answer, Difficulty difficulty) {
        this(question, answer, "No hint available.", difficulty);
    }

    // Getters
    public String getQuestion() { return question; }
    public String getAnswer() { return answer; }
    public String getHint() { return hint; }
    public Difficulty getDifficulty() { return difficulty; }
    public int getTimesCorrect() { return timesCorrect; }
    public int getTimesWrong() { return timesWrong; }

    // Setters
    public void setQuestion(String question) { this.question = question; }
    public void setAnswer(String answer) { this.answer = answer; }
    public void setHint(String hint) { this.hint = hint; }
    public void setDifficulty(Difficulty difficulty) { this.difficulty = difficulty; }

    /**
     * Records a correct answer
     */
    public void recordCorrect() { timesCorrect++; }

    /**
     * Records a wrong answer
     */
    public void recordWrong() { timesWrong++; }

    /**
     * Returns total attempts
     */
    public int getTotalAttempts() { return timesCorrect + timesWrong; }

    /**
     * Returns success rate as a percentage
     */
    public double getSuccessRate() {
        if (getTotalAttempts() == 0) return 0.0;
        return ((double) timesCorrect / getTotalAttempts()) * 100;
    }

    /**
     * Returns true if this card is considered weak (success rate below 50%)
     */
    public boolean isWeak() {
        return getTotalAttempts() > 0 && getSuccessRate() < 50.0;
    }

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
        return question + "|" + answer + "|" + hint + "|" + difficulty + "|" + timesCorrect + "|" + timesWrong;
    }

    /**
     * Creates a Flashcard from a pipe-separated string
     */
    public static Flashcard fromFileString(String line) {
        String[] parts = line.split("\\|");
        Flashcard card = new Flashcard(parts[0], parts[1], parts[2], Difficulty.valueOf(parts[3]));
        if (parts.length >= 6) {
            card.timesCorrect = Integer.parseInt(parts[4]);
            card.timesWrong = Integer.parseInt(parts[5]);
        }
        return card;
    }
}