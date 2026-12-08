import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Matches students with faculty members.
 *
 * Eligibility rules:
 *  - The student and faculty member must not have the same ID.
 *  - Their availability intervals must overlap.
 *  - The student's major must match the faculty member's department.
 *
 * Scoring for eligible pairs:
 *  - 1 point for each distinct common research keyword.
 *  - 2 points when their research-interest descriptions match.
 */
public final class StudentMatching {
    private StudentMatching() {
        // Utility class.
    }

    /**
     * Finds eligible faculty matches and sorts them from highest score to lowest.
     * Ineligible pairs are excluded rather than returned with a zero score.
     */
    public static List<MatchResult> findMatches(Student student,
                                                List<Faculty> facultyMembers) {
        // Store only faculty members who pass every eligibility requirement.
        List<MatchResult> results = new ArrayList<MatchResult>();

        // A missing student or faculty list cannot produce any matches.
        if (student == null || facultyMembers == null) {
            return results;
        }

        // Check each faculty member independently against the selected student.
        for (Faculty faculty : facultyMembers) {
            // Ignore empty entries that may be present in the input list.
            if (faculty == null) {
                continue;
            }
            MatchResult result = scoreMatch(student, faculty);
            if (result != null) {
                results.add(result);
            }
        }

        // Present the strongest match first. Names provide stable tie-breaking.
        Collections.sort(results, new Comparator<MatchResult>() {
            @Override
            public int compare(MatchResult first, MatchResult second) {
                int byScore = Integer.compare(second.getScore(), first.getScore());
                if (byScore != 0) {
                    return byScore;
                }
                return first.getFaculty().getName()
                        .compareToIgnoreCase(second.getFaculty().getName());
            }
        });
        return results;
    }

    /**
     * Scores one student/faculty pair.
     *
     * @return a result if the pair passes all eligibility rules; otherwise null
     */
    public static MatchResult scoreMatch(Student student, Faculty faculty) {
        if (student == null || faculty == null) {
            throw new IllegalArgumentException("Student and faculty cannot be null.");
        }

        // Do not pair a person with themselves (IDs identify people in this project).
        if (student.getId() == faculty.getId()) {
            return null;
        }

        // A student can only be paired with faculty in the student's major/department.
        if (!departmentsMatch(student.getMajor(), faculty.getDepartment())) {
            return null;
        }

        // Both people must have a real, overlapping availability interval.
        if (!hasOverlappingAvailability(student.getStartTime(), student.getEndTime(),
                faculty.getStartTime(), faculty.getEndTime())) {
            return null;
        }

        // Each distinct shared keyword contributes exactly one point.
        Set<String> sharedKeywords = commonKeywords(student.getKeywords(),
                faculty.getKeywords());
        int score = sharedKeywords.size();

        List<String> shared = new ArrayList<String>(sharedKeywords);
        if (sameResearchInterest(student.getInterest(), faculty.getInterest())) {
            score += 2;
            shared.add("Research interest: " + student.getInterest());
        }

        return new MatchResult(faculty, score, shared);
    }
    
    
    //Checks whether either value is null.
    //Removes the degree suffix from the student's major.
    //Compares the remaining major with the faculty department.
    //@return true when the two names match.
    private static boolean departmentsMatch(String majorName, String departmentName) {

        if (majorName == null || departmentName == null) {
            return false;
        }

        String major = majorName.trim();

        int degreeSuffix = major.lastIndexOf(',');

        if (degreeSuffix >= 0) {
            major = major.substring(0, degreeSuffix);
        }

        return canonicalDepartment(major).equals(canonicalDepartment(departmentName));
    }
    
    //normalizes department names by removing punctuation and 
    //spaces after applying the existing normalize() method.
    private static String canonicalDepartment(String value) {
        return normalize(value).replaceAll("[^a-z0-9]", "");
    }

    private static Set<String> commonKeywords(List<String> first, List<String> second) {
        // Normalize the second list first so comparisons ignore case and extra spaces.
        Set<String> secondNormalized = new LinkedHashSet<String>();
        if (second != null) {
            for (String keyword : second) {
                String normalized = normalize(keyword);
                if (!normalized.isEmpty()) {
                    secondNormalized.add(normalized);
                }
            }
        }

        // A set prevents duplicate keywords from earning duplicate points.
        Set<String> matches = new LinkedHashSet<String>();
        if (first != null) {
            for (String keyword : first) {
                String normalized = normalize(keyword);
                if (!normalized.isEmpty() && secondNormalized.contains(normalized)) {
                    matches.add(normalized);
                }
            }
        }
        return matches;
    }

    private static boolean sameResearchInterest(String first, String second) {
        String a = normalize(first);
        String b = normalize(second);
        return !a.isEmpty() && a.equals(b);
    }

    private static String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", " ");
    }

    private static LocalTime parseTime(String value) {
        if (value == null || value.trim().isEmpty()) {
            return null;
        }
        String time = value.trim();
        // Accept common 24-hour and 12-hour time formats used in input files.
        DateTimeFormatter[] formats = {
            DateTimeFormatter.ofPattern("H:mm", Locale.ROOT),
            DateTimeFormatter.ofPattern("HH:mm", Locale.ROOT),
            DateTimeFormatter.ofPattern("h:mm a", Locale.ROOT),
            DateTimeFormatter.ofPattern("hh:mm a", Locale.ROOT)
        };
        for (DateTimeFormatter format : formats) {
            try {
                return LocalTime.parse(time.toUpperCase(Locale.ROOT), format);
            } catch (DateTimeParseException ignored) {
                // Try the next supported format.
            }
        }
        return null;
    }

    private static boolean hasOverlappingAvailability(String firstStart,
                                                       String firstEnd,
                                                       String secondStart,
                                                       String secondEnd) {
        LocalTime aStart = parseTime(firstStart);
        LocalTime aEnd = parseTime(firstEnd);
        LocalTime bStart = parseTime(secondStart);
        LocalTime bEnd = parseTime(secondEnd);

        // This project stores time-of-day ranges, not overnight schedules.
        if (aStart == null || aEnd == null || bStart == null || bEnd == null
                || !aEnd.isAfter(aStart) || !bEnd.isAfter(bStart)) {
            return false;
        }

        // Strict overlap: if one interval ends exactly when the other begins,
        // there is no shared time and the pair is not eligible.
        return aStart.isBefore(bEnd) && bStart.isBefore(aEnd);
    }

    public static final class MatchResult {
        // Keep the matched faculty member, calculated points, and match explanation.
        private final Faculty faculty;
        private final int score;
        private final List<String> sharedInterests;

        private MatchResult(Faculty faculty, int score, List<String> sharedInterests) {
            this.faculty = faculty;
            this.score = score;
            this.sharedInterests = Collections.unmodifiableList(
                    new ArrayList<String>(sharedInterests));
        }

        public Faculty getFaculty() {
            return faculty;
        }

        public int getScore() {
            return score;
        }

        public List<String> getSharedInterests() {
            return sharedInterests;
        }

        @Override
        public String toString() {
            return faculty.getName() + " | Match score: " + score
                    + " | Shared interests: " + sharedInterests;
        }
    }
}