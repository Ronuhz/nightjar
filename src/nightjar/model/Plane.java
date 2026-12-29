package nightjar.model;

public class Plane {
    private String callsign;
    private double x;
    private double y;
    private int heading;
    private int altitude;

    public Plane(String callsign, double x, double y, int heading, int altitude) {
        this.callsign = callsign;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.altitude = altitude;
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
}
