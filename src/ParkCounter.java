/**
 * Safely accumulates the number of visitors served by concurrent tasks.
 */
public class ParkCounter {
    private int totalVisitorsServed;

    /**
     * Adds a positive served count safely.
     */
    public synchronized void addServedVisitors(int amount) {
        if (amount > 0) {
            totalVisitorsServed += amount;
        }
    }

    /**
     * Returns the current park-wide total.
     */
    public synchronized int getTotalVisitorsServed() {
        return totalVisitorsServed;
    }
}
