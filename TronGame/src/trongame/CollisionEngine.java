/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trongame;
import java.awt.Rectangle;

/**
 *
 * @author Totu-vostro-5640
 */
public class CollisionEngine {
    /**
     * Checks if the player hits the border.
     */
    /**
     * 
     * @param p
     * @param width
     * @param height
     * @return 
     */
    public static boolean hitBorder(Player p, int width, int height) {
        return (p.getX() < 0 || p.getX() >= width ||
                p.getY() < 0 || p.getY() >= height);
    }

    /**
     * Checks if the player hits a trail grid.
     */
    /**
     * 
     * @param p
     * @param grid
     * @return 
     */
    public static boolean hitTrail(Player p, boolean[][] grid) {
        int x = p.getX();
        int y = p.getY();

        if (x < 0 || y < 0 || x >= grid.length || y >= grid[0].length)
            return true;

        return grid[x][y];
    }

    /**
     * Checks collision with walls (level obstacles).
     */
    /**
     * 
     * @param p
     * @param level
     * @return 
     */
    public static boolean hitWall(Player p, Level level) {
        int px = p.getX();
        int py = p.getY();

        for (Rectangle r : level.getWalls()) {
            if (r.contains(px, py))
                return true;
        }
        return false;
    }

    /**
     * Checks head-on collision between 2 players.
     */
    /**
     * 
     * @param p1
     * @param p2
     * @return 
     */
    public static boolean headOn(Player p1, Player p2) {
        return p1.getX() == p2.getX() && p1.getY() == p2.getY();
    }
}
