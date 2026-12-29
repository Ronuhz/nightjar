package nightjar.ui;

import nightjar.engine.GameEngine;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        super("Project: Nightjar");
        setBounds(0, 0, 1200, 820);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getRootPane().putClientProperty("apple.awt.fullWindowContent", true);
        getRootPane().putClientProperty("apple.awt.transparentTitleBar", true);
        getRootPane().putClientProperty("apple.awt.windowTitleVisible", false);
        setResizable(false);

        GameEngine gameEngine = new GameEngine();
        add(new RadarPanel(gameEngine), BorderLayout.CENTER);
        add(new SidePanel(gameEngine), BorderLayout.EAST);
    }
}
