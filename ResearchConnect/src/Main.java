import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;

public class Main {
	public static void main(String args[]) throws EncryptedDocumentException, IOException {
		PersonBuilder builder = new PersonBuilder();
		PersonBuilder tree = new PersonBuilder();
		
		List<Person> studentList = builder.PersonList("src/StudentData.xlsx", true);
		List<Person> facultyList = builder.PersonList("src/FacultyData.xlsx", false);
		
		Node student = tree.PersonTree("src/StudentData.xlsx", true);
		Node faculty = tree.PersonTree("src/FacultyData.xlsx", true);
	}
}
