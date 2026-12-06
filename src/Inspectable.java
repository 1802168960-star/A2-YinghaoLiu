/**
 * Contract for park objects that staff can inspect.
 */
public interface Inspectable {
    /**
     * Returns the name shown in inspection messages.
     */
    String getName();

    /**
     * Starts an inspection.
     */
    void beginInspection();

    /**
     * Records the inspection result.
     */
    void recordInspectionResult(String result);

    /**
     * Finishes the current inspection.
     */
    void finishInspection();

    /**
     * Returns true while an inspection is in progress.
     */
    boolean isInspectionInProgress();

    /**
     * Returns the last recorded inspection result.
     */
    String getLastInspectionResult();
}
