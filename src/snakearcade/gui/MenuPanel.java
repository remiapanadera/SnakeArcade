
package snakearcade.gui;

import javax.swing.*;
import java.awt.*;

import snakearcade.model.Difficulty;

public class MenuPanel extends JPanel {

    private Difficulty selectedDifficulty = Difficulty.MEDIUM;

    public MenuPanel(
            java.util.function.Consumer<Difficulty> classicAction,
            java.util.function.Consumer<Difficulty> timedAction
    ) {

        setBackground(new Color(10, 25, 15));
        setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(10, 0, 10, 0);

        // Game title
        JLabel title = new JLabel("SNAKE ARCADE");
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(new Color(57, 255, 20));

        gbc.gridy = 0;
        add(title, gbc);

        // Subtitle
        JLabel subtitle = new JLabel("SELECT YOUR GAME MODE");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 18));
        subtitle.setForeground(Color.WHITE);

        gbc.gridy = 1;
        add(subtitle, gbc);

        // Classic Mode button
        JButton classicButton = new JButton("CLASSIC MODE");
        styleButton(classicButton);

        classicButton.addActionListener(e ->
                classicAction.accept(selectedDifficulty)
        );

        gbc.gridy = 2;
        gbc.insets = new Insets(20, 0, 10, 0);
        add(classicButton, gbc);

        // Timed Mode button
        JButton timedButton = new JButton("TIMED MODE");
        styleButton(timedButton);

        timedButton.addActionListener(e ->
                timedAction.accept(selectedDifficulty)
        );

        gbc.gridy = 3;
        gbc.insets = new Insets(10, 0, 15, 0);
        add(timedButton, gbc);

        // Difficulty subtitle
        JLabel difficultyLabel = new JLabel("SELECT DIFFICULTY");
        difficultyLabel.setFont(new Font("Arial", Font.BOLD, 16));
        difficultyLabel.setForeground(Color.WHITE);

        gbc.gridy = 4;
        add(difficultyLabel, gbc);

        // Difficulty buttons
        JPanel difficultyPanel = new JPanel();
        difficultyPanel.setBackground(new Color(10, 25, 15));

        JButton easyButton = new JButton("EASY");
        JButton mediumButton = new JButton("MEDIUM");
        JButton hardButton = new JButton("HARD");

        styleDifficultyButton(easyButton);
        styleDifficultyButton(mediumButton);
        styleDifficultyButton(hardButton);

        easyButton.addActionListener(e -> {
            selectedDifficulty = Difficulty.EASY;
            updateDifficultyButtons(easyButton, mediumButton, hardButton);
        });

        mediumButton.addActionListener(e -> {
            selectedDifficulty = Difficulty.MEDIUM;
            updateDifficultyButtons(easyButton, mediumButton, hardButton);
        });

        hardButton.addActionListener(e -> {
            selectedDifficulty = Difficulty.HARD;
            updateDifficultyButtons(easyButton, mediumButton, hardButton);
        });

        difficultyPanel.add(easyButton);
        difficultyPanel.add(mediumButton);
        difficultyPanel.add(hardButton);

        gbc.gridy = 5;
        add(difficultyPanel, gbc);

        updateDifficultyButtons(easyButton, mediumButton, hardButton);
    }

    private void updateDifficultyButtons(
            JButton easy,
            JButton medium,
            JButton hard
    ) {

        JButton[] buttons = {easy, medium, hard};

        for (JButton button : buttons) {
            button.setBackground(new Color(35, 65, 40));
            button.setForeground(Color.WHITE);
        }

        JButton selectedButton;

        switch (selectedDifficulty) {
            case EASY:
                selectedButton = easy;
                break;
            case HARD:
                selectedButton = hard;
                break;
            default:
                selectedButton = medium;
                break;
        }

        selectedButton.setBackground(new Color(57, 255, 20));
        selectedButton.setForeground(Color.BLACK);
    }

    private void styleButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 20));
        button.setForeground(Color.BLACK);
        button.setBackground(new Color(57, 255, 20));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(220, 50));
    }

    private void styleDifficultyButton(JButton button) {
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(95, 38));
    }
}
