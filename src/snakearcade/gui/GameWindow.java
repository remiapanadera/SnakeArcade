
package snakearcade.gui;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import java.awt.CardLayout;

import snakearcade.controller.GameController;
import snakearcade.model.ClassicMode;
import snakearcade.model.TimedMode;
import snakearcade.model.GameMode;
import snakearcade.model.Difficulty;

public class GameWindow extends JFrame {

    private GameController game;
    private GamePanel gamePanel;
    private GameOverPanel gameOverPanel;
    private Timer timer;

    private CardLayout cardLayout;
    private JPanel mainContainer;

    public GameWindow() {

        setTitle("Snake Arcade");

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        // Create Main Menu
        MenuPanel menuPanel = new MenuPanel(
                difficulty -> startSelectedMode(
                        new ClassicMode(), difficulty
                ),
                difficulty -> startSelectedMode(
                        new TimedMode(), difficulty
                )
        );

        mainContainer.add(menuPanel, "MENU");

        add(mainContainer);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        setSize(650, 480);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void startSelectedMode(
            GameMode selectedMode,
            Difficulty selectedDifficulty
    ) {

        if (timer != null) {
            timer.stop();
        }

        // Remove previous game screens
        if (gamePanel != null) {
            mainContainer.remove(gamePanel);
        }

        if (gameOverPanel != null) {
            mainContainer.remove(gameOverPanel);
        }

        // Create game with selected mode and difficulty
        game = new GameController(
                selectedMode,
                selectedDifficulty
        );

        gamePanel = new GamePanel(
                game,
                this::restartGame
        );

        mainContainer.add(gamePanel, "GAME");

        // Use selected difficulty for snake speed
        timer = new Timer(
                selectedDifficulty.getSpeed(),
                e -> {
                    game.update();
                    gamePanel.repaint();

                    if (game.isGameOver()) {
                        timer.stop();
                        showGameOverScreen();
                    }
                }
        );

        cardLayout.show(mainContainer, "GAME");

        mainContainer.revalidate();
        mainContainer.repaint();

        timer.start();
    }

    private void restartGame() {

        game.startGame();

        cardLayout.show(mainContainer, "GAME");

        timer.start();
        gamePanel.repaint();
    }

    private void showGameOverScreen() {

        if (gameOverPanel != null) {
            mainContainer.remove(gameOverPanel);
        }

        gameOverPanel = new GameOverPanel(
                game.getScore(),
                this::restartGame,
                this::returnToMenu
        );

        mainContainer.add(gameOverPanel, "GAME_OVER");

        cardLayout.show(mainContainer, "GAME_OVER");

        mainContainer.revalidate();
        mainContainer.repaint();
    }

    private void returnToMenu() {

        if (timer != null) {
            timer.stop();
        }

        cardLayout.show(mainContainer, "MENU");
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new GameWindow();
        });
    }
}
