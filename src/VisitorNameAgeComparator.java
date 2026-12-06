import java.util.Comparator;

/**
 * Orders visitors by name and then age.
 */
public class VisitorNameAgeComparator implements Comparator<Visitor> {
    /**
     * Compares visitors by name, then age.
     */
    @Override
    public int compare(Visitor first, Visitor second) {
        int nameComparison = first.getName().compareToIgnoreCase(second.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }
        if (first.getAge() < second.getAge()) {
            return -1;
        }
        if (first.getAge() > second.getAge()) {
            return 1;
        }
        return first.getId().compareTo(second.getId());
    }
}
