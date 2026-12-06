/**
 * Represents a member of staff who works in the park.
 */
public class Staff extends Person {
    private final String jobTitle;

    public Staff(String id, String name, int age, String jobTitle) {
        super(id, name, age);
        this.jobTitle = requireText(jobTitle, "Job title");
    }

    public Staff(String id, String name, int age) {
        this(id, name, age, "Attraction Operator");
    }

    /**
     * Returns the staff member's job title.
     */
    public String getJobTitle() {
        return jobTitle;
    }

    /**
     * Performs an inspection through the shared Inspectable contract.
     */
    public String performInspection(Inspectable target, String result) {
        if (target == null) {
            return "WARNING: An inspectable object is required.";
        }
        if (target.isInspectionInProgress()) {
            return "WARNING: " + target.getName() + " is already being inspected.";
        }
        String checkedResult = requireText(result, "Inspection result");
        target.beginInspection();
        System.out.println("  " + target.getName()
                + " is closed while the inspection is in progress.");
        target.recordInspectionResult(checkedResult);
        target.finishInspection();
        return "SUCCESS: " + getName() + " inspected " + target.getName()
                + ". Result: " + checkedResult + ".";
    }

    @Override
    public String getRole() {
        return "Staff";
    }

    @Override
    public String toString() {
        return super.toString() + " | Job title: " + jobTitle;
    }
}
