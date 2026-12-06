/**
 * Runs a fixed number of cycles for one attraction.
 */
public class CycleTask implements Runnable {
    private final Attraction attraction;
    private final int cycleCount;
    private final ParkCounter counter;

    /**
     * Creates a task for one attraction.
     *
     * @param attraction attraction to run
     * @param cycleCount number of cycles to run
     * @param counter shared park-wide counter
     */
    public CycleTask(Attraction attraction, int cycleCount, ParkCounter counter) {
        if (attraction == null || counter == null || cycleCount <= 0) {
            throw new IllegalArgumentException("Valid task settings are required.");
        }
        this.attraction = attraction;
        this.cycleCount = cycleCount;
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < cycleCount; i++) {
            int served = attraction.runCycle();
            counter.addServedVisitors(served);
            try {
                Thread.sleep(100);
            } catch (InterruptedException exception) {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}
