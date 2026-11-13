import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;

public class Main {
	public static void main(String args[]) throws EncryptedDocumentException, IOException {
		PersonBuilder builder = new PersonBuilder();
		
		List<Person> studentList = builder.PersonList("src/StudentData.xlsx", true);
		List<Person> facultyList = builder.PersonList("src/FacultyData.xlsx", false);
		
		PersonBuilder tree = new PersonBuilder();
		
		BinaryTreeNode student = tree.PersonTree("src/StudentData.xlsx", true);
		BinaryTreeNode faculty = tree.PersonTree("src/FacultyData.xlsx", true);
		
		BinaryTreeNode.PrintTree(student);
		BinaryTreeNode.PrintTree(faculty);
		System.out.println(ResearchRepository.findByID(228894, student));
		System.out.println(ResearchRepository.findByID(228894, studentList));
		
		Person updateFaculty = ResearchRepository.getInfo(false);
		// Person updateStudent = ResearchRepository.getInfo(true);
		System.out.println(ResearchRepository.update(faculty, 420110, updateFaculty));
		// System.out.println(ResearchRepository.update(studentList, 228894, updateStudent));
		
		BinaryTreeNode.PrintTree(faculty);
		
		ResearchRepository.removeByID(faculty, 420110);
		
		BinaryTreeNode.PrintTree(faculty);
	}
}
