/**
 * A show that runs even when nobody is waiting.
 */
public class Show extends Attraction {
    /**
     * Creates a show with the given capacity.
     */
    public Show(String id, String name, int maxVisitorsPerCycle) {
        super(id, name, maxVisitorsPerCycle);
    }

    @Override
    public String getAttractionType() {
        return "Show";
    }

    @Override
    protected boolean canRunCycle() {
        return true;
    }
}
