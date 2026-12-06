import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/**
 * Saves and restores park data using tab-separated records.
 */
public class ParkStorage {
    private static final String DELIMITER = "\t";

    /**
     * Saves the current park state to a text file.
     *
     * @param park park to save
     * @param file destination file
     * @throws IOException if the file cannot be written
     */
    public static void save(ParkManager park, File file) throws IOException {
        if (park == null || file == null) {
            throw new IllegalArgumentException("Park and file are required.");
        }
        File parent = file.getParentFile();
        if (parent != null && !parent.exists()) {
            parent.mkdirs();
        }

        // Tabs allow commas inside names and job titles.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            for (Staff staff : park.getAllStaff()) {
                writer.write("STAFF" + DELIMITER + staff.getId() + DELIMITER
                        + staff.getName() + DELIMITER + staff.getAge() + DELIMITER
                        + staff.getJobTitle());
                writer.newLine();
            }
            for (Visitor visitor : park.getAllVisitors()) {
                writer.write("VISITOR" + DELIMITER + visitor.getId() + DELIMITER
                        + visitor.getName() + DELIMITER + visitor.getAge() + DELIMITER
                        + visitor.getTicketType());
                writer.newLine();
            }
            for (Attraction attraction : park.getAllAttractions()) {
                String operatorId = attraction.getOperator() == null
                        ? "" : attraction.getOperator().getId();
                writer.write(attraction.getAttractionType().toUpperCase() + DELIMITER
                        + attraction.getId() + DELIMITER + attraction.getName()
                        + DELIMITER + attraction.getMaxVisitorsPerCycle()
                        + DELIMITER + attraction.getCycleCount()
                        + DELIMITER + operatorId);
                writer.newLine();
            }
            for (Attraction attraction : park.getAllAttractions()) {
                for (Visitor visitor : attraction.getWaitingLineSnapshot()) {
                    writer.write("WAITING" + DELIMITER + attraction.getId()
                            + DELIMITER + visitor.getId());
                    writer.newLine();
                }
                for (Visitor visitor : attraction.getHistorySnapshot()) {
                    writer.write("HISTORY" + DELIMITER + attraction.getId()
                            + DELIMITER + visitor.getId());
                    writer.newLine();
                }
            }
        }
    }

    /**
     * Loads a park and skips malformed records when possible.
     *
     * @param file source file
     * @return the restored park
     * @throws ParkLoadException if the file is missing or cannot be read
     */
    public static ParkManager load(File file) throws ParkLoadException {
        if (file == null || !file.exists() || !file.isFile()) {
            throw new ParkLoadException("The park file does not exist.");
        }

        ArrayList<String> lines = readLines(file);
        HashMap<String, Staff> staffById = new HashMap<>();
        HashMap<String, Visitor> visitorById = new HashMap<>();
        HashMap<String, Attraction> attractionById = new HashMap<>();
        HashMap<String, String> operatorByAttraction = new HashMap<>();
        ArrayList<String> waitingRecords = new ArrayList<>();
        ArrayList<String> historyRecords = new ArrayList<>();
        int skippedRecords = 0;

        for (int lineNumber = 0; lineNumber < lines.size(); lineNumber++) {
            String line = lines.get(lineNumber);
            try {
                String[] parts = line.split(DELIMITER, -1);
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
            } catch (IllegalArgumentException exception) {
                skippedRecords++;
                printSkippedLine(lineNumber + 1, exception.getMessage());
            }
        }

        ParkManager park = new ParkManager();
        ArrayList<String> staffIds = new ArrayList<>(staffById.keySet());
        Collections.sort(staffIds);
        for (String id : staffIds) {
            System.out.println(park.registerStaff(staffById.get(id)));
        }

        ArrayList<String> visitorIds = new ArrayList<>(visitorById.keySet());
        Collections.sort(visitorIds);
        for (String id : visitorIds) {
            System.out.println(park.registerVisitor(visitorById.get(id)));
        }

        ArrayList<String> attractionIds = new ArrayList<>(attractionById.keySet());
        Collections.sort(attractionIds);
        for (String id : attractionIds) {
            System.out.println(park.registerAttraction(attractionById.get(id)));
        }

        ArrayList<String> operatorAttractionIds = new ArrayList<>(
                operatorByAttraction.keySet());
        Collections.sort(operatorAttractionIds);
        for (String attractionId : operatorAttractionIds) {
            String staffId = operatorByAttraction.get(attractionId);
            Staff operator = staffById.get(staffId);
            if (operator == null) {
                skippedRecords++;
                System.out.println("WARNING: Skipped unknown operator ID "
                        + staffId + " for attraction " + attractionId + ".");
            } else {
                System.out.println(park.findAttraction(attractionId)
                        .assignOperator(operator));
            }
        }

        skippedRecords += addVisitorRecords(
                waitingRecords, park, visitorById, true);
        skippedRecords += addVisitorRecords(
                historyRecords, park, visitorById, false);

        if (skippedRecords == 0) {
            System.out.println("SUCCESS: Park restored with no skipped records.");
        } else {
            System.out.println("SUCCESS: Park restored with "
                    + skippedRecords + " skipped record(s).");
        }
        return park;
    }

    private static ArrayList<String> readLines(File file) throws ParkLoadException {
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
        return lines;
    }

    private static int addVisitorRecords(ArrayList<String> records,
            ParkManager park, HashMap<String, Visitor> visitors, boolean waiting) {
        int skippedRecords = 0;
        for (String record : records) {
            String[] parts = record.split(DELIMITER, -1);
            Attraction attraction = park.findAttraction(parts[1]);
            Visitor visitor = visitors.get(parts[2]);
            if (attraction == null || visitor == null) {
                skippedRecords++;
                System.out.println("WARNING: Skipped " + parts[0]
                        + " record with an unknown ID.");
            } else if (waiting) {
                System.out.println(attraction.addVisitorToLine(visitor));
            } else {
                System.out.println(attraction.recordVisitor(visitor));
            }
        }
        return skippedRecords;
    }

    private static void requireLength(String[] parts, int expected, String tag) {
        if (parts.length != expected) {
            throw new IllegalArgumentException(tag
                    + " record has the wrong number of fields.");
        }
    }

    private static <T> void putUnique(HashMap<String, T> map,
            String id, T value, String label) {
        if (map.containsKey(id)) {
            throw new IllegalArgumentException("Duplicate " + label + " ID: " + id);
        }
        map.put(id, value);
    }

    private static void printSkippedLine(int lineNumber, String message) {
        System.out.println("WARNING: Skipped line " + lineNumber + ": " + message);
    }
}
