import java.util.ArrayList;
import java.util.List;

public final class ResearchSimulation {
    private ResearchSimulation() { }

    public static Result run(List<Student> sourceStudents, List<Faculty> sourceFaculty,
                             int studentCount, int facultyCount) {
        if (sourceStudents == null || sourceStudents.isEmpty()
                || sourceFaculty == null || sourceFaculty.isEmpty()) {
            throw new IllegalArgumentException("Student and faculty source datasets must both contain records.");
        }
        if (studentCount < 1 || facultyCount < 1 || studentCount > 10000 || facultyCount > 1000) {
            throw new IllegalArgumentException("Choose at least one record and no more than 10,000 students or 1,000 faculty.");
        }
        List<Student> students = expandStudents(sourceStudents, studentCount);
        List<Faculty> faculty = expandFaculty(sourceFaculty, facultyCount);
        long mentorshipComparisons = (long) students.size() * faculty.size();
        long eligibleMentorships = 0;
        long topFiveMentorRecommendations = 0;
        long mentorshipStart = System.nanoTime();
        List<StudentMatching.MatchResult> sampleMentors = new ArrayList<StudentMatching.MatchResult>();
        for (int i = 0; i < students.size(); i++) {
            List<StudentMatching.MatchResult> matches = StudentMatching.findMatches(students.get(i), faculty);
            eligibleMentorships += matches.size();
            topFiveMentorRecommendations += Math.min(5, matches.size());
            if (i == 0) sampleMentors.addAll(matches);
        }
        long mentorshipNanos = System.nanoTime() - mentorshipStart;

        long possiblePairs = (long) faculty.size() * (faculty.size() - 1) / 2;
        long collaborationStart = System.nanoTime();
        List<FacultyMatching.CollaborationResult> collaborations = FacultyMatching.findCollaborations(faculty);
        long collaborationNanos = System.nanoTime() - collaborationStart;
        long interdisciplinaryPairs = 0;
        long totalScore = 0;
        for (FacultyMatching.CollaborationResult collaboration : collaborations) {
            Faculty first = collaboration.getFirstFaculty();
            Faculty second = collaboration.getSecondFaculty();
            if (first.getDepartment() != null && second.getDepartment() != null
                    && !first.getDepartment().trim().isEmpty() && !second.getDepartment().trim().isEmpty()
                    && !first.getDepartment().trim().equalsIgnoreCase(second.getDepartment().trim())) interdisciplinaryPairs++;
            totalScore += collaboration.getScore();
        }
        List<FacultyMatching.CollaborationResult> topCollaborations =
                FacultyMatching.topCollaborationsFromResults(collaborations, 5);
        return new Result(students.size(), faculty.size(), mentorshipComparisons,
                eligibleMentorships, topFiveMentorRecommendations, mentorshipNanos, possiblePairs,
                collaborations.size(), collaborationNanos, interdisciplinaryPairs,
                collaborations.isEmpty() ? 0.0 : (double) totalScore / collaborations.size(), sampleMentors,
                topCollaborations);
    }

    private static List<Student> expandStudents(List<Student> source, int count) {
        List<Student> result = new ArrayList<Student>(count);
        int maxId = 0;
        for (Student s : source) if (s != null) maxId = Math.max(maxId, s.getId());
        for (int i = 0; i < count; i++) {
            Student template = source.get(i % source.size());
            if (template == null) continue;
            int id = i < source.size() ? template.getId() : ++maxId;
            String suffix = i < source.size() ? "" : " (Sim " + (i + 1) + ")";
            result.add(new Student(id, template.getFirst() + suffix, template.getLast(),
                    template.getMajor(), template.getInterest(), template.getKeywords(),
                    template.getStartTime(), template.getEndTime()));
        }
        return result;
    }

    private static List<Faculty> expandFaculty(List<Faculty> source, int count) {
        List<Faculty> result = new ArrayList<Faculty>(count);
        int maxId = 0;
        for (Faculty f : source) if (f != null) maxId = Math.max(maxId, f.getId());
        for (int i = 0; i < count; i++) {
            Faculty template = source.get(i % source.size());
            if (template == null) continue;
            int id = i < source.size() ? template.getId() : ++maxId;
            String suffix = i < source.size() ? "" : " (Sim " + (i + 1) + ")";
            result.add(new Faculty(id, template.getFirst() + suffix, template.getLast(),
                    template.getDepartment(), template.getInterest(), template.getKeywords(),
                    template.getStartTime(), template.getEndTime()));
        }
        return result;
    }

    public static final class Result {
        private final int students, faculty;
        private final long mentorshipComparisons, eligibleMentorships, topFiveMentorRecommendations, mentorshipNanos;
        private final long possibleFacultyPairs, eligibleFacultyPairs, collaborationNanos;
        private final long interdisciplinaryPairs;
        private final double averageCollaborationScore;
        private final List<StudentMatching.MatchResult> sampleMentors;
        private final List<FacultyMatching.CollaborationResult> topCollaborations;
        private Result(int students, int faculty, long mentorshipComparisons,
                       long eligibleMentorships, long topFiveMentorRecommendations, long mentorshipNanos,
                       long possibleFacultyPairs, long eligibleFacultyPairs,
                       long collaborationNanos, long interdisciplinaryPairs,
                       double averageCollaborationScore,
                       List<StudentMatching.MatchResult> sampleMentors,
                       List<FacultyMatching.CollaborationResult> topCollaborations) {
            this.students = students; this.faculty = faculty;
            this.mentorshipComparisons = mentorshipComparisons;
            this.eligibleMentorships = eligibleMentorships;
            this.topFiveMentorRecommendations = topFiveMentorRecommendations;
            this.mentorshipNanos = mentorshipNanos;
            this.possibleFacultyPairs = possibleFacultyPairs;
            this.eligibleFacultyPairs = eligibleFacultyPairs; this.collaborationNanos = collaborationNanos;
            this.interdisciplinaryPairs = interdisciplinaryPairs;
            this.averageCollaborationScore = averageCollaborationScore;
            this.sampleMentors = sampleMentors; this.topCollaborations = topCollaborations;
        }
        public int getStudents() { return students; }
        public int getFaculty() { return faculty; }
        public long getMentorshipComparisons() { return mentorshipComparisons; }
        public long getEligibleMentorships() { return eligibleMentorships; }
        public long getTopFiveMentorRecommendations() { return topFiveMentorRecommendations; }
        public long getMentorshipNanos() { return mentorshipNanos; }
        public long getPossibleFacultyPairs() { return possibleFacultyPairs; }
        public long getEligibleFacultyPairs() { return eligibleFacultyPairs; }
        public long getCollaborationNanos() { return collaborationNanos; }
        public long getInterdisciplinaryPairs() { return interdisciplinaryPairs; }
        public double getAverageCollaborationScore() { return averageCollaborationScore; }
        public List<StudentMatching.MatchResult> getSampleMentors() { return sampleMentors; }
        public List<FacultyMatching.CollaborationResult> getTopCollaborations() { return topCollaborations; }
    }
}
