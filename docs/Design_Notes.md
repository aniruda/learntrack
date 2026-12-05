# Design Notes

## Layering (Separation of Concerns)

| Layer | Responsibility | Classes |
|---|---|---|
| `entity` | Data + encapsulation only | Person, Student, Trainer, Course, Enrollment, EnrollmentStatus |
| `service` | Business rules, storage in ArrayList | StudentService, CourseService, EnrollmentService |
| `ui` | Menus, reading input, calling services, printing results | Main, ConsoleInput |
| `exception` | Domain-specific error types | EntityNotFoundException, InvalidInputException |
| `util` | Stateless helpers | IdGenerator, InputValidator |

`Main` contains no business rules. For example, the rule "an inactive student cannot be enrolled" lives in `EnrollmentService`, so it would still hold if the UI were replaced by a web API.

## Why ArrayList instead of an array?

- **Dynamic size**: the number of students, courses and enrollments is unknown at start-up. An array has a fixed length set at creation; adding past it means manually creating a bigger array and copying. `ArrayList` grows automatically.
- **Convenient API**: `add`, `remove`, `get`, `size`, `isEmpty` and the for-each loop make the service code short and readable.
- **Type safety with generics**: `List<Student>` only accepts `Student` objects, checked at compile time.
- **Fits the access pattern**: we mostly append and iterate. The linear search in `findStudentById` is fine for an in-memory app of this size; a `HashMap<Integer, Student>` would be the next step if lookups became a bottleneck.

Services return `new ArrayList<>(list)` copies from `listStudents()` etc., so the UI cannot accidentally modify the service's internal list.

## Where static members are used and why

- **`IdGenerator`** – `private static int studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`, `trainerIdCounter` and the static methods `getNextStudentId()`, `getNextCourseId()`, etc. The counters must be shared by the whole application: if they were instance fields, two `IdGenerator` objects would hand out duplicate IDs. The constructor is `private` so the class cannot be instantiated.
- **`InputValidator`** – static methods (`requireNonBlank`, `isValidEmail`, `parseInt`, `parsePositiveInt`) because they hold no state; they only transform input into output.
- **`Main`** – `public static void main` is the JVM entry point; `private static final String LINE` is a constant shared by all menu printing.
- **Not static**: the service lists are instance fields. Each `StudentService` owns its own data, which keeps the services testable and avoids hidden global state.

## Where inheritance is used and what we gained

`Person` holds the common fields (`id`, `firstName`, `lastName`, `email`) and their getters/setters. `Student` and `Trainer` extend it.

- **Reuse**: shared fields and accessors are written once in `Person`.
- **`super` in constructors**: `Student(int, String, String, String, String)` calls `super(id, firstName, lastName, email)` and then sets only its own fields (`batch`, `active`).
- **Method overriding**: `Person.getDisplayName()` returns `"First Last"`. `Student` overrides it to add the batch; `Trainer` overrides it to add the expertise. Both reuse the parent via `super.getDisplayName()`.
- **Polymorphism**: main-menu option 4 stores a `Person`, a `Trainer` and a `Student` in a `Person[]` and calls `getDisplayName()` on each. The same call produces different output depending on the runtime type of the object.

## Other OOP points demonstrated

- **Encapsulation**: every entity field is `private` and exposed through public getters/setters.
- **Constructor overloading**: `Student` has a no-arg constructor, one without email and one with email. `Person` and `Enrollment` also have overloaded constructors (with `this(...)` chaining).
- **Method overloading**: `StudentService.addStudent(first, last, batch)` vs `addStudent(first, last, email, batch)`; `listStudents()` vs `listStudents(boolean activeOnly)`.
- **Access modifiers**: `public` for the API used across packages; `private` for fields and internal helpers such as `validateNames`; **default (package-private)** for `ui.ConsoleInput`, which only the `ui` package needs.
- **Enum for status**: `EnrollmentStatus` (`ACTIVE`, `COMPLETED`, `CANCELLED`) prevents typos that a plain String would allow.

## Exception handling

- `EntityNotFoundException` (checked) – thrown by `findStudentById`, `findCourseById`, `findEnrollmentById` when an ID does not exist.
- `InvalidInputException` (checked) – thrown for empty fields, bad email, non-numeric or non-positive numbers, inactive student/course, duplicate active enrollment, and changing an already completed/cancelled enrollment.
- Each sub-menu wraps its actions in a `try-catch` and prints `Error: <message>`, so the program never crashes on bad input and simply shows the menu again.
- `InputValidator.parseInt` catches `NumberFormatException` and rethrows it as `InvalidInputException` with a user-friendly message.
