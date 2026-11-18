import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;

public class Main {
	public static void main(String args[]) throws EncryptedDocumentException, IOException {
		PersonBuilder builder = new PersonBuilder();
		
		List<Person> studentList = builder.PersonList("src/StudentData.xlsx", true);
		List<Person> facultyList = builder.PersonList("src/FacultyData.xlsx", false);
		
		Node studentTree = builder.PersonTree("src/StudentData.xlsx", true);
		Node facultyTree = builder.PersonTree("src/FacultyData.xlsx", true);
		
		HashMap studentMap = builder.PersonMap("src/StudentData.xlsx", true);
		HashMap facultyMap = builder.PersonMap("src/FacultyData.xlsx", true);
	}
}
