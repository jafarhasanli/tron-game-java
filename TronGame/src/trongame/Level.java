/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trongame;

/**
 *
 * @author Totu-vostro-5640
 */
import java.awt.Rectangle;
import java.util.ArrayList;

/**
 * Represents a Tron level with width, height, and obstacle walls.
 * Loaded from a text file by LevelLoader.
 */
public class Level {

    private final int width;
    private final int height;
    private final ArrayList<Rectangle> walls;

    /**
     * 
     * @param width
     * @param height
     * @param walls 
     */
    public Level(int width, int height, ArrayList<Rectangle> walls) {
        this.width = width;
        this.height = height;
        this.walls = walls;
    }

    /**
     * 
     * @return 
     */
    public int getWidth() { return width; }

    /**
     * 
     * @return 
     */
    public int getHeight() { return height; }

    /**
     * 
     * @return 
     */
    public ArrayList<Rectangle> getWalls() { return walls; }
}
