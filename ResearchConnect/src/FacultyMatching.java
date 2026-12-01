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
 * Finds potential faculty-to-faculty research collaborations.
 *
 * Eligibility rules:
 *  - A faculty member cannot be paired with themselves (same ID).
 *  - The faculty members must have overlapping availability.
 *
 * Scoring for eligible pairs:
 *  - 1 point when they are in different departments.
 *  - 1 point for each distinct common research keyword.
 *  - 2 points when their research-interest descriptions match.
 */
public final class FacultyMatching {
    private FacultyMatching() {
        // Utility class.
    }

    /**
     * Compares each unique pair once, excludes ineligible pairs, and ranks
     * eligible collaborations from highest score to lowest.
     */
    public static List<CollaborationResult> findCollaborations(
            List<Faculty> facultyMembers) {
        // Store only unique, eligible faculty pairs.
        List<CollaborationResult> results =
                new ArrayList<CollaborationResult>();

        // A missing faculty list means there are no possible collaborations.
        if (facultyMembers == null) {
            return results;
        }

        // Remove null entries and duplicate IDs before pairing. This prevents a
        // duplicated record for one person from creating duplicate collaborations.
        List<Faculty> uniqueFaculty = new ArrayList<Faculty>();
        Set<Integer> seenIds = new LinkedHashSet<Integer>();
        for (Faculty member : facultyMembers) {
            if (member != null && seenIds.add(member.getId())) {
                uniqueFaculty.add(member);
            }
        }

        // Start the second loop at i + 1 so each unique pair is checked only once.
        for (int i = 0; i < uniqueFaculty.size(); i++) {
            Faculty first = uniqueFaculty.get(i);

            for (int j = i + 1; j < uniqueFaculty.size(); j++) {
                // Compare this faculty member with each later faculty member.
                Faculty second = uniqueFaculty.get(j);

                CollaborationResult result = scoreCollaboration(first, second);
                if (result != null) {
                    results.add(result);
                }
            }
        }

        Collections.sort(results, new Comparator<CollaborationResult>() {
            @Override
            public int compare(CollaborationResult first,
                               CollaborationResult second) {
                int byScore = Integer.compare(second.getScore(), first.getScore());
                if (byScore != 0) {
                    return byScore;
                }
                int byFirstName = first.getFirstFaculty().getName()
                        .compareToIgnoreCase(second.getFirstFaculty().getName());
                if (byFirstName != 0) {
                    return byFirstName;
                }
                return first.getSecondFaculty().getName()
                        .compareToIgnoreCase(second.getSecondFaculty().getName());
            }
        });
        return results;
    }

    /**
     * Scores one faculty pair.
     *
     * @return a result if the pair is eligible; otherwise null
     */
    public static CollaborationResult scoreCollaboration(Faculty first,
                                                          Faculty second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Faculty members cannot be null.");
        }

        // Reject the same person even if duplicate records occur in the input list.
        if (first == second || first.getId() == second.getId()) {
            return null;
        }

        // Both faculty members must be available during at least some common time.
        if (!hasOverlappingAvailability(first.getStartTime(), first.getEndTime(),
                second.getStartTime(), second.getEndTime())) {
            return null;
        }

        // Begin at zero. Points are added only for the criteria listed in the spec.
        int score = 0;
        List<String> shared = new ArrayList<String>();

        // Different departments contribute one point, but are not a requirement.
        String firstDepartment = normalize(first.getDepartment());
        String secondDepartment = normalize(second.getDepartment());
        if (!firstDepartment.isEmpty() && !secondDepartment.isEmpty()
                && !firstDepartment.equals(secondDepartment)) {
            score += 1;
            shared.add("Different departments: " + first.getDepartment()
                    + " / " + second.getDepartment());
        }

        // Every distinct shared research keyword adds one point.
        Set<String> sharedKeywords = commonKeywords(first.getKeywords(),
                second.getKeywords());
        score += sharedKeywords.size();
        shared.addAll(sharedKeywords);

        if (sameResearchInterest(first.getInterest(), second.getInterest())) {
            score += 2;
            shared.add("Research interest: " + first.getInterest());
        }

        return new CollaborationResult(first, second, score, shared);
    }

    private static Set<String> commonKeywords(List<String> first, List<String> second) {
        // Normalize keywords before comparison to ignore capitalization and spacing.
        Set<String> secondNormalized = new LinkedHashSet<String>();
        if (second != null) {
            for (String keyword : second) {
                String normalized = normalize(keyword);
                if (!normalized.isEmpty()) {
                    secondNormalized.add(normalized);
                }
            }
        }

        // A set ensures repeated keywords count only once.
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
        // Support both 24-hour and AM/PM availability values.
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

        if (aStart == null || aEnd == null || bStart == null || bEnd == null
                || !aEnd.isAfter(aStart) || !bEnd.isAfter(bStart)) {
            return false;
        }

        // Endpoint-only contact is not overlap; the two schedules must share time.
        return aStart.isBefore(bEnd) && bStart.isBefore(aEnd);
    }

    public static final class CollaborationResult {
        // Preserve both people and the score so the calling program can display them.
        private final Faculty firstFaculty;
        private final Faculty secondFaculty;
        private final int score;
        private final List<String> sharedInterests;

        private CollaborationResult(Faculty firstFaculty, Faculty secondFaculty,
                                    int score, List<String> sharedInterests) {
            this.firstFaculty = firstFaculty;
            this.secondFaculty = secondFaculty;
            this.score = score;
            this.sharedInterests = Collections.unmodifiableList(
                    new ArrayList<String>(sharedInterests));
        }

        public Faculty getFirstFaculty() {
            return firstFaculty;
        }

        public Faculty getSecondFaculty() {
            return secondFaculty;
        }

        public int getScore() {
            return score;
        }

        public List<String> getSharedInterests() {
            return sharedInterests;
        }

        @Override
        public String toString() {
            return firstFaculty.getName() + " + " + secondFaculty.getName()
                    + " | Collaboration score: " + score
                    + " | Shared interests: " + sharedInterests;
        }
    }
}