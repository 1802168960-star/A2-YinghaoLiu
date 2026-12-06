import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;

/**
 * Manages the park's people and attractions.
 */
public class ParkManager {
    private final HashMap<String, Staff> staffMembers;
    private final HashMap<String, Visitor> visitors;
    private final HashMap<String, Attraction> attractions;

    /**
     * Creates an empty park manager.
     */
    public ParkManager() {
        staffMembers = new HashMap<>();
        visitors = new HashMap<>();
        attractions = new HashMap<>();
    }

    /**
     * Registers a staff member by ID.
     */
    public String registerStaff(Staff staff) {
        if (staff == null) {
            return "WARNING: Staff member is required.";
        }
        if (staffMembers.containsKey(staff.getId())) {
            return "WARNING: Staff ID " + staff.getId() + " already exists.";
        }
        staffMembers.put(staff.getId(), staff);
        return "SUCCESS: Staff " + staff.getName() + " registered.";
    }

    /**
     * Registers a visitor by ID.
     */
    public String registerVisitor(Visitor visitor) {
        if (visitor == null) {
            return "WARNING: Visitor is required.";
        }
        if (visitors.containsKey(visitor.getId())) {
            return "WARNING: Visitor ID " + visitor.getId() + " already exists.";
        }
        visitors.put(visitor.getId(), visitor);
        return "SUCCESS: Visitor " + visitor.getName() + " registered.";
    }

    /**
     * Registers an attraction by ID.
     */
    public String registerAttraction(Attraction attraction) {
        if (attraction == null) {
            return "WARNING: Attraction is required.";
        }
        if (attractions.containsKey(attraction.getId())) {
            return "WARNING: Attraction ID " + attraction.getId() + " already exists.";
        }
        attractions.put(attraction.getId(), attraction);
        return "SUCCESS: Attraction " + attraction.getName() + " registered.";
    }

    /**
     * Looks up an attraction directly by its identifier.
     */
    public Attraction findAttraction(String id) {
        if (id == null) {
            return null;
        }
        return attractions.get(id.trim());
    }

    /**
     * Returns one attraction's served seats, or -1 when it is not found.
     */
    public int getServedSeatCount(String attractionId) {
        Attraction attraction = findAttraction(attractionId);
        if (attraction == null) {
            return -1;
        }
        return attraction.getHistoryCount();
    }

    /**
     * Counts distinct visitors across all attraction histories.
     */
    public int getDistinctVisitorCount() {
        HashSet<Visitor> distinctVisitors = new HashSet<>();
        for (Attraction attraction : attractions.values()) {
            distinctVisitors.addAll(attraction.getHistorySnapshot());
        }
        return distinctVisitors.size();
    }

    /**
     * Returns all attractions in ID order.
     */
    public ArrayList<Attraction> getAllAttractions() {
        ArrayList<String> ids = new ArrayList<>(attractions.keySet());
        Collections.sort(ids);
        ArrayList<Attraction> result = new ArrayList<>();
        for (String id : ids) {
            result.add(attractions.get(id));
        }
        return result;
    }

    /**
     * Returns all staff members in ID order.
     */
    public ArrayList<Staff> getAllStaff() {
        ArrayList<String> ids = new ArrayList<>(staffMembers.keySet());
        Collections.sort(ids);
        ArrayList<Staff> result = new ArrayList<>();
        for (String id : ids) {
            result.add(staffMembers.get(id));
        }
        return result;
    }

    /**
     * Returns all visitors in ID order.
     */
    public ArrayList<Visitor> getAllVisitors() {
        ArrayList<String> ids = new ArrayList<>(visitors.keySet());
        Collections.sort(ids);
        ArrayList<Visitor> result = new ArrayList<>();
        for (String id : ids) {
            result.add(visitors.get(id));
        }
        return result;
    }

    /**
     * Displays the current park-wide attraction report.
     */
    public String displayReport() {
        if (attractions.isEmpty()) {
            return "No attractions have been registered.";
        }
        StringBuilder result = new StringBuilder();
        for (Attraction attraction : getAllAttractions()) {
            if (result.length() > 0) {
                result.append(System.lineSeparator());
            }
            result.append(attraction.getId()).append(" | ")
                    .append(attraction.getName()).append(" | ")
                    .append(attraction.getAttractionType()).append(" | seats served: ")
                    .append(attraction.getHistoryCount());
        }
        return result.toString();
    }
}
