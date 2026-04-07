/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trongame;

import java.awt.Rectangle;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
/**
 *
 * @author Totu-vostro-5640
 */
public class LevelLoader {
    /**
     * Loads a level by index.
     *
     * @param levelIndex number 1–10
     * @return Level object containing size + walls
     */
    public static Level loadLevel(int levelIndex) {
        String filePath = "levels/level" + levelIndex + ".txt";
        int width = 600;
        int height = 600;
        ArrayList<Rectangle> walls = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = br.readLine()) != null) {
                line = line.trim();

                if (line.isEmpty() || line.startsWith("#"))
                    continue;

                String[] parts = line.split("\\s+");

                switch (parts[0]) {

                    case "WIDTH" -> width = Integer.parseInt(parts[1]);
                    case "HEIGHT" -> height = Integer.parseInt(parts[1]);

                    case "WALL" -> {
                        int x1 = Integer.parseInt(parts[1]);
                        int y1 = Integer.parseInt(parts[2]);
                        int x2 = Integer.parseInt(parts[3]);
                        int y2 = Integer.parseInt(parts[4]);

                        // Convert line segment into rectangle
                        int rx = Math.min(x1, x2);
                        int ry = Math.min(y1, y2);
                        int rw = Math.abs(x2 - x1);
                        int rh = Math.abs(y2 - y1);

                        // If wall is a line, give it minimal thickness
                        if (rw == 0) rw = 2;
                        if (rh == 0) rh = 2;

                        walls.add(new Rectangle(rx, ry, rw, rh));
                    }
                }
            }

        } catch (Exception e) {
            System.err.println("Error loading level file: " + filePath);
            e.printStackTrace();
        }

        return new Level(width, height, walls);
    }
}
