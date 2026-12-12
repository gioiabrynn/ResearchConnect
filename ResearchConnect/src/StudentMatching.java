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
     * Scores one student/faculty pair on a 0-100 scale.
     * Research keywords carry 55%, the full research-interest description 35%,
     * and department relevance 10%. Department is a preference, not a hard
     * exclusion, so cross-department research matches can still be recommended.
     * Availability overlap remains an eligibility requirement.
     */
    public static MatchResult scoreMatch(Student student, Faculty faculty) {
        if (student == null || faculty == null) {
            throw new IllegalArgumentException("Student and faculty cannot be null.");
        }
        if (student.getId() == faculty.getId()) return null;
        if (!hasOverlappingAvailability(student.getStartTime(), student.getEndTime(),
                faculty.getStartTime(), faculty.getEndTime())) return null;

        List<String> explanation = new ArrayList<String>();
        double keywordSimilarity = keywordSimilarity(student.getKeywords(), faculty.getKeywords(), explanation);
        double interestSimilarity = textSimilarity(student.getInterest(), faculty.getInterest());
        double departmentSimilarity = textSimilarity(student.getMajor(), faculty.getDepartment());

        // Department alone is not enough: a recommendation must have at least
        // some evidence of shared or related research.
        if (keywordSimilarity <= 0.0 && interestSimilarity <= 0.0) return null;

        int score = (int)Math.round(keywordSimilarity * 55.0
                + interestSimilarity * 35.0 + departmentSimilarity * 10.0);
        if (score <= 0) return null;

        explanation.add("Research keyword contribution: "
                + String.format(Locale.ROOT, "%.1f", keywordSimilarity * 55.0) + "/55");
        explanation.add("Research-interest contribution: "
                + String.format(Locale.ROOT, "%.1f", interestSimilarity * 35.0) + "/35");
        explanation.add("Department relevance contribution: "
                + String.format(Locale.ROOT, "%.1f", departmentSimilarity * 10.0) + "/10");
        return new MatchResult(faculty, Math.max(0, Math.min(100, score)), explanation);
    }

    /**
     * Greedily pairs each keyword with at most one keyword from the other list.
     * Similarity combines token overlap and phrase containment, so related
     * multi-word terms can receive partial credit rather than requiring exact
     * string equality. The final value is normalized to the 0-1 range.
     */
    private static double keywordSimilarity(List<String> first, List<String> second,
                                            List<String> explanation) {
        List<String> a = cleanKeywords(first);
        List<String> b = cleanKeywords(second);
        if (a.isEmpty() || b.isEmpty()) return 0.0;

        boolean[] usedA = new boolean[a.size()];
        boolean[] usedB = new boolean[b.size()];
        double total = 0.0;
        int matches = 0;
        while (true) {
            double best = 0.0;
            int bestA = -1;
            int bestB = -1;
            for (int i = 0; i < a.size(); i++) {
                for (int j = 0; j < b.size(); j++) {
                    if (usedA[i] || usedB[j]) continue;
                    double similarity = textSimilarity(a.get(i), b.get(j));
                    if (similarity > best) {
                        best = similarity;
                        bestA = i;
                        bestB = j;
                    }
                }
            }
            if (bestA < 0 || best < 0.30) break;
            usedA[bestA] = true;
            usedB[bestB] = true;
            total += best;
            matches++;
            explanation.add("Related keyword: " + a.get(bestA) + " ↔ " + b.get(bestB)
                    + " (" + Math.round(best * 100.0) + "%)");
        }
        return total / Math.max(a.size(), b.size());
    }

    private static List<String> cleanKeywords(List<String> keywords) {
        List<String> cleaned = new ArrayList<String>();
        if (keywords == null) return cleaned;
        Set<String> seen = new LinkedHashSet<String>();
        for (String keyword : keywords) {
            String value = normalize(keyword);
            if (!value.isEmpty() && seen.add(value)) cleaned.add(value);
        }
        return cleaned;
    }

    /** Token Jaccard similarity with a boost for exact or contained phrases. */
    private static double textSimilarity(String first, String second) {
        String a = normalize(first);
        String b = normalize(second);
        if (a.isEmpty() || b.isEmpty()) return 0.0;
        if (a.equals(b)) return 1.0;
        if (a.contains(b) || b.contains(a)) return 0.85;

        Set<String> aTokens = tokens(a);
        Set<String> bTokens = tokens(b);
        if (aTokens.isEmpty() || bTokens.isEmpty()) return 0.0;
        Set<String> intersection = new LinkedHashSet<String>(aTokens);
        intersection.retainAll(bTokens);
        Set<String> union = new LinkedHashSet<String>(aTokens);
        union.addAll(bTokens);
        double jaccard = (double)intersection.size() / union.size();
        double coverage = (double)intersection.size()
                / Math.min(aTokens.size(), bTokens.size());
        return Math.min(1.0, jaccard * 0.65 + coverage * 0.35);
    }

    private static Set<String> tokens(String value) {
        Set<String> result = new LinkedHashSet<String>();
        for (String token : value.toLowerCase(Locale.ROOT).split("[^a-z0-9]+")) {
            if (token.length() > 1) result.add(token);
        }
        return result;
    }

    private static String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", " ").replaceAll("\\s+", " ").trim();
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