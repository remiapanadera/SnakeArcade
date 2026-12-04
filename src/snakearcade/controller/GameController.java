
package snakearcade.controller;

import snakearcade.model.Snake;
import snakearcade.model.Food;
import snakearcade.model.GameMode;
import snakearcade.model.Difficulty;

import java.awt.Point;
import java.util.Random;

public class GameController {

    public static final int BOARD_WIDTH = 30;
    public static final int BOARD_HEIGHT = 20;

    private Snake snake;
    private Food food;
    private GameMode gameMode;
    private Difficulty difficulty;

    private int score;
    private int foodEaten;

    private int directionX;
    private int directionY;

    private boolean gameOver;
    private boolean paused;

    // Countdown information
    private int remainingTimeSeconds;
    private long lastTimeUpdateMillis;

    private final Random random;

    public GameController(GameMode gameMode, Difficulty difficulty) {
    this.gameMode = gameMode;
    this.difficulty = difficulty;
    this.random = new Random();
    startGame();
    }

    // Start or restart the game
    public void startGame() {

        snake = new Snake(10, 10);

        score = 0;
        foodEaten = 0;

        directionX = 1;
        directionY = 0;

        gameOver = false;
        paused = false;

        // Set countdown based on selected mode
        remainingTimeSeconds = gameMode.getTimeLimitSeconds();

        lastTimeUpdateMillis = System.currentTimeMillis();

        generateFood();
    }

    // Generate food at a random position
    public void generateFood() {

        int x;
        int y;

        do {
            x = random.nextInt(BOARD_WIDTH);
            y = random.nextInt(BOARD_HEIGHT);

        } while (isSnakeAt(x, y));

        food = new Food(x, y);
    }

    // Check whether a position contains the snake
    private boolean isSnakeAt(int x, int y) {

        for (Point point : snake.getBody()) {

            if (point.x == x && point.y == y) {
                return true;
            }
        }

        return false;
    }

    // Change snake direction
    public void changeDirection(int dx, int dy) {

        if (dx == -directionX && dy == -directionY) {
            return;
        }

        directionX = dx;
        directionY = dy;
    }

    // Update countdown
    private void updateCountdown() {

        // Classic Mode has no time limit
        if (gameMode.getTimeLimitSeconds() <= 0) {
            return;
        }

        long currentTime = System.currentTimeMillis();

        long elapsedMillis =
                currentTime - lastTimeUpdateMillis;

        if (elapsedMillis >= 1000) {

            int elapsedSeconds =
                    (int) (elapsedMillis / 1000);

            remainingTimeSeconds = Math.max(
                    0,
                    remainingTimeSeconds - elapsedSeconds
            );

            lastTimeUpdateMillis += elapsedSeconds * 1000;

            if (remainingTimeSeconds <= 0) {
                gameOver = true;
            }
        }
    }

    // Update game state
    public void update() {

        if (gameOver || paused) {
            return;
        }

        // Update countdown first
        updateCountdown();

        if (gameOver) {
            return;
        }

        Point head = snake.getBody().get(0);

        int newX = head.x + directionX;
        int newY = head.y + directionY;

        // Check wall collision
        if (newX < 0 || newX >= BOARD_WIDTH ||
            newY < 0 || newY >= BOARD_HEIGHT) {

            gameOver = true;
            return;
        }

        // Check whether food is eaten
        boolean ateFood =
                newX == food.getX() &&
                newY == food.getY();

        // Move the snake
        snake.move(directionX, directionY, ateFood);

        // Check self-collision
        if (checkSelfCollision()) {
            gameOver = true;
            return;
        }

        // Update score
        if (ateFood) {

            foodEaten++;

            score = gameMode.calculatePoints(foodEaten);

            generateFood();
        }
    }

    // Check collision with snake body
    private boolean checkSelfCollision() {

        Point head = snake.getBody().get(0);

        for (int i = 1; i < snake.getBody().size(); i++) {

            if (head.equals(snake.getBody().get(i))) {
                return true;
            }
        }

        return false;
    }

    // Pause or resume
    public void togglePause() {

        if (!gameOver) {

            paused = !paused;

            // Reset timestamp so paused time is not counted
            lastTimeUpdateMillis = System.currentTimeMillis();
        }
    }

    // Getters
    public Snake getSnake() {
        return snake;
    }

    public Food getFood() {
        return food;
    }

    public int getScore() {
        return score;
    }

    public int getFoodEaten() {
        return foodEaten;
    }

    public int getRemainingTimeSeconds() {
        return remainingTimeSeconds;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isPaused() {
        return paused;
    }

    public GameMode getGameMode() {
        return gameMode;
    }

    public Difficulty getDifficulty() {
        return difficulty;
    }
}
