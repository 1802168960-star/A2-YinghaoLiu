import java.util.LinkedList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Queue;

/**
 * Stores the shared state and behaviour of every attraction.
 */
public abstract class Attraction {
    private final String id;
    private final String name;
    private final int maxVisitorsPerCycle;
    private final Queue<Visitor> waitingLine;
    private final ArrayList<Visitor> visitHistory;
    private Staff operator;
    private int cyclesRun;

    /**
     * Creates the common attraction state.
     */
    protected Attraction(String id, String name, int maxVisitorsPerCycle) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Attraction ID cannot be empty.");
        }
        for (int i = 0; i < id.length(); i++) {
            char character = id.charAt(i);
            if (character < '0' || character > '9') {
                throw new IllegalArgumentException("Attraction ID must contain numbers only.");
            }
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Attraction name cannot be blank.");
        }
        if (maxVisitorsPerCycle <= 0) {
            throw new IllegalArgumentException("Visitors per cycle must be positive.");
        }

        this.id = id;
        this.name = name.trim();
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
        this.waitingLine = new LinkedList<>();
        this.visitHistory = new ArrayList<>();
    }

    /**
     * Returns the attraction ID.
     */
    public final String getId() {
        return id;
    }

    /**
     * Returns the attraction name.
     */
    public final String getName() {
        return name;
    }

    /**
     * Returns the maximum batch size for one cycle.
     */
    public final int getMaxVisitorsPerCycle() {
        return maxVisitorsPerCycle;
    }

    /**
     * Returns the current operator, or null when none is assigned.
     */
    public final Staff getOperator() {
        return operator;
    }

    /**
     * Returns how many cycles have run.
     */
    public final int getCycleCount() {
        return cyclesRun;
    }

    /**
     * Assigns an operator and reports the result.
     */
    public String assignOperator(Staff staff) {
        if (staff == null) {
            return "WARNING: An operator is required.";
        }
        operator = staff;
        return "SUCCESS: " + staff.getName() + " is now operating " + name + ".";
    }

    /**
     * Removes the current operator.
     */
    public String removeOperator() {
        if (operator == null) {
            return "WARNING: " + name + " has no operator.";
        }
        String oldOperator = operator.getName();
        operator = null;
        return "SUCCESS: " + oldOperator + " was removed from " + name + ".";
    }

    /**
     * Adds a visitor to the back of the waiting line.
     */
    public String addVisitorToLine(Visitor visitor) {
        if (visitor == null) {
            return "WARNING: A visitor is required.";
        }
        waitingLine.offer(visitor);
        return "SUCCESS: " + visitor.getName() + " joined the line for " + name + ".";
    }

    /**
     * Removes the visitor at the front of the waiting line.
     */
    public String removeNextVisitor() {
        Visitor visitor = waitingLine.poll();
        if (visitor == null) {
            return "WARNING: " + name + " has no visitors waiting.";
        }
        return "SUCCESS: " + visitor.getName() + " left the line for " + name + ".";
    }

    /**
     * Returns true when at least one visitor is waiting.
     */
    public final boolean hasWaitingVisitors() {
        return !waitingLine.isEmpty();
    }

    /**
     * Displays the waiting visitors in arrival order.
     */
    public String displayWaitingLine() {
        if (waitingLine.isEmpty()) {
            return "No visitors are waiting for " + name + ".";
        }
        StringBuilder result = new StringBuilder();
        Iterator<Visitor> iterator = waitingLine.iterator();
        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append(visitor.getName()).append(" [").append(visitor.getId()).append("]");
        }
        return result.toString();
    }

    /**
     * Returns a copy of the waiting line for storage and reports.
     */
    public final ArrayList<Visitor> getWaitingLineSnapshot() {
        return new ArrayList<>(waitingLine);
    }

    /**
     * Adds a visitor to the visit history.
     */
    public String recordVisitor(Visitor visitor) {
        if (visitor == null) {
            return "WARNING: A visitor is required.";
        }
        visitHistory.add(visitor);
        return "SUCCESS: " + visitor.getName() + " was recorded in the history for " + name + ".";
    }

    /**
     * Returns true when the visitor appears in the history.
     */
    public final boolean containsVisitor(Visitor visitor) {
        return visitHistory.contains(visitor);
    }

    /**
     * Returns the number of entries in the history.
     */
    public final int getHistoryCount() {
        return visitHistory.size();
    }

    /**
     * Returns a copy of the visit history.
     */
    public final ArrayList<Visitor> getHistorySnapshot() {
        return new ArrayList<>(visitHistory);
    }

    /**
     * Displays the history in service order.
     */
    public String displayHistory() {
        if (visitHistory.isEmpty()) {
            return "No visitors have been served by " + name + ".";
        }
        return formatVisitors(visitHistory);
    }

    /**
     * Displays the history ordered by age.
     */
    public String displayHistoryByAge() {
        ArrayList<Visitor> copy = new ArrayList<>(visitHistory);
        Collections.sort(copy);
        return formatVisitors(copy);
    }

    /**
     * Displays the history by name and then age.
     */
    public String displayHistoryByNameThenAge() {
        ArrayList<Visitor> copy = new ArrayList<>(visitHistory);
        Collections.sort(copy, new VisitorNameAgeComparator());
        return formatVisitors(copy);
    }

    /**
     * Runs one cycle if this attraction is allowed to run.
     *
     * @return the number of visitors served in this cycle
     */
    public int runCycle() {
        if (operator == null) {
            System.out.println("WARNING: " + name + " cannot run without an operator.");
            return 0;
        }
        if (isClosedForInspection()) {
            System.out.println("WARNING: " + name + " is closed for inspection.");
            return 0;
        }
        if (!canRunCycle()) {
            System.out.println("WARNING: " + name + " cannot run this cycle.");
            return 0;
        }

        int batchSize = Math.min(maxVisitorsPerCycle, waitingLine.size());
        ArrayList<Visitor> served = new ArrayList<>();
        for (int i = 0; i < batchSize; i++) {
            Visitor visitor = waitingLine.poll();
            if (visitor != null) {
                visitHistory.add(visitor);
                served.add(visitor);
            }
        }

        cyclesRun++;
        if (served.isEmpty()) {
            System.out.println("SUCCESS: " + getAttractionType() + " " + name
                    + " completed cycle " + cyclesRun + " with an empty house.");
            return 0;
        }

        System.out.println("SUCCESS: " + getAttractionType() + " " + name
                + " served " + served.size() + " visitor(s) in cycle "
                + cyclesRun + ": " + formatVisitors(served) + ".");
        return served.size();
    }

    /**
     * Checks the subclass-specific rule for running a cycle.
     */
    protected abstract boolean canRunCycle();

    /**
     * Returns true while the attraction is closed for inspection.
     */
    protected boolean isClosedForInspection() {
        return false;
    }

    /**
     * Returns the type name used in reports.
     */
    public abstract String getAttractionType();

    /**
     * Restores the cycle count after loading saved data.
     */
    final void restoreCycleCount(int count) {
        if (count < 0) {
            throw new IllegalArgumentException("Cycle count cannot be negative.");
        }
        cyclesRun = count;
    }

    @Override
    public String toString() {
        String operatorName = operator == null ? "none" : operator.getName();
        return getAttractionType() + " | ID: " + id + " | Name: " + name
                + " | Max per cycle: " + maxVisitorsPerCycle
                + " | Operator: " + operatorName
                + " | Waiting: " + waitingLine.size()
                + " | History: " + visitHistory.size()
                + " | Cycles: " + cyclesRun;
    }

    private String formatVisitors(ArrayList<Visitor> visitors) {
        if (visitors.isEmpty()) {
            return "None";
        }
        StringBuilder result = new StringBuilder();
        for (Visitor visitor : visitors) {
            if (result.length() > 0) {
                result.append(", ");
            }
            result.append(visitor.getName()).append(" [").append(visitor.getId()).append("]");
        }
        return result.toString();
    }
}
