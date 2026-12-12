import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.PriorityQueue;
import java.util.Scanner;

import org.apache.poi.EncryptedDocumentException;

/**
 * Console version of ResearchConnect.
 * The menu mirrors the student, faculty, and administrator tasks described
 * for the application's graphical interface.
 */
public class Main {
    private static final String STUDENT_FILE = "src/StudentData.xlsx";
    private static final String FACULTY_FILE = "src/FacultyData.xlsx";
    private static final int TOP_MATCHES = 5;

    private static final List<Student> students = new ArrayList<Student>();
    private static final List<Faculty> facultyMembers = new ArrayList<Faculty>();
    private static final Scanner INPUT = new Scanner(System.in);

    private static final DateTimeFormatter DISPLAY_TIME =
            DateTimeFormatter.ofPattern("h:mm a", Locale.US);

    public static void main(String[] args) {
        System.setProperty("log4j2.statusLoggerLevel", "OFF");
        String studentPath = args.length > 0 ? args[0] : STUDENT_FILE;
        String facultyPath = args.length > 1 ? args[1] : FACULTY_FILE;

        PrintStream originalError = System.err;
        try {
            System.setErr(new PrintStream(OutputStream.nullOutputStream()));
            loadData(studentPath, facultyPath);
        } catch (EncryptedDocumentException ex) {
            System.out.println("ResearchConnect could not read the data files. Please check the Excel files.");
            return;
        } catch (IOException ex) {
            System.out.println("ResearchConnect could not load its data. Please check that the data files are in the src folder.");
            return;
        } finally {
            System.setErr(originalError);
        }

        runMenu();
    }

    private static void loadData(String studentPath, String facultyPath)
            throws EncryptedDocumentException, IOException {
        PersonBuilder builder = new PersonBuilder();

        for (Person person : builder.PersonList(studentPath, true)) {
            if (person instanceof Student) {
                students.add((Student) person);
            }
        }
        for (Person person : builder.PersonList(facultyPath, false)) {
            if (person instanceof Faculty) {
                facultyMembers.add((Faculty) person);
            }
        }

        students.sort(Comparator.comparingInt(Person::getId));
        facultyMembers.sort(Comparator.comparingInt(Person::getId));

        System.out.println("Welcome to ResearchConnect!");
        System.out.println("Select an area below to get started.");
    }

    private static void runMenu() {
        boolean running = true;
        while (running) {
            System.out.println("\n========== RESEARCHCONNECT ==========");
            System.out.println("STUDENT");
            System.out.println("1. Register student information");
            System.out.println("2. Find faculty mentors");
            System.out.println("3. View student profile");
            System.out.println("\nFACULTY");
            System.out.println("4. Register faculty information");
            System.out.println("5. Find matching students");
            System.out.println("6. Find faculty collaborators");
            System.out.println("7. View faculty profile");
            System.out.println("\nGENERAL");
            System.out.println("8. Search by ID");
            System.out.println("9. Edit student information");
            System.out.println("10. Edit faculty information");
            System.out.println("0. Exit");

            String choice = readLine("Select an option: ");
            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    findMentors();
                    break;
                case "3":
                    viewStudent();
                    break;
                case "4":
                    addFaculty();
                    break;
                case "5":
                    findStudentsForFaculty();
                    break;
                case "6":
                    findCollaborators();
                    break;
                case "7":
                    viewFaculty();
                    break;
                case "8":
                    searchAllRecords();
                    break;
                case "9":
                    editStudent();
                    break;
                case "10":
                    editFaculty();
                    break;
                case "0":
                    running = false;
                    System.out.println("Thank you for using ResearchConnect.");
                    break;
                default:
                    System.out.println("Please select one of the listed options.");
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n========== STUDENT INFORMATION ==========");
        int id = readUniqueId(true);
        String first = readRequired("First name: ");
        String last = readRequired("Last name: ");
        String major = readRequired("Major: ");
        String interest = readRequired("Research interests: ");
        ArrayList<String> keywords = readKeywords();
        String start = readTime("Availability start (for example, 9:00 AM): ");
        String end = readTime("Availability end (for example, 12:30 PM): ");
        while (!isAfter(end, start)) {
            System.out.println("The end time must be later than the start time.");
            end = readTime("Availability end: ");
        }

        Student student = new Student(id, first, last, major, interest,
                keywords, start, end);
        students.add(student);
        students.sort(Comparator.comparingInt(Person::getId));
        System.out.println("Student information saved.");
        displayPerson(student);
    }

    private static void addFaculty() {
        System.out.println("\n========== FACULTY INFORMATION ==========");
        int id = readUniqueId(false);
        String first = readRequired("First name: ");
        String last = readRequired("Last name: ");
        String department = readRequired("Department: ");
        String interest = readRequired("Research interests: ");
        ArrayList<String> keywords = readKeywords();
        String start = readTime("Availability start (for example, 9:00 AM): ");
        String end = readTime("Availability end (for example, 12:30 PM): ");
        while (!isAfter(end, start)) {
            System.out.println("The end time must be later than the start time.");
            end = readTime("Availability end: ");
        }

        Faculty faculty = new Faculty(id, first, last, department, interest,
                keywords, start, end);
        facultyMembers.add(faculty);
        facultyMembers.sort(Comparator.comparingInt(Person::getId));
        System.out.println("Faculty information saved.");
        displayPerson(faculty);
    }

    private static void findMentors() {
        int id = readId("Enter student ID (Z00 followed by the ID number): ");
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("No student was found with ID " + formatId(id) + ".");
            return;
        }

        List<StudentMatching.MatchResult> matches =
                StudentMatching.findMatches(student, facultyMembers);
        System.out.println("\nRecommended faculty mentors for " + student.getName());
        if (matches.isEmpty()) {
            System.out.println("No matching faculty mentors were found.");
            return;
        }

        PriorityQueue<StudentMatching.MatchResult> ranked =
                new PriorityQueue<StudentMatching.MatchResult>(
                        Comparator.comparingInt(StudentMatching.MatchResult::getScore)
                                .reversed()
                                .thenComparing(m -> m.getFaculty().getName(),
                                        String.CASE_INSENSITIVE_ORDER));
        ranked.addAll(matches);

        int count = 0;
        while (!ranked.isEmpty() && count < TOP_MATCHES) {
            StudentMatching.MatchResult match = ranked.poll();
            System.out.println("\n" + (++count) + ". " + match.getFaculty().getName());
            System.out.println("   ID: " + match.getFaculty().getFullId());
            System.out.println("   Department: " + match.getFaculty().getDepartment());
            System.out.println("   Matching score: " + match.getScore());
            printReasons(match.getSharedInterests());
            System.out.println("   Availability: " + match.getFaculty().getAvailability());
        }
    }

    private static void findStudentsForFaculty() {
        int id = readId("Enter faculty ID (Z00 followed by the ID number): ");
        Faculty faculty = findFaculty(id);
        if (faculty == null) {
            System.out.println("No faculty member was found with ID " + formatId(id) + ".");
            return;
        }

        List<StudentCandidate> matches = new ArrayList<StudentCandidate>();
        for (Student student : students) {
            StudentMatching.MatchResult result = StudentMatching.scoreMatch(student, faculty);
            if (result != null) {
                matches.add(new StudentCandidate(student, result.getScore(),
                        result.getSharedInterests()));
            }
        }
        matches.sort(new Comparator<StudentCandidate>() {
            @Override
            public int compare(StudentCandidate first, StudentCandidate second) {
                int byScore = Integer.compare(second.score, first.score);
                if (byScore != 0) {
                    return byScore;
                }
                return first.student.getName().compareToIgnoreCase(second.student.getName());
            }
        });

        System.out.println("\nStudents who match with " + faculty.getName());
        if (matches.isEmpty()) {
            System.out.println("No matching students were found.");
            return;
        }
        int limit = Math.min(TOP_MATCHES, matches.size());
        for (int i = 0; i < limit; i++) {
            StudentCandidate match = matches.get(i);
            System.out.println("\n" + (i + 1) + ". " + match.student.getName());
            System.out.println("   ID: " + match.student.getFullId());
            System.out.println("   Major: " + match.student.getMajor());
            System.out.println("   Matching score: " + match.score);
            printReasons(match.sharedInterests);
            System.out.println("   Availability: " + match.student.getAvailability());
        }
    }

    private static void findCollaborators() {
        int id = readId("Enter faculty ID (Z00 followed by the ID number): ");
        Faculty selected = findFaculty(id);
        if (selected == null) {
            System.out.println("No faculty member was found with ID " + formatId(id) + ".");
            return;
        }

        List<FacultyMatching.CollaborationResult> all =
                FacultyMatching.findCollaborations(facultyMembers);
        List<FacultyMatching.CollaborationResult> matches =
                new ArrayList<FacultyMatching.CollaborationResult>();
        for (FacultyMatching.CollaborationResult result : all) {
            if (result.getFirstFaculty().getId() == id
                    || result.getSecondFaculty().getId() == id) {
                matches.add(result);
            }
        }

        System.out.println("\nPotential collaborators for " + selected.getName());
        if (matches.isEmpty()) {
            System.out.println("No potential collaborators were found.");
            return;
        }
        int limit = Math.min(TOP_MATCHES, matches.size());
        for (int i = 0; i < limit; i++) {
            FacultyMatching.CollaborationResult match = matches.get(i);
            Faculty partner = match.getFirstFaculty().getId() == id
                    ? match.getSecondFaculty() : match.getFirstFaculty();
            System.out.println("\n" + (i + 1) + ". " + partner.getName());
            System.out.println("   ID: " + partner.getFullId());
            System.out.println("   Department: " + partner.getDepartment());
            System.out.println("   Collaboration score: " + match.getScore());
            printReasons(match.getSharedInterests());
            System.out.println("   Availability: " + partner.getAvailability());
        }
    }

    private static void viewStudent() {
        int id = readId("Enter student ID: ");
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("No student was found with ID " + formatId(id) + ".");
        } else {
            displayPerson(student);
        }
    }

    private static void viewFaculty() {
        int id = readId("Enter faculty ID: ");
        Faculty faculty = findFaculty(id);
        if (faculty == null) {
            System.out.println("No faculty member was found with ID " + formatId(id) + ".");
        } else {
            displayPerson(faculty);
        }
    }

    private static void searchAllRecords() {
        int id = readId("Enter ID: ");
        Person person = findStudent(id);
        if (person == null) {
            person = findFaculty(id);
        }
        if (person == null) {
            System.out.println("No record was found with ID " + formatId(id) + ".");
        } else {
            displayPerson(person);
        }
    }

    private static void editStudent() {
        int id = readId("Enter student ID to edit: ");
        Student student = findStudent(id);
        if (student == null) {
            System.out.println("No student was found with ID " + formatId(id) + ".");
            return;
        }

        System.out.println("\n========== EDIT STUDENT INFORMATION ==========");
        displayPerson(student);
        System.out.println("Press Enter to keep the current value.");

        student.setFirstName(readOptional("First name", student.getFirst()));
        student.setLastName(readOptional("Last name", student.getLast()));
        student.setMajor(readOptional("Major", student.getMajor()));
        student.setInterest(readOptional("Research interests", student.getInterest()));

        String keywords = readOptional("Research keywords (comma-separated)",
                String.join(", ", student.getKeywords()));
        student.setKeywords(parseKeywords(keywords));

        String start = readOptionalTime("Availability start", student.getStartTime());
        String end = readOptionalTime("Availability end", student.getEndTime());
        while (!isAfter(end, start)) {
            System.out.println("The end time must be later than the start time.");
            end = readTime("Availability end (for example, 12:30 PM): ");
        }
        student.setStartTime(start);
        student.setEndTime(end);

        System.out.println("Student information updated.");
        displayPerson(student);
    }

    private static void editFaculty() {
        int id = readId("Enter faculty ID to edit: ");
        Faculty faculty = findFaculty(id);
        if (faculty == null) {
            System.out.println("No faculty member was found with ID " + formatId(id) + ".");
            return;
        }

        System.out.println("\n========== EDIT FACULTY INFORMATION ==========");
        displayPerson(faculty);
        System.out.println("Press Enter to keep the current value.");

        faculty.setFirstName(readOptional("First name", faculty.getFirst()));
        faculty.setLastName(readOptional("Last name", faculty.getLast()));
        faculty.setDepartment(readOptional("Department", faculty.getDepartment()));
        faculty.setInterest(readOptional("Research interests", faculty.getInterest()));

        String keywords = readOptional("Research keywords (comma-separated)",
                String.join(", ", faculty.getKeywords()));
        faculty.setKeywords(parseKeywords(keywords));

        String start = readOptionalTime("Availability start", faculty.getStartTime());
        String end = readOptionalTime("Availability end", faculty.getEndTime());
        while (!isAfter(end, start)) {
            System.out.println("The end time must be later than the start time.");
            end = readTime("Availability end (for example, 12:30 PM): ");
        }
        faculty.setStartTime(start);
        faculty.setEndTime(end);

        System.out.println("Faculty information updated.");
        displayPerson(faculty);
    }

    private static void displayPerson(Person person) {
        System.out.println("\n========== PROFILE ==========");
        System.out.println("ID: " + person.getFullId());
        System.out.println("Name: " + person.getName());
        if (person instanceof Student) {
            System.out.println("Major: " + ((Student) person).getMajor());
        } else if (person instanceof Faculty) {
            System.out.println("Department: " + ((Faculty) person).getDepartment());
        }
        System.out.println("Research interests: " + person.getInterest());
        System.out.println("Research keywords: " + person.getKeywords());
        System.out.println("Availability: " + person.getAvailability());
    }

    private static void printReasons(List<String> reasons) {
        if (reasons == null || reasons.isEmpty()) {
            System.out.println("   Reasons for match: None listed");
        } else {
            System.out.println("   Reasons for match:");
            for (String reason : reasons) {
                System.out.println("      - " + reason);
            }
        }
    }

    private static Student findStudent(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    private static Faculty findFaculty(int id) {
        for (Faculty faculty : facultyMembers) {
            if (faculty.getId() == id) {
                return faculty;
            }
        }
        return null;
    }

    private static int readUniqueId(boolean student) {
        while (true) {
            int id = readId("Enter ID (Z00 followed by your ID number): ");
            boolean exists = student ? findStudent(id) != null : findFaculty(id) != null;
            if (!exists) {
                return id;
            }
            System.out.println("That ID is already in use. Please enter a different ID.");
        }
    }

    private static int readId(String prompt) {
        while (true) {
            String value = readRequired(prompt).toUpperCase(Locale.ROOT).trim();
            value = value.replaceAll("\\s+", "");

            if (value.startsWith("Z00")) {
                value = value.substring(3);
            }

            try {
                int id = Integer.parseInt(value);
                if (id >= 0) {
                    return id;
                }
            } catch (NumberFormatException ignored) {
                // Ask again below.
            }

            System.out.println("Enter an ID in the format Z00 followed by the number.");
        }
    }

    private static String formatId(int id) {
        return "Z00" + Integer.toString(id);
    }

    private static String readOptional(String field, String currentValue) {
        System.out.print(field + " [" + currentValue + "]: ");
        String value = INPUT.nextLine().trim();
        return value.isEmpty() ? currentValue : value;
    }

    private static String readOptionalTime(String field, String currentValue) {
        while (true) {
            System.out.print(field + " [" + currentValue + "]: ");
            String value = INPUT.nextLine().trim();
            if (value.isEmpty()) {
                return currentValue;
            }
            LocalTime time = parseTime(value);
            if (time != null) {
                return time.format(DISPLAY_TIME);
            }
            System.out.println("Enter a valid time, such as 9:00 AM or 1:30 PM.");
        }
    }

    private static ArrayList<String> parseKeywords(String value) {
        ArrayList<String> keywords = new ArrayList<String>();
        if (value == null || value.trim().isEmpty()) {
            return keywords;
        }
        for (String keyword : value.split(",")) {
            if (!keyword.trim().isEmpty()) {
                keywords.add(keyword.trim());
            }
        }
        return keywords;
    }

    private static ArrayList<String> readKeywords() {
        String value = readRequired("Research keywords (separate each with a comma): ");
        return parseKeywords(value);
    }

    private static String readTime(String prompt) {
        while (true) {
            String value = readRequired(prompt);
            LocalTime time = parseTime(value);
            if (time != null) {
                return time.format(DISPLAY_TIME);
            }
            System.out.println("Enter a valid time, such as 9:00 AM or 1:30 PM.");
        }
    }

    private static LocalTime parseTime(String value) {
        String[] patterns = {"h:mm a", "hh:mm a", "H:mm", "HH:mm", "H:mm:ss", "HH:mm:ss", "h:mm:ss a", "hh:mm:ss a"};
        for (String pattern : patterns) {
            try {
                return LocalTime.parse(value.trim().toUpperCase(Locale.US),
                        DateTimeFormatter.ofPattern(pattern, Locale.US));
            } catch (DateTimeParseException ignored) {
                // Try the next accepted time format.
            }
        }
        return null;
    }

    private static boolean isAfter(String end, String start) {
        LocalTime endTime = parseTime(end);
        LocalTime startTime = parseTime(start);
        return endTime != null && startTime != null && endTime.isAfter(startTime);
    }

    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = INPUT.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This field cannot be blank.");
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return INPUT.nextLine().trim();
    }
    private static final class StudentCandidate {
        private final Student student;
        private final int score;
        private final List<String> sharedInterests;

        private StudentCandidate(Student student, int score, List<String> sharedInterests) {
            this.student = student;
            this.score = score;
            this.sharedInterests = sharedInterests;
        }
    }
}