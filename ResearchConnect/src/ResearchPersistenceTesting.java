import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

public class ResearchPersistenceTesting {
    public static void main(String[] args) throws Exception {
        PersonBuilder builder = new PersonBuilder();
        List<Person> original = builder.PersonList("src/StudentData.xlsx", true);
        File temporary = File.createTempFile("researchconnect-students-", ".xlsx");
        try {
            Files.copy(new File("src/StudentData.xlsx").toPath(), temporary.toPath(),
                    java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            ArrayList<Person> updated = new ArrayList<Person>(original);
            Student first = (Student) updated.get(0);
            first.setInterest(first.getInterest() + " Persistence Test");
            builder.savePersonList(temporary.getPath(), updated);
            List<Person> reloaded = builder.PersonList(temporary.getPath(), true);
            if (reloaded.size() != updated.size()) throw new AssertionError("Saved record count changed.");
            if (!((Student) reloaded.get(0)).getInterest().equals(first.getInterest())) {
                throw new AssertionError("Saved record changes were not persisted.");
            }
            System.out.println("Excel persistence round-trip passed.");
        } finally {
            Files.deleteIfExists(temporary.toPath());
        }

        ArrayList<Person> sorted = new ArrayList<Person>();
        Person one = new Student(1, "A", "One", "CS", "AI", new ArrayList<String>(), "9:00 AM", "12:00 PM");
        Person two = new Student(2, "B", "Two", "CS", "AI", new ArrayList<String>(), "9:00 AM", "12:00 PM");
        ResearchRepository.add(one, sorted);
        ResearchRepository.add(two, sorted);
        ResearchRepository.add(two, sorted);
        if (sorted.size() != 2) throw new AssertionError("Duplicate insertion changed the repository size.");
        if (ResearchRepository.findByID(2, sorted) != two) throw new AssertionError("Binary search did not find the record.");
        if (ResearchRepository.findByID(1, null) != null) throw new AssertionError("Null repository should return no record.");
        System.out.println("Repository duplicate and null-input checks passed.");
    }
}
