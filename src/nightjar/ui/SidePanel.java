package nightjar.ui;

import nightjar.engine.GameEngine;

import javax.swing.*;
import java.awt.*;

public class SidePanel extends JPanel {
    private final JLabel callsignLabel = new JLabel("Select a plane");
    private final JSpinner headingSpinner = new JSpinner(
            new SpinnerNumberModel(0, 0, 359, 5));
    private final JSpinner altitudeSpinner = new JSpinner(
            new SpinnerNumberModel(3000, 1000, 6000, 500));

    public SidePanel(GameEngine gameEngine) {
        setPreferredSize(new Dimension(200, 0));
        setBorder(BorderFactory.createEmptyBorder(40, 10, 10, 10));

        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> gameEngine.sendOrder(
                (int) headingSpinner.getValue(), (int) altitudeSpinner.getValue()));

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 8));
        form.add(callsignLabel);
        form.add(new JLabel("Heading (°)"));
        form.add(headingSpinner);
        form.add(new JLabel("Altitude (ft)"));
        form.add(altitudeSpinner);
        form.add(sendButton);
        add(form);
    }
}
