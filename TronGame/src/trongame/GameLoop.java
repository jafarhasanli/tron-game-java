/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trongame;
import javax.swing.Timer;

/**
 *
 * @author Totu-vostro-5640
 */
public class GameLoop {
    private final Timer timer;

    /**
     * 
     * @param delayMs
     * @param callback 
     */
    public GameLoop(int delayMs, Runnable callback) {
        timer = new Timer(delayMs, e -> callback.run());
    }

    /** Starts the game loop. */
    public void start() { timer.start(); }

    /** Stops the game loop. */
    public void stop() { timer.stop(); }

    /**
     * 
     * @return 
     */
    public boolean isRunning() { return timer.isRunning(); }
}
