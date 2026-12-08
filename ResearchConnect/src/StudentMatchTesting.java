import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Small runnable test program for StudentMatching.
 *
 * Run this class to check student-to-faculty eligibility and point calculations.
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

        // Faculty 3: rejected because the department does not match the student's major.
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

        // Ask the matching algorithm to rank all eligible faculty.
        List<StudentMatching.MatchResult> matches =
                StudentMatching.findMatches(student, faculty);

        // The strong match scores 3: one keyword point plus two interest points.
        check(matches.size() == 2, "Only two faculty members should be eligible.");
        check(matches.get(0).getFaculty().getId() == 201,
                "The strongest match should appear first.");
        check(matches.get(0).getScore() == 3,
                "Strong match should score 3 points.");
        check(matches.get(1).getFaculty().getId() == 202,
                "The basic eligible match should appear second.");
        check(matches.get(1).getScore() == 0,
                "Basic match should score 0 points.");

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