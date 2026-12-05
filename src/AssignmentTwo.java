import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Starts the theme park management system and the test menu.
 */
public class AssignmentTwo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    runAllParts();
                    break;
                case "2":
                    runPartOne();
                    break;
                case "3":
                    runPartTwo();
                    break;
                case "4":
                    runPartThree();
                    break;
                case "5":
                    runPartFour();
                    break;
                case "6":
                    runPartFive();
                    break;
                case "7":
                    runPartSix();
                    break;
                case "8":
                    runPartSeven();
                    break;
                case "9":
                    runPartEight();
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye.");
                    break;
                default:
                    System.out.println("WARNING: Invalid menu option.");
                    break;
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("THEME PARK MANAGEMENT - TEST MENU");
        System.out.println("==============================================");
        System.out.println("1. Run all eight parts");
        System.out.println("2. Part 1 - People");
        System.out.println("3. Part 2 - Attractions and inspections");
        System.out.println("4. Part 3 - Waiting line");
        System.out.println("5. Part 4 - Visit history");
        System.out.println("6. Part 5 - Running cycles");
        System.out.println("7. Part 6 - Park management");
        System.out.println("8. Part 7 - Save and restore");
        System.out.println("9. Part 8 - Concurrent operation");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }

    private static void runAllParts() {
        runPartOne();
        runPartTwo();
        runPartThree();
        runPartFour();
        runPartFive();
        runPartSix();
        runPartSeven();
        runPartEight();
        System.out.println();
        System.out.println("All eight parts completed.");
    }

    private static void runPartOne() {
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

    private static void runPartTwo() {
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

    private static void runPartThree() {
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

    private static void runPartFour() {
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

    private static void runPartFive() {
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

    private static void runPartSix() {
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

    private static void runPartSeven() {
        printSection("PART 7 - SAVE AND RESTORE");
        ParkManager park = new ParkManager();
        Staff operator = new Staff("5101", "Dana Kim", 35, "Ride Operator");
        Visitor first = new Visitor("6101", "Amy Clark", 24);
        Visitor second = new Visitor("6102", "Liam King", 19);
        Visitor third = new Visitor("6103", "Zoe Turner", 31);
        Ride ride = new Ride("7101", "Coaster", 2);
        Show show = new Show("7102", "Magic Show", 3);

        park.registerStaff(operator);
        park.registerVisitor(first);
        park.registerVisitor(second);
        park.registerVisitor(third);
        park.registerAttraction(ride);
        park.registerAttraction(show);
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
            Attraction loadedRide = loaded.findAttraction("7101");
            Attraction loadedShow = loaded.findAttraction("7102");
            System.out.println("SUCCESS: Park restored.");
            System.out.println("Loaded attractions: " + loaded.getAllAttractions().size());
            System.out.println("Ride waiting: " + loadedRide.getWaitingLineSnapshot().size());
            System.out.println("Ride history: " + loadedRide.getHistoryCount());
            System.out.println("Show waiting: " + loadedShow.getWaitingLineSnapshot().size());
            System.out.println("Show history: " + loadedShow.getHistoryCount());
            System.out.println("Distinct loaded visitors: "
                    + loaded.getDistinctVisitorCount());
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

        File badFile = new File("bad-park-data.txt");
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(badFile))) {
            writer.write("VISITOR,broken");
        } catch (IOException exception) {
            System.out.println("WARNING: Could not create bad test file: "
                    + exception.getMessage());
        }
        try {
            ParkStorage.load(badFile);
            System.out.println("WARNING: Bad file was not rejected.");
        } catch (ParkLoadException exception) {
            System.out.println("Bad file handled: " + exception.getMessage());
        }
    }

    private static void runPartEight() {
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
        submitCycles(pool, ride, 2, counter);
        submitCycles(pool, show, 3, counter);
        pool.shutdown();

        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                System.out.println("WARNING: Concurrent tasks did not finish in time.");
            }
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            System.out.println("WARNING: Main thread was interrupted.");
        }
        System.out.println("Park-wide visitors served: "
                + counter.getTotalVisitorsServed());
    }

    private static void submitCycles(ExecutorService pool,
            final Attraction attraction, final int cycleCount,
            final ParkCounter counter) {
        pool.submit(new Runnable() {
            @Override
            public void run() {
                for (int i = 0; i < cycleCount; i++) {
                    int served = attraction.runCycle();
                    counter.addServedVisitors(served);
                    try {
                        Thread.sleep(100);
                    } catch (InterruptedException exception) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        });
    }

    private static void printSection(String title) {
        System.out.println();
        System.out.println("==============================================");
        System.out.println(title);
        System.out.println("==============================================");
    }
}
