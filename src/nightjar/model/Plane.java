package nightjar.model;

public class Plane {
    private String callsign;
    private int x;
    private int y;
    private int heading;
    private int altitude;

    public Plane(String callsign, int x, int y, int heading, int altitude) {
        this.callsign = callsign;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.altitude = altitude;
    }

    public String getCallsign() {
        return callsign;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHeading() {
        return heading;
    }

    public int getAltitude() {
        return altitude;
    }
}
