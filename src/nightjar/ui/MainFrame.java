package nightjar.ui;

import javax.swing.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        super("Project: Nightjar");
        setBounds(0, 0, 1200, 820);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        add(new RadarPanel());
    }
}
