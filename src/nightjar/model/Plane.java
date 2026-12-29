package nightjar.model;

public class Plane {
    private String callsign;
    private double x;
    private double y;
    private int heading;
    private int altitude;
    private double speed;

    public Plane(String callsign, double x, double y, int heading, int altitude, double speed) {
        this.callsign = callsign;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.altitude = altitude;
        this.speed = speed;
    }

    public String getCallsign() {
        return callsign;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public int getHeading() {
        return heading;
    }

    public int getAltitude() {
        return altitude;
    }

    public double getSpeed() {
        return speed;
    }

    public void move(double seconds) {
        double distance = speed * seconds;
        x += distance * Math.sin(Math.toRadians(heading));
        y += distance * Math.cos(Math.toRadians(heading));
    }
}
