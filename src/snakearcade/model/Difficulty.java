
package snakearcade.model;

public enum Difficulty {

    EASY("Easy", 180),
    MEDIUM("Medium", 140),
    HARD("Hard", 100);

    private final String name;
    private final int speed;

    Difficulty(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    @Override
    public String toString() {
        return name;
    }
}
