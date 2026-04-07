/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trongame;

import java.sql.*;
import java.util.ArrayList;
/**
 *
 * @author Totu-vostro-5640
 */
public class DBManager {
    private static final String DB_URL = "jdbc:sqlite:tron.db";

    /**
     * Creates the highscores table if missing.
     */
    public static void initialize() {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            String sql = """
                CREATE TABLE IF NOT EXISTS highscores(
                    name TEXT PRIMARY KEY,
                    wins INTEGER NOT NULL
                );
                """;
            conn.createStatement().execute(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Increases win count for a player.
     * Inserts new row if player not in DB.
     */
    /**
     * 
     * @param name 
     */
    public static void addWin(String name) {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {

            PreparedStatement select =
                conn.prepareStatement("SELECT wins FROM highscores WHERE name = ?");

            select.setString(1, name);
            ResultSet rs = select.executeQuery();

            if (rs.next()) {
                int newWins = rs.getInt("wins") + 1;
                PreparedStatement update =
                    conn.prepareStatement("UPDATE highscores SET wins=? WHERE name=?");
                update.setInt(1, newWins);
                update.setString(2, name);
                update.executeUpdate();
            } else {
                PreparedStatement insert =
                    conn.prepareStatement("INSERT INTO highscores(name, wins) VALUES (?,?)");

                insert.setString(1, name);
                insert.setInt(2, 1);
                insert.executeUpdate();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * 
     * @return 
     */
    public static ArrayList<String> getTop10() {
        ArrayList<String> list = new ArrayList<>();

        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            ResultSet rs = conn.createStatement().executeQuery("""
                SELECT name, wins
                FROM highscores
                ORDER BY wins DESC
                LIMIT 10;
                """);

            while (rs.next()) {
                list.add(rs.getString("name") + " - " + rs.getInt("wins"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
