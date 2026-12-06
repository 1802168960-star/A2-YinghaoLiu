import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Runs the scripted demonstration for the theme park system.
 */
public class AssignmentTwo {
    /**
     * Runs the complete demonstration required by the assignment brief.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        System.out.println("==============================================");
        System.out.println("THEME PARK MANAGEMENT - FULL DEMO");
        System.out.println("==============================================");

        // Part 1 - People
        runPartOne();
        // Part 2 - Attractions and inspections
        runPartTwo();
        // Part 3 - Waiting line
        runPartThree();
        // Part 4 - Visit history
        runPartFour();
        // Part 5 - Running cycles
        runPartFive();
        // Part 6 - Park management
        runPartSix();
        // Part 7 - Save and restore
        runPartSeven();
        // Part 8 - Concurrent operation
        runPartEight();

        System.out.println();
        System.out.println("All eight parts completed.");
    }

    /**
     * Runs the Part 1 demonstration.
     */
    static void runPartOne() {
        printSection("PART 1 - PEOPLE");
        Staff staffOne = new Staff("1001", "Alice Chen", 30, "Ride Operator");
        Staff staffTwo = new Staff("1002", "Ben Patel", 28);
        Visitor visitorOne = new Visitor("2001", "Sam Lee", 22, "General");
        Visitor visitorTwo = new Visitor("2002", "Mia Wong", 18, "Student");
        Visitor visitorThree = new Visitor("2003", "Noah Smith", 35);

        ArrayList<Person> people = new ArrayList<>();
        people.add(staffOne);
        people.add(staffTwo);
        people.add(visitorOne);
        people.add(visitorTwo);
        people.add(visitorThree);
        for (Person person : people) {
            System.out.println(person);
        }

        ArrayList<Visitor> visitors = new ArrayList<>();
        visitors.add(visitorOne);
        visitors.add(visitorTwo);
        visitors.add(visitorThree);
        Collections.sort(visitors);
        System.out.println();
        System.out.println("Visitors ordered by age:");
        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }

        Visitor sameVisitor = new Visitor("2001", "Sam Lee", 22, "General");
        System.out.println("Same visitor ID is equal: "
                + visitorOne.equals(sameVisitor));
    }

    /**
     * Runs the Part 2 demonstration.
     */
    static void runPartTwo() {
        printSection("PART 2 - ATTRACTIONS AND INSPECTIONS");
        Staff safetyOfficer = new Staff("1101", "Carla Singh", 34, "Safety Officer");
        Ride ride = new Ride("2101", "Thunder Coaster", 2);
        Show show = new Show("2102", "Magic Show", 3);
        Toilet toilet = new Toilet("Main Toilet");

        System.out.println(ride);
        System.out.println(show);
        System.out.println(toilet);
        System.out.println(ride.assignOperator(safetyOfficer));
        System.out.println(show.assignOperator(safetyOfficer));
        System.out.println(safetyOfficer.performInspection(
                ride, "Brakes and restraints passed."));
        System.out.println(safetyOfficer.performInspection(
                toilet, "Clean and stocked."));
        System.out.println(ride.removeOperator());
        System.out.println(show.removeOperator());
    }

    /**
     * Runs the Part 3 demonstration.
     */
    static void runPartThree() {
        printSection("PART 3 - WAITING LINE");
        Ride ride = new Ride("2201", "Ferris Wheel", 2);
        Visitor first = new Visitor("3001", "Amy Clark", 24);
        Visitor second = new Visitor("3002", "Liam King", 19);
        Visitor third = new Visitor("3003", "Zoe Turner", 31);

        System.out.println(ride.addVisitorToLine(first));
        System.out.println(ride.addVisitorToLine(second));
        System.out.println(ride.addVisitorToLine(third));
        System.out.println("Waiting line: " + ride.displayWaitingLine());
        System.out.println(ride.removeNextVisitor());
        System.out.println("Waiting line after removal: "
                + ride.displayWaitingLine());
    }

    /**
     * Runs the Part 4 demonstration.
     */
    static void runPartFour() {
        printSection("PART 4 - VISIT HISTORY");
        Ride ride = new Ride("2301", "Haunted House", 3);
        Visitor first = new Visitor("3101", "Amy Clark", 24);
        Visitor second = new Visitor("3102", "Liam King", 19);
        Visitor third = new Visitor("3103", "Zoe Turner", 31);

        System.out.println(ride.recordVisitor(first));
        System.out.println(ride.recordVisitor(second));
        System.out.println(ride.recordVisitor(first));
        System.out.println(ride.recordVisitor(third));
        System.out.println("Contains first visitor: "
                + ride.containsVisitor(new Visitor("3101", "Amy Clark", 24)));
        System.out.println("History count: " + ride.getHistoryCount());
        System.out.println("History in service order:");
        System.out.println(ride.displayHistory());
        System.out.println("History by age:");
        System.out.println(ride.displayHistoryByAge());
        System.out.println("History by name and age:");
        System.out.println(ride.displayHistoryByNameThenAge());
    }

    /**
     * Runs the Part 5 demonstration.
     */
    static void runPartFive() {
        printSection("PART 5 - RUNNING CYCLES");
        Staff operator = new Staff("1401", "Dana Kim", 35, "Ride Operator");
        Visitor first = new Visitor("4001", "Amy Clark", 24);
        Visitor second = new Visitor("4002", "Liam King", 19);
        Visitor third = new Visitor("4003", "Zoe Turner", 31);
        Visitor fourth = new Visitor("4004", "Eli Brooks", 27);
        Visitor fifth = new Visitor("4005", "Maya Price", 21);
        Visitor sixth = new Visitor("4006", "Owen Hall", 29);

        Ride ride = new Ride("2401", "Coaster", 2);
        Show show = new Show("2402", "Stunt Show", 2);
        Ride noOperatorRide = new Ride("2403", "No Operator Ride", 2);
        Ride emptyRide = new Ride("2404", "Empty Ride", 2);
        Ride closedRide = new Ride("2405", "Inspection Ride", 2);
        Show noOperatorShow = new Show("2406", "No Operator Show", 2);

        System.out.println(ride.assignOperator(operator));
        System.out.println(show.assignOperator(operator));
        System.out.println(emptyRide.assignOperator(operator));
        System.out.println(closedRide.assignOperator(operator));

        System.out.println(ride.addVisitorToLine(first));
        System.out.println(ride.addVisitorToLine(second));
        System.out.println(ride.addVisitorToLine(third));
        System.out.println(show.addVisitorToLine(fourth));
        System.out.println(show.addVisitorToLine(fifth));
        System.out.println(noOperatorRide.addVisitorToLine(sixth));
        System.out.println(closedRide.addVisitorToLine(first));
        System.out.println(noOperatorShow.addVisitorToLine(second));

        System.out.println("Before cycles:");
        System.out.println(ride);
        System.out.println(show);

        System.out.println("Ride cycle 1:");
        ride.runCycle();
        System.out.println("Ride cycle 2:");
        ride.runCycle();
        System.out.println("Show cycle 1:");
        show.runCycle();
        System.out.println("Show cycle 2:");
        show.runCycle();

        System.out.println("No-operator ride:");
        noOperatorRide.runCycle();
        System.out.println("Empty ride:");
        emptyRide.runCycle();
        System.out.println("Ride closed for inspection:");
        closedRide.beginInspection();
        closedRide.runCycle();
        closedRide.finishInspection();
        System.out.println("No-operator show:");
        noOperatorShow.runCycle();

        System.out.println("After cycles:");
        System.out.println(ride);
        System.out.println("Ride history: " + ride.displayHistory());
        System.out.println(show);
        System.out.println("Show history: " + show.displayHistory());
    }

    /**
     * Runs the Part 6 demonstration.
     */
    static void runPartSix() {
        printSection("PART 6 - PARK MANAGEMENT");
        ParkManager park = new ParkManager();
        Staff operator = new Staff("5001", "Dana Kim", 35, "Ride Operator");
        Visitor first = new Visitor("6001", "Amy Clark", 24);
        Visitor second = new Visitor("6002", "Liam King", 19);
        Visitor third = new Visitor("6003", "Zoe Turner", 31);
        Ride ride = new Ride("7001", "Coaster", 2);
        Show show = new Show("7002", "Magic Show", 3);

        System.out.println(park.registerStaff(operator));
        System.out.println(park.registerVisitor(first));
        System.out.println(park.registerVisitor(second));
        System.out.println(park.registerVisitor(third));
        System.out.println(park.registerAttraction(ride));
        System.out.println(park.registerAttraction(show));

        System.out.println(ride.assignOperator(operator));
        System.out.println(show.assignOperator(operator));
        System.out.println(ride.recordVisitor(first));
        System.out.println(ride.recordVisitor(second));
        System.out.println(show.recordVisitor(first));
        System.out.println(show.recordVisitor(third));

        Attraction found = park.findAttraction("7001");
        System.out.println("Lookup 7001: " + found);
        System.out.println(park.displayReport());
        System.out.println("Coaster seats served: " + park.getServedSeatCount("7001"));
        System.out.println("Magic Show seats served: " + park.getServedSeatCount("7002"));
        System.out.println("Distinct visitors across park: "
                + park.getDistinctVisitorCount());
    }

    /**
     * Runs the Part 7 save, restore and bad-file demonstration.
     */
    static void runPartSeven() {
        printSection("PART 7 - SAVE AND RESTORE");
        ParkManager park = new ParkManager();
        Staff operator = new Staff("5101", "Dana Kim", 35, "Ride Operator");
        Visitor first = new Visitor("6101", "Amy Clark", 24);
        Visitor second = new Visitor("6102", "Liam King", 19);
        Visitor third = new Visitor("6103", "Zoe Turner", 31);
        Ride ride = new Ride("7101", "Coaster", 2);
        Show show = new Show("7102", "Magic Show", 3);

        System.out.println(park.registerStaff(operator));
        System.out.println(park.registerVisitor(first));
        System.out.println(park.registerVisitor(second));
        System.out.println(park.registerVisitor(third));
        System.out.println(park.registerAttraction(ride));
        System.out.println(park.registerAttraction(show));
        System.out.println(ride.assignOperator(operator));
        System.out.println(show.assignOperator(operator));
        System.out.println(ride.addVisitorToLine(first));
        System.out.println(ride.addVisitorToLine(second));
        System.out.println(ride.recordVisitor(third));
        System.out.println(show.addVisitorToLine(third));
        System.out.println(show.recordVisitor(first));

        File parkFile = new File("park-data.txt");
        try {
            ParkStorage.save(park, parkFile);
            System.out.println("SUCCESS: Park saved to " + parkFile.getAbsolutePath());
            ParkManager loaded = ParkStorage.load(parkFile);
            System.out.println("Loaded attractions: " + loaded.getAllAttractions().size());
            printRestoreChecks(park, loaded);
        } catch (IOException exception) {
            System.out.println("WARNING: Could not save the park: "
                    + exception.getMessage());
        } catch (ParkLoadException exception) {
            System.out.println("WARNING: Could not restore the park: "
                    + exception.getMessage());
        }

        try {
            ParkStorage.load(new File("missing-park-data.txt"));
            System.out.println("WARNING: Missing file was not rejected.");
        } catch (ParkLoadException exception) {
            System.out.println("Missing file handled: " + exception.getMessage());
        }

        File partialBadFile = new File("bad-park-data.txt");
        try {
            createPartiallyBadFile(parkFile, partialBadFile);
            System.out.println("Loading a file with one bad line...");
            ParkManager loadedWithBadLine = ParkStorage.load(partialBadFile);
            System.out.println("Attractions loaded after bad line: "
                    + loadedWithBadLine.getAllAttractions().size());
            printRestoreChecks(park, loadedWithBadLine);
        } catch (IOException exception) {
            System.out.println("WARNING: Could not create the bad test file: "
                    + exception.getMessage());
        } catch (ParkLoadException exception) {
            System.out.println("WARNING: The bad test file was not restored: "
                    + exception.getMessage());
        }
    }

    /**
     * Runs the Part 8 concurrent demonstration.
     */
    static void runPartEight() {
        printSection("PART 8 - CONCURRENT OPERATION");
        Staff operator = new Staff("5201", "Dana Kim", 35, "Ride Operator");
        Visitor first = new Visitor("6201", "Amy Clark", 24);
        Visitor second = new Visitor("6202", "Liam King", 19);
        Visitor third = new Visitor("6203", "Zoe Turner", 31);
        Visitor fourth = new Visitor("6204", "Eli Brooks", 27);
        Ride ride = new Ride("7201", "Coaster", 2);
        Show show = new Show("7202", "Magic Show", 1);

        System.out.println(ride.assignOperator(operator));
        System.out.println(show.assignOperator(operator));
        System.out.println(ride.addVisitorToLine(first));
        System.out.println(ride.addVisitorToLine(second));
        System.out.println(ride.addVisitorToLine(third));
        System.out.println(ride.addVisitorToLine(fourth));
        System.out.println(show.addVisitorToLine(first));
        System.out.println(show.addVisitorToLine(second));

        ParkCounter counter = new ParkCounter();
        ExecutorService pool = Executors.newFixedThreadPool(2);
        pool.submit(new CycleTask(ride, 2, counter));
        pool.submit(new CycleTask(show, 3, counter));
        pool.shutdown();

        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                pool.shutdownNow();
                System.out.println("WARNING: Concurrent tasks did not finish in time.");
            }
        } catch (InterruptedException exception) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
            System.out.println("WARNING: Main thread was interrupted.");
        }
        System.out.println("Park-wide visitors served: "
                + counter.getTotalVisitorsServed());
    }

    private static void printRestoreChecks(ParkManager expected, ParkManager loaded) {
        ArrayList<Attraction> expectedAttractions = expected.getAllAttractions();
        ArrayList<Attraction> loadedAttractions = loaded.getAllAttractions();
        boolean detailsMatch = expectedAttractions.size() == loadedAttractions.size();
        boolean operatorsMatch = detailsMatch;
        boolean waitingMatch = detailsMatch;
        boolean historyMatch = detailsMatch;

        if (detailsMatch) {
            for (Attraction expectedAttraction : expectedAttractions) {
                Attraction loadedAttraction = loaded.findAttraction(
                        expectedAttraction.getId());
                if (loadedAttraction == null) {
                    detailsMatch = false;
                    operatorsMatch = false;
                    waitingMatch = false;
                    historyMatch = false;
                    break;
                }

                detailsMatch = detailsMatch
                        && expectedAttraction.getName().equals(loadedAttraction.getName())
                        && expectedAttraction.getAttractionType().equals(
                                loadedAttraction.getAttractionType())
                        && expectedAttraction.getMaxVisitorsPerCycle()
                                == loadedAttraction.getMaxVisitorsPerCycle()
                        && expectedAttraction.getCycleCount()
                                == loadedAttraction.getCycleCount();
                operatorsMatch = operatorsMatch && sameStaff(
                        expectedAttraction.getOperator(), loadedAttraction.getOperator());
                waitingMatch = waitingMatch && sameVisitorDetails(
                        expectedAttraction.getWaitingLineSnapshot(),
                        loadedAttraction.getWaitingLineSnapshot());
                historyMatch = historyMatch && sameVisitorDetails(
                        expectedAttraction.getHistorySnapshot(),
                        loadedAttraction.getHistorySnapshot());
            }
        }

        boolean visitorsMatch = sameVisitorDetails(
                expected.getAllVisitors(), loaded.getAllVisitors());
        printCheck("Attraction details", detailsMatch);
        printCheck("Operators", operatorsMatch);
        printCheck("Waiting visitors", waitingMatch);
        printCheck("History visitors", historyMatch);
        printCheck("Visitor details", visitorsMatch);
    }

    private static boolean sameStaff(Staff first, Staff second) {
        if (first == null || second == null) {
            return first == second;
        }
        return first.getId().equals(second.getId())
                && first.getName().equals(second.getName())
                && first.getAge() == second.getAge()
                && first.getJobTitle().equals(second.getJobTitle());
    }

    private static boolean sameVisitorDetails(ArrayList<Visitor> first,
            ArrayList<Visitor> second) {
        if (first.size() != second.size()) {
            return false;
        }
        for (int i = 0; i < first.size(); i++) {
            Visitor visitorOne = first.get(i);
            Visitor visitorTwo = second.get(i);
            if (!visitorOne.getId().equals(visitorTwo.getId())
                    || !visitorOne.getName().equals(visitorTwo.getName())
                    || visitorOne.getAge() != visitorTwo.getAge()
                    || !visitorOne.getTicketType().equals(visitorTwo.getTicketType())) {
                return false;
            }
        }
        return true;
    }

    private static void printCheck(String label, boolean passed) {
        System.out.println((passed ? "SUCCESS: " : "WARNING: ")
                + label + (passed ? " matched." : " did not match."));
    }

    private static void createPartiallyBadFile(File goodFile, File badFile)
            throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(goodFile));
                BufferedWriter writer = new BufferedWriter(new FileWriter(badFile))) {
            writer.write("BROKEN\tline");
            writer.newLine();
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();
            }
        }
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("==============================================");
        System.out.println(title);
        System.out.println("==============================================");
    }
}
