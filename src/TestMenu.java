import java.util.Scanner;

/**
 * Provides an optional menu for running one demonstration at a time.
 */
public class TestMenu {
    /**
     * Starts the manual test menu.
     *
     * @param args unused command-line arguments
     */
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                System.out.print("Choose an option: ");
                String choice = scanner.nextLine().trim();

                switch (choice) {
                    case "1":
                        AssignmentTwo.main(new String[0]);
                        break;
                    case "2":
                        AssignmentTwo.runPartOne();
                        break;
                    case "3":
                        AssignmentTwo.runPartTwo();
                        break;
                    case "4":
                        AssignmentTwo.runPartThree();
                        break;
                    case "5":
                        AssignmentTwo.runPartFour();
                        break;
                    case "6":
                        AssignmentTwo.runPartFive();
                        break;
                    case "7":
                        AssignmentTwo.runPartSix();
                        break;
                    case "8":
                        AssignmentTwo.runPartSeven();
                        break;
                    case "9":
                        AssignmentTwo.runPartEight();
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
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("==============================================");
        System.out.println("THEME PARK MANAGEMENT - OPTIONAL TEST MENU");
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
}
