package nightjar.ui;

import nightjar.engine.GameEngine;
import nightjar.model.Plane;
import nightjar.model.Runway;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class RadarPanel extends JPanel {
    private static final double RADAR_RADIUS = 40; // km
    private static final int TICK_MS = 40;
    private static final int HEADING_LINE_LENGTH = 80;

    private final GameEngine gameEngine;
    private final SidePanel sidePanel;

    public RadarPanel(GameEngine gameEngine, SidePanel sidePanel) {
        this.gameEngine = gameEngine;
        this.sidePanel = sidePanel;

        setBackground(Color.DARK_GRAY);

        Timer timer = new Timer(TICK_MS, _ -> {
            gameEngine.update(TICK_MS / 1000.0);
            sidePanel.showLandingProblem(gameEngine.getLandingProblem());

            // kep frissitese
            repaint();
        });
        timer.start();

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
        });
    }

    private void handleClick(int mouseX, int mouseY) {
        Plane clickedPlane = findPlaneAt(mouseX, mouseY);
        Plane selectedPlane = gameEngine.getSelectedPlane();

        if (clickedPlane != null) {
            // gepre lett kattintva
            gameEngine.setSelectedPlane(clickedPlane);
            sidePanel.showPlane(clickedPlane);
        } else if (selectedPlane != null) {
            // ures helyere lett kattinva ahova a gep kell repuljon
            sidePanel.setHeading(getHeadingTo(selectedPlane, mouseX, mouseY));
        }
    }

    // merre van a kattintas a geptol
    private double getHeadingTo(Plane plane, int mouseX, int mouseY) {
        double dx = mouseX - toScreenX(plane.getX());
        double dy = toScreenY(plane.getY()) - mouseY;
        double degrees = Math.toDegrees(Math.atan2(dx, dy));
        return (degrees + 360) % 360;
    }

    // melyik gepre lett kattintva
    private Plane findPlaneAt(double mouseX, double mouseY) {
        for (Plane plane : gameEngine.getPlanes()) {
            double dx = mouseX - toScreenX(plane.getX());
            double dy = mouseY - toScreenY(plane.getY());

            // thresholdon belul?
            if (Math.hypot(dx, dy) < 20) {
                return plane;
            }
        }

        return null;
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

        drawRunway(g);
        drawHeadingLine(g);

        for (Plane plane : gameEngine.getPlanes()) {
            drawPlane(g, plane);
        }
    }

    private void drawRunway(Graphics g) {
        Runway runway = gameEngine.getRunway();
        int westX = toScreenX(runway.getWestX());
        int westY = toScreenY(runway.getWestY());
        int eastX = toScreenX(runway.getEastX());
        int eastY = toScreenY(runway.getEastY());

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(Color.LIGHT_GRAY);
        g2.setStroke(new BasicStroke(6));
        g2.drawLine(westX, westY, eastX, eastY);
        g2.drawString("07", westX - 24, westY + 5);
        g2.drawString("25", eastX + 10, eastY + 5);
        g2.dispose();
    }

    private void drawHeadingLine(Graphics g) {
        Plane plane = gameEngine.getSelectedPlane();
        if (plane == null) {
            return;
        }

        int startX = toScreenX(plane.getX());
        int startY = toScreenY(plane.getY());
        double angle = Math.toRadians(sidePanel.getHeading());
        int endX = (int) (startX + Math.sin(angle) * HEADING_LINE_LENGTH);
        int endY = (int) (startY - Math.cos(angle) * HEADING_LINE_LENGTH);

        Graphics2D g2 = (Graphics2D) g.create();
        g2.setColor(Color.YELLOW);
        g2.setStroke(new BasicStroke(1, BasicStroke.CAP_BUTT, BasicStroke.JOIN_MITER, 10, new float[] {6, 6}, 0));
        g2.drawLine(startX, startY, endX, endY);
        g2.dispose();
    }

    private void drawPlane(Graphics g, Plane plane) {
        // minden repcsi km -> pixel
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

        // gep infok
        g.drawString(plane.getCallsign(), px + 17, py);
        g.drawString(Math.round(plane.getAltitude()) + " ft", px + 17, py + 14);
        g.drawString(Math.round(plane.getSpeed()) + " kt", px + 17, py + 28);

        // cooldown
        if (plane.isLocked()) {
            int angle = (int) Math.round(360 * plane.getCooldownRatio());
            g.drawArc(px - 14, py - 14, 28, 28, 90, angle);
        }
    }
}
