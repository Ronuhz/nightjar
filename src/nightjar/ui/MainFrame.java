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
        SidePanel sidePanel = new SidePanel(gameEngine);
        add(new RadarPanel(gameEngine, sidePanel), BorderLayout.CENTER);
        add(sidePanel, BorderLayout.EAST);
    }
}
