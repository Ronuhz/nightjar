package nightjar.model;

public class Plane {
    private static final double TURN_RATE = 10;

    private String callsign;
    private double x;
    private double y;
    private double heading;
    private double targetHeading;
    private int altitude;
    private double speed;

    public Plane(String callsign, double x, double y, double heading, int altitude, double speed) {
        this.callsign = callsign;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.targetHeading = heading;
        this.altitude = altitude;
        this.speed = speed;
    }

    private void turn(double seconds) {
        // merre es mennyit fordulunk, rovidebb iranyt veve
        double difference = targetHeading - heading;
        if (difference > 180) {
            difference -= 360;
        } else if (difference < -180) {
            difference += 360;
        }

        double step = TURN_RATE * seconds;

        if (Math.abs(difference) <= step) {
            heading = targetHeading;
        } else if (difference > 0) {
            heading += step;
        } else {
            heading -= step;
        }

        // heading mindig 0-359
        heading = (heading + 360) % 360;
    }

    public void move(double seconds) {
        turn(seconds);

        double distance = speed * seconds;
        x += distance * Math.sin(Math.toRadians(heading));
        y += distance * Math.cos(Math.toRadians(heading));
    }

    public void setTargetHeading(double targetHeading) {
        this.targetHeading = targetHeading;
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

    public double getHeading() {
        return heading;
    }

    public int getAltitude() {
        return altitude;
    }

    public double getSpeed() {
        return speed;
    }
}
