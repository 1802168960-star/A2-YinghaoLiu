/**
 * A toilet facility that can be inspected but is not an attraction.
 */
public class Toilet implements Inspectable {
    private final String name;
    private boolean inspectionInProgress;
    private String lastInspectionResult = "No inspection yet.";

    /**
     * Creates a toilet with the given name.
     */
    public Toilet(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Toilet name cannot be blank.");
        }
        this.name = name.trim();
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void beginInspection() {
        inspectionInProgress = true;
    }

    @Override
    public void recordInspectionResult(String result) {
        if (result == null || result.trim().isEmpty()) {
            throw new IllegalArgumentException("Inspection result cannot be blank.");
        }
        lastInspectionResult = result.trim();
    }

    @Override
    public void finishInspection() {
        inspectionInProgress = false;
    }

    @Override
    public boolean isInspectionInProgress() {
        return inspectionInProgress;
    }

    @Override
    public String getLastInspectionResult() {
        return lastInspectionResult;
    }

    @Override
    public String toString() {
        return "Toilet | Name: " + name + " | Inspection: "
                + (inspectionInProgress ? "in progress" : lastInspectionResult);
    }
}
