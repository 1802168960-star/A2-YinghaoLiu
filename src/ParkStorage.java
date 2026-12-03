import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Saves and restores the park using a tagged text file.
 */
public class ParkStorage {
    /**
     * Writes the park state to a text file.
     */
    public static void save(ParkManager park, File file) throws IOException {
        if (park == null || file == null) {
            throw new IllegalArgumentException("Park and file are required.");
        }
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        // This simple format assumes text values do not contain commas.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Staff staff : park.getAllStaff()) {
                writer.write("STAFF," + staff.getId() + "," + staff.getName()
                        + "," + staff.getAge() + "," + staff.getJobTitle());
                writer.newLine();
            }
            for (Visitor visitor : park.getAllVisitors()) {
                writer.write("VISITOR," + visitor.getId() + "," + visitor.getName()
                        + "," + visitor.getAge() + "," + visitor.getTicketType());
                writer.newLine();
            }
            for (Attraction attraction : park.getAllAttractions()) {
                String operatorId = attraction.getOperator() == null
                        ? "" : attraction.getOperator().getId();
                writer.write(attraction.getAttractionType().toUpperCase() + ","
                        + attraction.getId() + "," + attraction.getName() + ","
                        + attraction.getMaxVisitorsPerCycle() + ","
                        + attraction.getCycleCount() + "," + operatorId);
                writer.newLine();
            }
            for (Attraction attraction : park.getAllAttractions()) {
                for (Visitor visitor : attraction.getWaitingLineSnapshot()) {
                    writer.write("WAITING," + attraction.getId() + "," + visitor.getId());
                    writer.newLine();
                }
                for (Visitor visitor : attraction.getHistorySnapshot()) {
                    writer.write("HISTORY," + attraction.getId() + "," + visitor.getId());
                    writer.newLine();
                }
            }
        }
    }

    /**
     * Loads a park from a text file, or throws if any record is invalid.
     */
    public static ParkManager load(File file) throws ParkLoadException {
        if (file == null || !file.exists() || !file.isFile()) {
            throw new ParkLoadException("The park file does not exist.");
        }

        ArrayList<String> lines = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line);
                }
            }
        } catch (IOException exception) {
            throw new ParkLoadException("Could not read the park file.", exception);
        }

        HashMap<String, Staff> staffById = new HashMap<>();
        HashMap<String, Visitor> visitorById = new HashMap<>();
        HashMap<String, Attraction> attractionById = new HashMap<>();
        HashMap<String, String> operatorByAttraction = new HashMap<>();
        ArrayList<String> waitingRecords = new ArrayList<>();
        ArrayList<String> historyRecords = new ArrayList<>();
        ArrayList<String> errors = new ArrayList<>();

        for (int lineNumber = 0; lineNumber < lines.size(); lineNumber++) {
            String line = lines.get(lineNumber);
            String[] parts = line.split(",", -1);
            try {
                String tag = parts[0];
                if (tag.equals("STAFF")) {
                    requireLength(parts, 5, "STAFF");
                    Staff staff = new Staff(parts[1], parts[2],
                            Integer.parseInt(parts[3]), parts[4]);
                    putUnique(staffById, staff.getId(), staff, "staff");
                } else if (tag.equals("VISITOR")) {
                    requireLength(parts, 5, "VISITOR");
                    Visitor visitor = new Visitor(parts[1], parts[2],
                            Integer.parseInt(parts[3]), parts[4]);
                    putUnique(visitorById, visitor.getId(), visitor, "visitor");
                } else if (tag.equals("RIDE") || tag.equals("SHOW")) {
                    requireLength(parts, 6, tag);
                    int maxVisitors = Integer.parseInt(parts[3]);
                    int cycles = Integer.parseInt(parts[4]);
                    Attraction attraction;
                    if (tag.equals("RIDE")) {
                        attraction = new Ride(parts[1], parts[2], maxVisitors);
                    } else {
                        attraction = new Show(parts[1], parts[2], maxVisitors);
                    }
                    attraction.restoreCycleCount(cycles);
                    putUnique(attractionById, attraction.getId(), attraction, "attraction");
                    if (!parts[5].isEmpty()) {
                        operatorByAttraction.put(attraction.getId(), parts[5]);
                    }
                } else if (tag.equals("WAITING") || tag.equals("HISTORY")) {
                    requireLength(parts, 3, tag);
                    if (tag.equals("WAITING")) {
                        waitingRecords.add(line);
                    } else {
                        historyRecords.add(line);
                    }
                } else {
                    throw new IllegalArgumentException("Unknown record tag: " + tag);
                }
            } catch (RuntimeException exception) {
                errors.add("Line " + (lineNumber + 1) + ": " + exception.getMessage());
            }
        }

        for (String attractionId : operatorByAttraction.keySet()) {
            String staffId = operatorByAttraction.get(attractionId);
            if (!staffById.containsKey(staffId)) {
                errors.add("Unknown operator ID " + staffId + " for attraction " + attractionId);
            }
        }
        validateVisitorRecords(waitingRecords, attractionById, visitorById, errors);
        validateVisitorRecords(historyRecords, attractionById, visitorById, errors);

        if (!errors.isEmpty()) {
            throw new ParkLoadException(joinErrors(errors));
        }

        ParkManager park = new ParkManager();
        for (Staff staff : staffById.values()) {
            park.registerStaff(staff);
        }
        for (Visitor visitor : visitorById.values()) {
            park.registerVisitor(visitor);
        }
        for (Attraction attraction : attractionById.values()) {
            park.registerAttraction(attraction);
        }
        for (String attractionId : operatorByAttraction.keySet()) {
            park.findAttraction(attractionId)
                    .assignOperator(staffById.get(operatorByAttraction.get(attractionId)));
        }
        addVisitorRecords(waitingRecords, park, visitorById, true);
        addVisitorRecords(historyRecords, park, visitorById, false);
        return park;
    }

    private static void requireLength(String[] parts, int expected, String tag) {
        if (parts.length != expected) {
            throw new IllegalArgumentException(tag + " record has the wrong number of fields.");
        }
    }

    private static <T> void putUnique(HashMap<String, T> map, String id,
            T value, String label) {
        if (map.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate " + label + " ID: " + id);
        }
        map.put(id, value);
    }

    private static void validateVisitorRecords(ArrayList<String> records,
            HashMap<String, Attraction> attractions,
            HashMap<String, Visitor> visitors,
            ArrayList<String> errors) {
        for (String record : records) {
            String[] parts = record.split(",", -1);
            if (!attractions.containsKey(parts[1])) {
                errors.add("Unknown attraction ID " + parts[1] + " in " + parts[0]);
            }
            if (!visitors.containsKey(parts[2])) {
                errors.add("Unknown visitor ID " + parts[2] + " in " + parts[0]);
            }
        }
    }

    private static void addVisitorRecords(ArrayList<String> records,
            ParkManager park,
            HashMap<String, Visitor> visitors,
            boolean waiting) {
        for (String record : records) {
            String[] parts = record.split(",", -1);
            Attraction attraction = park.findAttraction(parts[1]);
            Visitor visitor = visitors.get(parts[2]);
            if (waiting) {
                attraction.addVisitorToLine(visitor);
            } else {
                attraction.recordVisitor(visitor);
            }
        }
    }

    private static String joinErrors(ArrayList<String> errors) {
        StringBuilder result = new StringBuilder("Park data could not be loaded:");
        for (String error : errors) {
            result.append(System.lineSeparator()).append("- ").append(error);
        }
        return result.toString();
    }
}
