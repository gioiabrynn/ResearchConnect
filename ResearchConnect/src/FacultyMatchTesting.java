import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Small runnable test program for FacultyMatching.
 *
 * Run this class to check faculty collaboration eligibility and point calculations.
 * Each faculty pair should appear at most once in the results.
 */
public class FacultyMatchTesting {

    public static void main(String[] args) {
        // Faculty A and B are available at the same time and share one keyword
        // and the same research interest, while working in different departments.
        Faculty facultyA = new Faculty(
                301, "Alex", "Rivera", "Computer Science", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("AI", "Machine Learning")),
                "9:00 AM", "12:00 PM");

        Faculty facultyB = new Faculty(
                302, "Blake", "Chen", "Biology", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("ai", "Healthcare")),
                "10:00 AM", "1:00 PM");

        // Faculty C shares the department with A, but no keywords or research interest.
        // They do overlap in availability, so the pair remains eligible with zero points.
        Faculty facultyC = new Faculty(
                303, "Cameron", "Patel", "Computer Science", "Cybersecurity",
                new ArrayList<String>(Arrays.asList("Networks")),
                "9:30 AM", "11:00 AM");

        // Faculty D overlaps with B from noon to 1 PM, but not with A or C.
        Faculty facultyD = new Faculty(
                304, "Drew", "Wilson", "Chemistry", "Materials Science",
                new ArrayList<String>(Arrays.asList("Materials")),
                "12:00 PM", "2:00 PM");

        // This duplicate ID represents the same person and must not form a pair with A.
        Faculty duplicateA = new Faculty(
                301, "Alex", "Rivera", "Computer Science", "Artificial Intelligence",
                new ArrayList<String>(Arrays.asList("AI")),
                "10:00 AM", "11:00 AM");

        List<Faculty> faculty = Arrays.asList(
                facultyA, facultyB, facultyC, facultyD, duplicateA);

        // Find all eligible pairs and sort them by collaboration score.
        List<FacultyMatching.CollaborationResult> collaborations =
                FacultyMatching.findCollaborations(faculty);

        // A-B scores 8. B-C and B-D each score 5 for different departments.
        // A-C is eligible but scores zero. The duplicate A record is ignored.
        check(collaborations.size() == 4,
                "Exactly four unique, eligible collaborations should be returned.");

        FacultyMatching.CollaborationResult top = collaborations.get(0);
        check(top.getFirstFaculty().getId() == 301
                        && top.getSecondFaculty().getId() == 302,
                "The A-B collaboration should rank first.");
        check(top.getScore() == 8, "A-B should score 8 points (5 department + 1 keyword + 2 interest).");
        check(FacultyMatching.getCollaborationPercentage(facultyA, facultyB, top.getScore()) == 89,
                "Collaboration percentage must use the five-point department bonus in its denominator.");
        check(FacultyMatching.findTopCollaborations(faculty, 2).size() == 2,
                "Priority-queue ranking should return the requested number of top collaborations.");

        FacultyMatching.CollaborationResult second = collaborations.get(1);
        check(second.getFirstFaculty().getId() == 302
                        && second.getSecondFaculty().getId() == 303,
                "The B-C collaboration should rank second.");
        check(second.getScore() == 5, "B-C should score 5 points for different departments.");

        FacultyMatching.CollaborationResult third = collaborations.get(2);
        check(third.getFirstFaculty().getId() == 302
                        && third.getSecondFaculty().getId() == 304,
                "The B-D collaboration should rank third.");
        check(third.getScore() == 5, "B-D should score 5 points for different departments.");

        FacultyMatching.CollaborationResult fourth = collaborations.get(3);
        check(fourth.getFirstFaculty().getId() == 301
                        && fourth.getSecondFaculty().getId() == 303,
                "The A-C collaboration should rank fourth.");
        check(fourth.getScore() == 0, "A-C should score 0 points.");

        // Print all results for a simple manual review.
        System.out.println("Faculty-to-Faculty Collaboration Results");
        System.out.println("-----------------------------------------");
        for (FacultyMatching.CollaborationResult collaboration : collaborations) {
            System.out.println(collaboration);
        }

        System.out.println("\nAll FacultyMatchTesting checks passed.");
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