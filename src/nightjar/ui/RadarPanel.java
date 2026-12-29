package nightjar.ui;

import nightjar.model.Plane;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class RadarPanel extends JPanel {
    private static final double RADAR_RADIUS = 40; // km
    private List<Plane> planes;

    public RadarPanel() {
        setBackground(Color.DARK_GRAY);

        planes = new ArrayList<>();

        planes.add(new Plane("WZZ412", -20, 10, 90, 3000));
        planes.add(new Plane("ROT318", 15, 25, 200, 2000));
        planes.add(new Plane("DLH527", 10, -20, 320, 4000));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Plane plane : planes) {
            drawPlane(g, plane);
        }
    }

    private void drawPlane(Graphics g, Plane plane) {
        // minden repcsi km -> pixel
        double scale = Math.min(getWidth(), getHeight()) / 2.0 / RADAR_RADIUS;
        int px = (int) (getWidth() / 2.0 + plane.getX() * scale);
        int py = (int) (getHeight() / 2.0 - plane.getY() * scale);

        g.setColor(Color.WHITE);

        // haromszog
        int[] xs = {px, px - 7, px + 7};
        int[] ys = {py - 7, py + 7, py + 7};
        g.fillPolygon(xs, ys, 3);

        g.drawString(plane.getCallsign(), px + 17, py);
    }
}
