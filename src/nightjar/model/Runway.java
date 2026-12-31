package nightjar.model;

public class Runway {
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
}
