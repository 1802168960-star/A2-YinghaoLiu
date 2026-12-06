/**
 * Stores details shared by every person in the park.
 */
public abstract class Person {
    private final String id;
    private final String name;
    private final int age;

    /**
     * Creates a fully specified person.
     */
    protected Person(String id, String name, int age) {
        validateId(id);
        this.id = id;
        this.name = requireText(name, "Name");
        if (age < 0) {
            throw new IllegalArgumentException("Age cannot be negative.");
        }
        this.age = age;
    }

    /**
     * Returns the person's numeric ID.
     */
    public final String getId() {
        return id;
    }

    /**
     * Returns the person's name.
     */
    public final String getName() {
        return name;
    }

    /**
     * Returns the person's age.
     */
    public final int getAge() {
        return age;
    }

    /**
     * Returns the role shown in console output.
     */
    public abstract String getRole();

    @Override
    public String toString() {
        return getRole() + " | ID: " + id + " | Name: " + name
                + " | Age: " + age;
    }

    /**
     * Compares people by type and ID.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other == null || getClass() != other.getClass()) {
            return false;
        }
        Person person = (Person) other;
        return id.equals(person.id);
    }

    /**
     * Returns a hash code based on the ID.
     */
    @Override
    public int hashCode() {
        return id.hashCode();
    }

    protected static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be blank.");
        }
        return value.trim();
    }

    private static void validateId(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("ID cannot be empty.");
        }
        for (int i = 0; i < id.length(); i++) {
            char character = id.charAt(i);
            if (character < '0' || character > '9') {
                throw new IllegalArgumentException("ID must contain numbers only.");
            }
        }
    }
}
