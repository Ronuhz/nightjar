package nightjar.ui;

import nightjar.engine.GameEngine;
import nightjar.model.Plane;

import javax.swing.*;
import java.awt.*;

public class SidePanel extends JPanel {
    private final JLabel callsignLabel = new JLabel("Select a plane");
    private final JSpinner headingSpinner = new JSpinner(
            new SpinnerNumberModel(0, -5, 364, 5));
    private final JSpinner altitudeSpinner = new JSpinner(
            new SpinnerNumberModel(3000, 1000, 6000, 500));
    private final JSpinner speedSpinner = new JSpinner(
            new SpinnerNumberModel(250, 150, 300, 10));
    private final JButton landButton = new JButton("Land");
    private final JLabel landingLabel = new JLabel(" ");

    public SidePanel(GameEngine gameEngine) {
        setPreferredSize(new Dimension(200, 0));
        setBorder(BorderFactory.createEmptyBorder(40, 10, 10, 10));

        headingSpinner.addChangeListener(e -> setHeading(getHeading()));

        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> gameEngine.sendOrder(
                (int) headingSpinner.getValue(), (int) altitudeSpinner.getValue(), (int) speedSpinner.getValue()));

        JPanel form = new JPanel(new GridLayout(0, 1, 0, 8));
        form.add(callsignLabel);
        form.add(new JLabel("Heading (°)"));
        form.add(headingSpinner);
        form.add(new JLabel("Altitude (ft)"));
        form.add(altitudeSpinner);
        form.add(new JLabel("Speed (kt)"));
        form.add(speedSpinner);
        form.add(sendButton);
        form.add(landButton);
        form.add(landingLabel);
        add(form);
    }

    public void showLandingProblem(String problem) {
        landButton.setEnabled(problem.isEmpty());
        if (problem.isEmpty()) {
            landingLabel.setText("Ready");
        } else {
            landingLabel.setText(problem);
        }
    }

    public void showPlane(Plane plane) {
        callsignLabel.setText(plane.getCallsign());
        setHeading(plane.getTargetHeading());
        altitudeSpinner.setValue((int) Math.round(plane.getTargetAltitude()));
        speedSpinner.setValue((int) Math.round(plane.getTargetSpeed()));
    }

    public int getHeading() {
        return (int) headingSpinner.getValue();
    }

    public void setHeading(double heading) {
        headingSpinner.setValue(((int) Math.round(heading) + 360) % 360);
    }
}
