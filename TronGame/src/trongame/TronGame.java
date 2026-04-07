/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package trongame;

/**
 *
 * @author Totu-vostro-5640
 */
public class TronGame {

    /**
     * @param args the command line arguments
     */
    /**
     * Launches the game by opening the GameFrame window.
     */
    public static void main(String[] args) {

        // Ensure the UI looks consistent across platforms
        try {
            javax.swing.UIManager.setLookAndFeel(
                javax.swing.UIManager.getSystemLookAndFeelClassName()
            );
        } catch (Exception e) {
            // Ignore if Look and Feel cannot be set
        }

        // Start Swing on Event Dispatch Thread
        java.awt.EventQueue.invokeLater(() -> {
            GameFrame frame = new GameFrame();
            frame.setLocationRelativeTo(null); // Center window
            frame.setVisible(true);
        });
    }
    
}
