# A2-YinghaoLiu

PROG2004 Assessment 2: theme park attraction and visitor management system.

## Run

Open `src/AssignmentTwo.java` in VS Code and run the `main` method.

From a terminal in the project folder, the program can also be compiled and run with:

```powershell
javac -Xlint:all -d bin src\*.java
java -cp bin AssignmentTwo
```

The program uses only the Java standard library.

## Test menu

- `1`: run Parts 1 to 8
- `2` to `9`: run one Part at a time
- `0`: exit

The menu creates the required test objects automatically. No test code needs to be written by hand.

## Main classes

- `Person`, `Staff`, `Visitor`: park people and inheritance
- `Attraction`, `Ride`, `Show`: shared attraction state and different run rules
- `Inspectable`, `Toilet`: inspection through a shared interface
- `VisitorNameAgeComparator`: second history ordering
- `ParkManager`: park-wide collections and lookup
- `ParkStorage`, `ParkLoadException`: save, restore and error handling
- `ParkCounter`: safe counting during concurrent execution
- `AssignmentTwo`: program entry point and test menu
