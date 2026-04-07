package trongame;

import java.awt.Color;

/**
 * Represents a TRON player with position, direction, speed and color.
 */
public class Player {

    private int x, y;
    private Direction direction;
    private final int speed = 4;
    private Color trailColor;
    private String name;

    /**
     * Creates a new player.
     * @param x starting x position
     * @param y starting y position
     * @param dir starting direction
     * @param color initial trail color
     * @param name player name
     */
    public Player(int x, int y, Direction dir, Color color, String name) {
        this.x = x;
        this.y = y;
        this.direction = dir;
        this.trailColor = color;
        this.name = name;
    }

    /**
     * Moves the player one step based on current direction.
     */
    public void move() {
        switch (direction) {
            case UP -> y -= speed;
            case DOWN -> y += speed;
            case LEFT -> x -= speed;
            case RIGHT -> x += speed;
        }
    }

    // Getters and setters
    public int getX() { return x; }
    public int getY() { return y; }
    public Direction getDirection() { return direction; }
    public void setDirection(Direction d) { this.direction = d; }
    public Color getTrailColor() { return trailColor; }
    public void setTrailColor(Color c) { trailColor = c; }
    public String getName() { return name; }
}
