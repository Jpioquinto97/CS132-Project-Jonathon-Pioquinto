# MyFlashcards 📚
**CS132 Computer Science I | City University of Seattle**
**Developer: Jonathon Pioquinto**

---

## Overview
MyFlashcards is a console-based flashcard study application built in Java. Users can create custom decks, add flashcards with hints and difficulty ratings, study interactively, and track their performance over time. The app saves all data per user so progress is never lost between sessions.

---

## Features
- **Multi-deck support** – Create, view, and delete decks organized by category
- **Flashcard management** – Add and delete cards with questions, answers, hints, and difficulty levels
- **Study modes** – Study all cards, shuffled, by difficulty, or weak cards only
- **Hint system** – Press 'h' during study to reveal a hint before the answer
- **Streak tracking** – Tracks current and best streak during each session
- **Card performance stats** – See success rate per card across all sessions
- **Weak card review** – Automatically filters cards with under 50% success rate
- **Score history** – Full history of every study session with scores and streaks
- **File persistence** – All decks and stats saved to `userdata/username_decks.txt`
- **5 default decks** – Java Basics, U.S. History, Math, Science, Geography

---

## Java Concepts Demonstrated
- Object-Oriented Programming (classes, encapsulation, constructors)
- Enumerations (`Flashcard.Difficulty` – EASY, MEDIUM, HARD)
- Generics (generic `filterCards(Predicate<Flashcard>)` method in `Deck.java`)
- Lambda Expressions (filtering weak cards, filtering by difficulty)
- Exception Handling (try-catch-finally throughout)
- File I/O (BufferedWriter/BufferedReader for persistent storage)
- ArrayList and Collections (shuffle, filter, iterate)

---

## Project Structure
```
CS132-Project-Jonathon-Pioquinto/
└── src/
    └── main/
        └── java/
            └── com/
                └── myflashcards/
                    └── app/
                        ├── Main.java           # Entry point, UI, menu system
                        ├── FlashcardApp.java   # Core business logic
                        ├── Flashcard.java      # Flashcard model with stats
                        ├── Deck.java           # Deck model with lambda filtering
                        ├── User.java           # User model with deck management
                        └── FileManager.java    # Save/load file persistence
```

---

## How to Compile and Run

### Step 1: Navigate to the source directory
```bash
cd src/main/java
```

### Step 2: Compile all files
```bash
javac com/myflashcards/app/*.java
```

### Step 3: Run the application
```bash
java com.myflashcards.app.Main
```

---

## How to Use
1. Enter your username at the login screen
2. New users will have 5 default decks loaded automatically
3. Use the numbered menu to navigate:
   - **1** – View your decks
   - **2** – Create a new deck
   - **3** – Delete a deck
   - **4** – Add a card to a deck
   - **5** – View cards in a deck
   - **6** – Delete a card
   - **7** – Study a deck
   - **8** – View card performance stats
   - **9** – View score history
   - **10** – Save and exit
4. During study mode, type `h` to reveal a hint before flipping the card

---

## Data Storage Format
User data is saved to `userdata/username_decks.txt` in the following format:
```
HISTORY
Deck: Java Basics | Score: 5/7 (71.4%) | Best streak: 3
END_HISTORY
DECK:Java Basics
What is a variable?|A named container that stores a value.|Think: labeled box.|EASY|3|1
END_DECK
```

---

## Known Limitations
- Console-based only, no GUI
- No password protection on user accounts
- Must be compiled and run from the `src/main/java` directory
- Card editing (updating question/answer) not yet implemented

---

## References
Schildt, H. (2022). *Java: A beginner's guide* (9th ed.). McGraw Hill.