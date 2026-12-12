import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Small runnable test program for StudentMatching.
 *
 * Run this class to check normalized relevance scores and availability eligibility.
 * The tests use the project's existing Student, Faculty, and Person classes.
 */
public class StudentMatchTesting {

    public static void main(String[] args) {
        // Create one student whose major, interests, keywords, and schedule are known.
        Student student = new Student(
                100, "Jordan", "Lee", "Computer Science", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("AI", "Machine Learning", "AI")),
                "9:00 AM", "12:00 PM");

        // Faculty 1: eligible, with one distinct common keyword and the same interest.
        Faculty strongMatch = new Faculty(
                201, "Avery", "Smith", "Computer Science", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("ai", "Healthcare")),
                "10:00 AM", "1:00 PM");

        // Faculty 2: eligible, but no matching keywords or research-interest description.
        Faculty basicMatch = new Faculty(
                202, "Casey", "Brown", "Computer Science", "Cybersecurity",
                new ArrayList<String>(Arrays.asList("Networks")),
                "9:30 AM", "11:30 AM");

        // Faculty 3: cross-department match remains possible when research is relevant.
        Faculty wrongDepartment = new Faculty(
                203, "Taylor", "Jones", "Biology", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("AI")),
                "10:00 AM", "11:00 AM");

        // Faculty 4: rejected because availability starts exactly when the student's ends.
        Faculty noOverlap = new Faculty(
                204, "Morgan", "Davis", "Computer Science", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("AI")),
                "12:00 PM", "2:00 PM");

        // Faculty 5: rejected because the ID is the same as the student's ID.
        Faculty samePerson = new Faculty(
                100, "Jordan", "Lee", "Computer Science", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("AI")),
                "10:00 AM", "11:00 AM");

        List<Faculty> faculty = Arrays.asList(
                basicMatch, wrongDepartment, noOverlap, samePerson, strongMatch);

        // Ask the matching algorithm to rank all relevant faculty with overlapping availability.
        List<StudentMatching.MatchResult> matches =
                StudentMatching.findMatches(student, faculty);

        // The strong match should rank first and scores are normalized percentages.
        check(matches.size() == 2, "Only research-relevant faculty with overlapping availability should match.");
        check(matches.get(0).getFaculty().getId() == 201,
                "The strongest research match should appear first.");
        check(matches.get(0).getScore() >= 70 && matches.get(0).getScore() <= 100,
                "Strong match should have a high percentage score.");
        check(matches.get(1).getFaculty().getId() == 203,
                "A relevant cross-department match should remain eligible.");
        check(matches.get(1).getScore() >= 1 && matches.get(1).getScore() <= 100,
                "Cross-department match should have a valid percentage score.");

        // Print the ranked results so the test can also be inspected manually.
        System.out.println("Student-to-Faculty Matching Results");
        System.out.println("-----------------------------------");
        for (StudentMatching.MatchResult match : matches) {
            System.out.println(match);
        }

        System.out.println("\nAll StudentMatchTesting checks passed.");
    }

    /**
     * Stop the test immediately if an expected condition is not met.
     */
    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}