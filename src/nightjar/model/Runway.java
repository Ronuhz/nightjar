package nightjar.model;

public class Runway {
    private static final double MAX_LANDING_DISTANCE = 15; // km
    private static final double MAX_LANDING_ALTITUDE = 2000; // ft
    private static final double MAX_LANDING_SPEED = 180; // kt

    private final double x;
    private final double y;
    private final double length;
    private final double heading;

    public Runway(double x, double y, double length, double heading) {
        this.x = x;
        this.y = y;
        this.length = length;
        this.heading = heading;
    }

    public String getLandingProblem(Plane plane) {
        if (getDistance(plane) > MAX_LANDING_DISTANCE) {
            return "Too far";
        }

        if (plane.getAltitude() > MAX_LANDING_ALTITUDE) {
            return "Too high";
        }

        if (plane.getSpeed() > MAX_LANDING_SPEED) {
            return "Too fast";
        }

        return "";
    }

    public double getWestX() {
        return x - Math.sin(Math.toRadians(heading)) * length / 2;
    }

    public double getWestY() {
        return y - Math.cos(Math.toRadians(heading)) * length / 2;
    }

    public double getEastX() {
        return x + Math.sin(Math.toRadians(heading)) * length / 2;
    }

    public double getEastY() {
        return y + Math.cos(Math.toRadians(heading)) * length / 2;
    }

    // milyen messze van a repcsi
    private double getDistance(Plane plane) {
        double west = Math.hypot(plane.getX() - getWestX(), plane.getY() - getWestY());
        double east = Math.hypot(plane.getX() - getEastX(), plane.getY() - getEastY());
        return Math.min(west, east);
    }
}
