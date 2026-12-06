# A2-YinghaoLiu

PROG2004 Assessment 2: theme park attraction and visitor management system.

## Compile

From the project folder:

```powershell
javac -Xlint:all -d bin src\*.java
```

## Run the full demonstration

```powershell
java -cp bin AssignmentTwo
```

`AssignmentTwo.main` runs Parts 1 to 8 in order without asking for input. It finishes with:

```text
All eight parts completed.
```

## Optional single-part testing

```powershell
java -cp bin TestMenu
```

`TestMenu` is a separate test helper. It does not contain the business logic; it only calls the same eight demonstration methods when a smaller test is needed.

## Design summary

- `Person`, `Staff` and `Visitor` use inheritance, encapsulation and ID-based equality.
- `Attraction`, `Ride` and `Show` share common state while providing different cycle rules.
- `Inspectable` gives `Ride` and `Toilet` one common inspection contract.
- `Queue` with `LinkedList` handles first-in-first-out waiting lines.
- `ArrayList` stores visit history, `HashSet` counts distinct visitors, and `HashMap` supports ID lookup.
- `ParkStorage` saves tab-separated records and skips malformed lines when possible.
- `ParkCounter` uses `synchronized` methods for the shared concurrent total.
- The project uses only the Java standard library.
