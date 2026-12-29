package nightjar.model;

public class Plane {
    private static final double TURN_RATE = 10;
    private static final double CLIMB_RATE = 100;
    private static final double ACCELERATION = 10;
    private static final double KNOT_TO_KM_PER_SECOND = 0.0012;
    private static final double COOLDOWN_SECONDS = 3.0;

    private String callsign;

    private double x;
    private double y;

    private double heading;
    private double targetHeading;

    private double altitude;
    private double targetAltitude;

    private double speed;
    private double targetSpeed;

    // mennyi cooldown maradt meg
    private double cooldown;

    public Plane(String callsign, double x, double y, double heading, double altitude, double speed) {
        this.callsign = callsign;
        this.x = x;
        this.y = y;
        this.heading = heading;
        this.targetHeading = heading;
        this.altitude = altitude;
        this.targetAltitude = altitude;
        this.speed = speed;
        this.targetSpeed = speed;
    }

    // egy lepes egy cel ertek fele
    private double approach(double current, double target, double step) {
        if (Math.abs(target - current) <= step) {
            return target;
        } else if (target > current) {
            return current + step;
        } else {
            return current - step;
        }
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

        cooldown = Math.max(0, cooldown - seconds);

        altitude = approach(altitude, targetAltitude, CLIMB_RATE * seconds);
        speed = approach(speed, targetSpeed, ACCELERATION * seconds);

        double distance = speed * KNOT_TO_KM_PER_SECOND * seconds;
        x += distance * Math.sin(Math.toRadians(heading));
        y += distance * Math.cos(Math.toRadians(heading));
    }

    public void startCooldown() {
        cooldown = COOLDOWN_SECONDS;
    }

    public boolean isLocked() {
        return cooldown > 0;
    }

    public double getCooldownRatio() {
        return cooldown / COOLDOWN_SECONDS;
    }

    public void setTargetSpeed(double targetSpeed) {
        this.targetSpeed = targetSpeed;
    }

    public void setTargetAltitude(double targetAltitude) {
        this.targetAltitude = targetAltitude;
    }

    public void setTargetHeading(double targetHeading) {
        this.targetHeading = targetHeading;
    }

    public double getTargetSpeed() {
        return targetSpeed;
    }

    public double getTargetHeading() {
        return targetHeading;
    }

    public double getTargetAltitude() {
        return targetAltitude;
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

    public double getAltitude() {
        return altitude;
    }

    public double getSpeed() {
        return speed;
    }
}
