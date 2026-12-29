package nightjar.ui;

import nightjar.engine.GameEngine;
import nightjar.model.Plane;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RadarPanel extends JPanel {
    private static final double RADAR_RADIUS = 40; // km
    private static final int TICK_MS = 40;

    private final GameEngine gameEngine;

    public RadarPanel(GameEngine gameEngine) {
        this.gameEngine = gameEngine;

        setBackground(Color.DARK_GRAY);

        Timer timer = new Timer(TICK_MS, e -> {
            gameEngine.update(TICK_MS / 1000.0);
            repaint();
        });
        timer.start();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                selectPlaneAt(e.getX(), e.getY());
            }
        });
    }

    private void selectPlaneAt(double mouseX, double mouseY) {
        gameEngine.setSelectedPlane(null);
        for (Plane plane : gameEngine.getPlanes()) {
            double dx = mouseX - toScreenX(plane.getX());
            double dy = mouseY - toScreenY(plane.getY());

            if (Math.hypot(dx, dy) < 20) {
                gameEngine.setSelectedPlane(plane);
            }
        }
    }

    private double getScale() {
        return Math.min(getWidth(), getHeight()) / 2.0 / RADAR_RADIUS;
    }

    private int toScreenX(double x) {
        return (int) (getWidth() / 2.0 + x * getScale());
    }

    private int toScreenY(double y) {
        return (int) (getHeight() / 2.0 - y * getScale());
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Plane plane : gameEngine.getPlanes()) {
            drawPlane(g, plane);
        }
    }

    private void drawPlane(Graphics g, Plane plane) {
        // minden repcsi km -> pixel
        double scale = getScale();
        int px = toScreenX(plane.getX());
        int py = toScreenY(plane.getY());

        // repcsi az alapjan h kivan-e valasztva
        if (plane == gameEngine.getSelectedPlane()) {
            g.setColor(Color.YELLOW);
        } else {
            g.setColor(Color.WHITE);
        }

        Graphics2D g2 = (Graphics2D) g.create();
        g2.translate(px, py);
        g2.rotate(Math.toRadians(plane.getHeading()));

        // haromszog
        int[] xs = {0, -5, 5};
        int[] ys = {-9, 6, 6};
        g2.fillPolygon(xs, ys, 3);
        g2.dispose();

        g.drawString(plane.getCallsign(), px + 17, py);
    }
}
