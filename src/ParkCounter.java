/**
 * Safely accumulates the number of visitors served by concurrent tasks.
 */
public class ParkCounter {
    private int totalVisitorsServed;

    public synchronized void addServedVisitors(int amount) {
        if (amount > 0) {
            totalVisitorsServed += amount;
        }
    }

    public synchronized int getTotalVisitorsServed() {
        return totalVisitorsServed;
    }
}
