/**
 * A show that runs even when nobody is waiting.
 */
public class Show extends Attraction {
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
