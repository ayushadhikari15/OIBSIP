package org.example;

import java.util.Random;

public class GameLogic {

    private int targetNumber;
    private int attemptsLeft;
    private int maxAttempts;
    private int maxRange;
    private int currentRound;

    public void startNewGame(int difficultyLevel) {
        if (difficultyLevel == 1) {
            maxAttempts = 10;
            maxRange = 50;
        } else if (difficultyLevel == 2) {
            maxAttempts = 7;
            maxRange = 100;
        } else if (difficultyLevel == 3) {
            maxAttempts = 5;
            maxRange = 200;
        }

        Random randomNum = new Random();
        targetNumber = randomNum.nextInt(maxRange) + 1;
        attemptsLeft = maxAttempts;
    }

    public String checkGuess(int userGuess) {
        if (attemptsLeft <= 0) {
            return "Game Over";
        }

        attemptsLeft -= 1;

        if (userGuess < targetNumber) {
            return "Too Low";
        } else if (userGuess > targetNumber) {
            return "Too High";
        } else {
            return "Correct";
        }
    }

    public int getAttemptsLeft() {
        return attemptsLeft;
    }

    public int getTargetNumber() {
        return targetNumber;
    }
}