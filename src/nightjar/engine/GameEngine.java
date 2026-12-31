package nightjar.engine;

import nightjar.model.Plane;
import nightjar.model.Runway;

import java.util.ArrayList;
import java.util.List;

public class GameEngine {
    private final List<Plane> planes;
    private Plane selectedPlane;
    private final Runway runway;

    public GameEngine() {
        planes = new ArrayList<>();
        runway = new Runway(0, 0, 6, 70);

        planes.add(new Plane("WZZ412", -20, 10, 90, 3000, 250));
        planes.add(new Plane("ROT318", 15, 25, 200, 2000, 250));
        planes.add(new Plane("DLH527", 10, -20, 320, 4000, 250));
    }

    public void update(double seconds) {
        for (Plane plane : planes) {
            plane.move(seconds);
        }
    }

    public String getLandingProblem() {
        if (selectedPlane == null) {
            return "No plane";
        }

        return runway.getLandingProblem(selectedPlane);
    }

    public void sendOrder(double heading, double altitude, double speed) {
        if (selectedPlane != null && !selectedPlane.isLocked()) {
            selectedPlane.setTargetHeading(heading);
            selectedPlane.setTargetAltitude(altitude);
            selectedPlane.setTargetSpeed(speed);
            selectedPlane.startCooldown();
        }
    }

    public Runway getRunway() {
        return runway;
    }

    public List<Plane> getPlanes() {
        return planes;
    }

    public Plane getSelectedPlane() {
        return selectedPlane;
    }

    public void setSelectedPlane(Plane selectedPlane) {
        this.selectedPlane = selectedPlane;
    }
}
