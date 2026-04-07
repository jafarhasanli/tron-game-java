/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package trongame;


import java.awt.Color;
import javax.swing.*;
/**
 *
 * @author Totu-vostro-5640
 */
public class StartDialog {
    public static class StartData {
        public String p1Name;
        public String p2Name;
        public Color p1Color;
        public Color p2Color;
        public int levelIndex;
    }

    /**
     * Displays the start dialog and returns the player's choices.
     *
     * @param parent parent frame
     * @return StartData with player names/colors/level or null if cancelled
     */
    public static StartData show(JFrame parent) {

        JTextField p1NameField = new JTextField("Player1");
        JTextField p2NameField = new JTextField("Player2");

        JButton p1ColorBtn = new JButton("Choose...");
        JButton p2ColorBtn = new JButton("Choose...");

        Color[] p1Color = { Color.CYAN };
        Color[] p2Color = { Color.ORANGE };

        p1ColorBtn.addActionListener(e -> {
            Color c = JColorChooser.showDialog(parent, "Player 1 Color", p1Color[0]);
            if (c != null) p1Color[0] = c;
        });

        p2ColorBtn.addActionListener(e -> {
            Color c = JColorChooser.showDialog(parent, "Player 2 Color", p2Color[0]);
            if (c != null) p2Color[0] = c;
        });

        Integer[] levels = {1,2,3,4,5,6,7,8,9,10};
        JComboBox<Integer> levelBox = new JComboBox<>(levels);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Player 1 Name:"));
        panel.add(p1NameField);

        panel.add(new JLabel("Trail Color:"));
        panel.add(p1ColorBtn);

        panel.add(Box.createVerticalStrut(10));

        panel.add(new JLabel("Player 2 Name:"));
        panel.add(p2NameField);

        panel.add(new JLabel("Trail Color:"));
        panel.add(p2ColorBtn);

        panel.add(Box.createVerticalStrut(15));

        panel.add(new JLabel("Select Level (1–10    ):"));
        panel.add(levelBox);

        int result = JOptionPane.showConfirmDialog(
                parent,
                panel,
                "Start New TRON Match",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.PLAIN_MESSAGE);

        if (result != JOptionPane.OK_OPTION)
            return null;

        StartData data = new StartData();
        data.p1Name = p1NameField.getText();
        data.p2Name = p2NameField.getText();
        data.p1Color = p1Color[0];
        data.p2Color = p2Color[0];
        data.levelIndex = (int) levelBox.getSelectedItem();

        return data;
    }
}
