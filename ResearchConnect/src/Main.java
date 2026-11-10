import java.io.IOException;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

import org.apache.poi.EncryptedDocumentException;

public class Main {
	public static void main(String args[]) throws EncryptedDocumentException, IOException {
		PersonBuilder builder = new PersonBuilder();
		
		List<Person> studentList = builder.PersonList("src/StudentData.xlsx", true);
		List<Person> facultyList = builder.PersonList("src/FacultyData.xlsx", false);
		
		PersonBuilder tree = new PersonBuilder();
		
		BinaryTreeNode student = tree.PersonTree("src/StudentData.xlsx", true);
		BinaryTreeNode faculty = tree.PersonTree("src/FacultyData.xlsx", true);
		
		Queue<BinaryTreeNode> node = new ArrayDeque<BinaryTreeNode>();
		node.add(student);
		
		while (!node.isEmpty()) {
			BinaryTreeNode n = node.remove();
			System.out.println(n);
			
			if (n.getLeft() != null) {
				node.add(n.getLeft());
			}
			
			if (n.getRight() != null) {
				node.add(n.getRight());
			}
		}
	}
}
