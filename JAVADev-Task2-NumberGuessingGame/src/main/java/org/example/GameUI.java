package org.example;

import javax.swing.*;
import java.awt.*;

public class GameUI extends JFrame {

    private GameLogic gameLogic;
    private JComboBox<String> difficultyBox;
    private JTextField guessField;
    private JButton guessBtn;
    private JLabel feedbackLabel;
    private JLabel attemptsLabel;
    private JTextArea scoreArea;

    private int currentRound = 0;
    private int initialAttemptsForRound;

    public GameUI() {
        gameLogic = new GameLogic();

        setTitle("Number Guessing Game");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel topPanel = new JPanel(new FlowLayout());
        topPanel.add(new JLabel("Difficulty:"));
        String[] difficulties = {"Easy (1-50)", "Medium (1-100)", "Hard (1-200)"};
        difficultyBox = new JComboBox<>(difficulties);
        difficultyBox.setSelectedIndex(1);
        topPanel.add(difficultyBox);

        JButton startBtn = new JButton("Start Game");
        topPanel.add(startBtn);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(4, 1, 5, 5));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        attemptsLabel = new JLabel("Click 'Start Game' to begin!", SwingConstants.CENTER);
        attemptsLabel.setFont(new Font("Arial", Font.BOLD, 14));
        centerPanel.add(attemptsLabel);

        JPanel inputPanel = new JPanel(new FlowLayout());
        inputPanel.add(new JLabel("Your Guess:"));
        guessField = new JTextField(10);
        guessField.setEnabled(false);
        inputPanel.add(guessField);

        guessBtn = new JButton("Guess!");
        guessBtn.setEnabled(false);
        inputPanel.add(guessBtn);
        centerPanel.add(inputPanel);

        feedbackLabel = new JLabel("", SwingConstants.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 16));
        centerPanel.add(feedbackLabel);

        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createTitledBorder("Score Tracking"));
        scoreArea = new JTextArea(8, 30);
        scoreArea.setEditable(false);
        bottomPanel.add(new JScrollPane(scoreArea), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        startBtn.addActionListener(e -> startNewRound(false));
        guessBtn.addActionListener(e -> processUserGuess());
        guessField.addActionListener(e -> processUserGuess());
    }

    private void startNewRound(boolean isNextRound) {
        if (isNextRound) {
            currentRound++;
        } else if (currentRound == 0) {
            currentRound = 1;
        }

        int diffLevel = difficultyBox.getSelectedIndex() + 1;
        gameLogic.startNewGame(diffLevel);
        initialAttemptsForRound = gameLogic.getAttemptsLeft();

        attemptsLabel.setText("Round " + currentRound + " | Attempts Left: " + gameLogic.getAttemptsLeft());
        feedbackLabel.setText("Game Started! Good Luck.");
        feedbackLabel.setForeground(Color.BLACK);

        guessField.setEnabled(true);
        guessBtn.setEnabled(true);
        guessField.setText("");
        guessField.requestFocus();
    }

    private void processUserGuess() {
        try {
            int guess = Integer.parseInt(guessField.getText().trim());
            String result = gameLogic.checkGuess(guess);
            int attemptsLeft = gameLogic.getAttemptsLeft();

            attemptsLabel.setText("Attempts Left: " + attemptsLeft);
            guessField.setText("");
            guessField.requestFocus();

            if (result.equals("Correct")) {
                handleWin();
            } else if (result.equals("Too High")) {
                feedbackLabel.setText("Too High!");
                feedbackLabel.setForeground(Color.RED);
            } else if (result.equals("Too Low")) {
                feedbackLabel.setText("Too Low!");
                feedbackLabel.setForeground(Color.RED);
            }

            if (!result.equals("Correct") && attemptsLeft <= 0) {
                handleLoss();
            }

        } catch (NumberFormatException ex) {
            feedbackLabel.setText("Please enter a valid number!");
            feedbackLabel.setForeground(Color.ORANGE);
            guessField.setText("");
        }
    }

    private void handleWin() {
        int attemptsTaken = initialAttemptsForRound - gameLogic.getAttemptsLeft();
        feedbackLabel.setText("Correct! You found it!");
        feedbackLabel.setForeground(new Color(0, 150, 0));

        scoreArea.append("Round " + currentRound + " — Guessed in " + attemptsTaken + " attempts.\n");
        showPlayAgainPrompt("Congratulations! You guessed it right.\nPlay again?", "Victory!");
    }

    private void handleLoss() {
        feedbackLabel.setText("Out of attempts! Number was " + gameLogic.getTargetNumber());
        feedbackLabel.setForeground(Color.RED);

        scoreArea.append("Round " + currentRound + " — Lost. (Target was " + gameLogic.getTargetNumber() + ")\n");
        showPlayAgainPrompt("Game Over!\nThe correct number was " + gameLogic.getTargetNumber() + ".\nPlay again?", "Defeat!");
    }

    private void showPlayAgainPrompt(String message, String title) {
        guessField.setEnabled(false);
        guessBtn.setEnabled(false);

        int choice = JOptionPane.showConfirmDialog(this, message, title, JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            startNewRound(true);
        }
    }
}