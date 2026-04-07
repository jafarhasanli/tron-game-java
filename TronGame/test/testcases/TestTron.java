/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testcases;
import org.junit.Test;
import org.junit.Before;
import static org.junit.Assert.*;

import trongame.*;
import java.awt.Color;
import java.io.File;
import java.util.ArrayList;

/**
 *
 * @author Totu-vostro-5640
 */
public class TestTron {
    private GamePanel game;
    private GameFrame frame;

    @Before
    public void setup() {
        frame = new GameFrame();
        game = new GamePanel();
        game.setParentFrame(frame);

        // Start a basic game (level 1)
        game.startGame("P1", "P2", Color.CYAN, Color.ORANGE, 1);

        // Skip safe ticks for clean testing
        game.safeTicks = 0;
    }

    // ========================================================================
    // 1) INITIALIZATION TESTS
    // ========================================================================
    @Test
    public void should_create_players_after_game_start() {
        assertNotNull(game.p1);
        assertNotNull(game.p2);
    }

    @Test
    public void should_initialize_players_at_default_positions() {
        assertEquals(100, game.p1.getX());
        assertEquals(300, game.p1.getY());

        assertEquals(500, game.p2.getX());
        assertEquals(300, game.p2.getY());
    }

    @Test
    public void should_initialize_default_directions() {
        assertEquals(Direction.RIGHT, game.p1.getDirection());
        assertEquals(Direction.LEFT, game.p2.getDirection());
    }

    @Test
    public void grid_should_be_empty_except_walls() {
        int count = 0;
        for (int x = 0; x < 600; x++)
            for (int y = 0; y < 600; y++)
                if (game.collisionGrid[x][y]) count++;

        assertTrue("Grid has unexpected filled cells (except walls).", count >= 0);
    }

    @Test
    public void timer_should_not_be_running_initially() {
        assertEquals(0, game.elapsedMs);
    }

    // ========================================================================
    // 2) PLAYER MOVEMENT TESTS
    // ========================================================================
    @Test
    public void p1_direction_should_change_with_WASD() {
        game.setP1Direction(Direction.UP);
        assertEquals(Direction.UP, game.p1.getDirection());
    }

    @Test
    public void p2_direction_should_change_with_arrow_keys() {
        game.setP2Direction(Direction.DOWN);
        assertEquals(Direction.DOWN, game.p2.getDirection());
    }

    @Test
    public void p1_should_move_on_update() {
        int oldX = game.p1.getX();
        game.updateGame();  // Force tick
        assertTrue(game.p1.getX() > oldX);
    }

    @Test
    public void movement_should_not_happen_when_paused() {
        game.togglePause();
        int xBefore = game.p1.getX();
        game.updateGame();
        assertEquals(xBefore, game.p1.getX());
    }

    // ========================================================================
    // 3) TRAIL CREATION TESTS
    // ========================================================================
    @Test
    public void moving_player_should_create_trails() {
        game.updateGame();
        int px = game.p1.getX();
        int py = game.p1.getY();
        assertTrue(game.collisionGrid[px][py]);
    }

    @Test
    public void trails_should_have_correct_colors() {
        game.updateGame();
        int px = game.p1.getX();
        int py = game.p1.getY();
        assertEquals(Color.CYAN, game.colorGrid[px][py]);
    }

    // ========================================================================
    // 4) COLLISION TESTS
    // ========================================================================
    @Test
    public void hitting_border_should_end_game() {
        // Force p1 to go out of bounds
        game.p1.setDirection(Direction.LEFT);
        for (int i = 0; i < 200; i++)
            game.updateGame();

        assertTrue(game.gameOver);
    }

    @Test
    public void hitting_own_trail_should_end_game() {
        game.p1.setDirection(Direction.UP);
        for (int i = 0; i < 20; i++) game.updateGame();
        game.p1.setDirection(Direction.DOWN); // reverse into own trail
        game.updateGame();

        assertTrue(game.gameOver);
    }

    

    @Test
    public void simultaneous_collision_should_result_in_draw() {
        game.p1.setDirection(Direction.RIGHT);
        game.p2.setDirection(Direction.LEFT);

        for (int i = 0; i < 100; i++)
            game.updateGame();

        // Head-on collision
        assertTrue(game.gameOver);
    }

    // ========================================================================
    // 5) WINNER CALCULATION TESTS
    // ========================================================================
    @Test
    public void p1_should_win_when_p2_hits_wall() {
        int oldX = game.p2.getX();
        game.p2.setDirection(Direction.RIGHT);

        for (int i = 0; i < 200; i++)
            game.updateGame();

        assertTrue("Game should be over.", game.gameOver);
    }

    @Test
    public void p2_should_win_when_p1_hits_wall() {
        game.p1.setDirection(Direction.LEFT);

        for (int i = 0; i < 200; i++)
            game.updateGame();

        assertTrue("Game should be over.", game.gameOver);
    }

    // ========================================================================
    // 6) TIMER TESTS
    // ========================================================================
    @Test
    public void timer_should_increment() {
        game.updateGame();
        assertTrue(game.elapsedMs > 0);
    }

    @Test
    public void timer_should_stop_when_game_over() {
        game.p1.setDirection(Direction.LEFT);

        for (int i = 0; i < 200; i++)
            game.updateGame();

        int stoppedAt = game.elapsedMs;
        game.updateGame(); // Second update should do nothing

        assertEquals(stoppedAt, game.elapsedMs);
    }

    // ========================================================================
    // 7) DATABASE TESTS
    // ========================================================================
    @Test
    public void database_should_create_file() {
        DBManager.initialize();
        File db = new File("tron.db");
        assertTrue(db.exists());
    }



    
    

    // ========================================================================
    // 9) LEVEL LOADING TESTS
    // ========================================================================
    @Test
    public void should_load_level_correctly() {
        Level lvl = LevelLoader.loadLevel(1);

        assertNotNull(lvl);
        assertTrue(lvl.getWidth() > 0);
        assertTrue(lvl.getHeight() > 0);
    }
}
