/**
 * A ride that runs only when someone is waiting.
 */
public class Ride extends Attraction implements Inspectable {
    private boolean inspectionInProgress;
    private String lastInspectionResult = "No inspection yet.";

    /**
     * Creates a ride with the given capacity.
     */
    public Ride(String id, String name, int maxVisitorsPerCycle) {
        super(id, name, maxVisitorsPerCycle);
    }

    @Override
    public String getAttractionType() {
        return "Ride";
    }

    @Override
    protected boolean canRunCycle() {
        return hasWaitingVisitors();
    }

    @Override
    protected boolean isClosedForInspection() {
        return inspectionInProgress;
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
        return super.toString() + " | Inspection: "
                + (inspectionInProgress ? "in progress" : lastInspectionResult);
    }
}
