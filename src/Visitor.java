/**
 * Represents a visitor who can join an attraction's waiting line.
 */
public class Visitor extends Person implements Comparable<Visitor> {
    private final String ticketType;

    public Visitor(String id, String name, int age, String ticketType) {
        super(id, name, age);
        this.ticketType = requireText(ticketType, "Ticket type");
    }

    public Visitor(String id, String name, int age) {
        this(id, name, age, "General");
    }

    /**
     * Returns the visitor's ticket type.
     */
    public String getTicketType() {
        return ticketType;
    }

    @Override
    public String getRole() {
        return "Visitor";
    }

    /**
     * Orders visitors by age, then name and ID.
     */
    @Override
    public int compareTo(Visitor other) {
        if (getAge() < other.getAge()) {
            return -1;
        }
        if (getAge() > other.getAge()) {
            return 1;
        }
        // Use the name and ID only to make equal-age ordering stable.
        int nameComparison = getName().compareToIgnoreCase(other.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }
        return getId().compareTo(other.getId());
    }

    @Override
    public String toString() {
        return super.toString() + " | Ticket: " + ticketType;
    }
}
