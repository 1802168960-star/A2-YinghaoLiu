import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

/**
 * Starts the theme park management system and its test menu.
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
                    runPartOne();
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
        System.out.println("1. Run Part 1 - People");
        System.out.println("0. Exit");
        System.out.println("==============================================");
    }

    private static void runPartOne() {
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

        System.out.println();
        System.out.println("--- PART 1: PEOPLE ---");
        for (Person person : people) {
            System.out.println(person);
        }

        ArrayList<Visitor> visitors = new ArrayList<>();
        visitors.add(visitorOne);
        visitors.add(visitorTwo);
        visitors.add(visitorThree);
        Collections.sort(visitors);

        System.out.println();
        System.out.println("--- VISITORS ORDERED BY AGE ---");
        for (Visitor visitor : visitors) {
            System.out.println(visitor);
        }
    }
}
