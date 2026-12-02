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

    public String getJobTitle() {
        return jobTitle;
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
