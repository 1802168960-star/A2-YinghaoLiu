/**
 * Contract for park objects that staff can inspect.
 */
public interface Inspectable {
    String getName();

    void beginInspection();

    void recordInspectionResult(String result);

    void finishInspection();

    boolean isInspectionInProgress();

    String getLastInspectionResult();
}
