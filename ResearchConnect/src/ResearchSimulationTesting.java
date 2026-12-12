import java.util.List;

public class ResearchSimulationTesting {
    public static void main(String[] args) throws Exception {
        PersonBuilder builder = new PersonBuilder();
        List<Person> studentRecords = builder.PersonList("src/StudentData.xlsx", true);
        List<Person> facultyRecords = builder.PersonList("src/FacultyData.xlsx", false);
        java.util.ArrayList<Student> students = new java.util.ArrayList<Student>();
        java.util.ArrayList<Faculty> faculty = new java.util.ArrayList<Faculty>();
        for (Person person : studentRecords) if (person instanceof Student) students.add((Student) person);
        for (Person person : facultyRecords) if (person instanceof Faculty) faculty.add((Faculty) person);
        ResearchSimulation.Result required = ResearchSimulation.run(students, faculty, 500, 100);
        check(required.getStudents() == 500, "The required simulation must process 500 students.");
        check(required.getFaculty() == 100, "The required simulation must process 100 faculty members.");
        check(required.getMentorshipComparisons() == 50000, "Mentorship comparisons must equal students times faculty.");
        check(required.getPossibleFacultyPairs() == 4950, "One hundred faculty members must produce 4,950 unique pairs.");
        check(required.getTopFiveMentorRecommendations() > 0, "The simulation should count top-five mentor recommendations.");
        check(required.getTopCollaborations().size() == 5, "The simulation should return the top five faculty collaborations.");
        ResearchSimulation.Result expanded = ResearchSimulation.run(students, faculty, 40, 12);
        check(expanded.getMentorshipComparisons() == 480, "Simulation comparison counts must scale with the selected dataset size.");
        check(expanded.getPossibleFacultyPairs() == 66, "Faculty pair counts must be calculated correctly.");
        System.out.println("500 x 100 simulation: " + required.getMentorshipComparisons()
                + " mentorship comparisons, " + required.getPossibleFacultyPairs()
                + " faculty pairs, " + required.getEligibleMentorships()
                + " eligible mentorships, " + required.getEligibleFacultyPairs()
                + " eligible collaborations, " + required.getTopFiveMentorRecommendations()
                + " top-five mentor recommendations, and " + required.getInterdisciplinaryPairs()
                + " interdepartmental pairs.");
        System.out.println("40 x 12 variable-size simulation: " + expanded.getMentorshipComparisons()
                + " mentorship comparisons and " + expanded.getPossibleFacultyPairs() + " faculty pairs.");
        System.out.println("All ResearchSimulationTesting checks passed.");
    }

    private static void check(boolean condition, String message) {
        if (!condition) throw new AssertionError(message);
    }
}
