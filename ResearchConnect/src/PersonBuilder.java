import java.util.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * @author: Sidney Patterson
 * @version: 11 / 06 / 26
 * Builds Student and Faculty objects from a .xlsx file
 */
public class PersonBuilder {
	// TODO: Add Binary Tree and HashMap
	
	/**
	 * Uses Person class to create a list of Students of Faculty members based on isStudent parameter
	 * @param filePath The .xlsx file path, e.g. "src/PersonData.xlsx"
	 * @param isStudent 'true' for Students, 'false' for Faculty
	 * @return List<Person> A list of either Students or Faculty members
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public List<Person> PersonList(String filePath, boolean isStudent) throws EncryptedDocumentException, IOException {
		List<Person> personList = new ArrayList<>();
		
		// Opens file
		FileInputStream stream = new FileInputStream(new File(filePath));
		Workbook wb = WorkbookFactory.create(stream);
		Sheet sheet = wb.getSheetAt(0);
		
		// Loop through all rows of the sheet
		for (int i = 1; i <= sheet.getLastRowNum(); i++) {
			Row row = sheet.getRow(i);
			
			if (row.getCell(0) != null) {
				// Most fields are shared, major / department are on the same column.
				int id = (int) row.getCell(0).getNumericCellValue();
				String first = row.getCell(1).getStringCellValue();
				String last = row.getCell(2).getStringCellValue();
				String program = row.getCell(3).getStringCellValue(); // Major or Department
				String interest = row.getCell(4).getStringCellValue();
				ArrayList<String> keywords = new ArrayList<>(Arrays.asList(row.getCell(5).getStringCellValue().split(", ")));
				String start = row.getCell(6).getLocalDateTimeCellValue().format(DateTimeFormatter.ofPattern("HH:mm"));
				String end = row.getCell(7).getLocalDateTimeCellValue().format(DateTimeFormatter.ofPattern("HH:mm"));
				
				// Adds a Student or Faculty member depending on input
				if (isStudent) {
					personList.add(new Student(id, first, last, program, interest, keywords, start, end));
				} else {
					personList.add(new Faculty(id, first, last, program, interest, keywords, start, end));
				}
			}
		}
		
		wb.close();
		stream.close();
		
		return personList;
	}
	
	/**
	 * Creates a binary search tree.
	 * 
	 * @param filePath The .xlsx file path, e.g. "src/PersonData.xlsx"
	 * @param isStudent 'true' for Students, 'false' for Faculty
	 * @return Node The root node of the binary tree, or null if empty.
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	public Node PersonTree(String filePath, boolean isStudent) throws EncryptedDocumentException, IOException {
	    // Calls PersonList to make a list of all students automatically sorted by ID
	    List<Person> personList = PersonList(filePath, isStudent);
	    
	    if (personList == null || personList.isEmpty()) {
	        return null;
	    }
	    
	    return balancedBST(personList, 0, personList.size() - 1);
	}

	/**
	 * Makes a balanced binary search tree using recursion
	 * 
	 * @param personList A list of people sorted in ascending order by ID
	 * @param left The leftmost point of the list
	 * @param right The rightmost point of the list
	 * @return Node The root node of the binary search tree
	 */
	private Node balancedBST(List<Person> personList, int left, int right) {
	    // No elements left in this recusrive section
	    if (left > right) {
	        return null;
	    }
	    
	    // Pick the middle Person to stay balanced
	    int mid = left + (right - left) / 2;
	    Node root = new Node(personList.get(mid));
	    
	    // Recursively attach smaller IDs to the left and larger IDs to the right
	    root.setLeft(balancedBST(personList, left, mid - 1));
	    root.setRight(balancedBST(personList, mid + 1, right));
	    
	    return root;
	}

	public HashMap PersonMap(String filePath, boolean isStudent) throws EncryptedDocumentException, IOException {
		// Calls PersonList to make a list of all students automatically sorted by ID
		List<Person> personList = PersonList(filePath, isStudent);
		
		HashMap map = new HashMap();
		
		for (Person person : personList) {
			map.add(person);
		}
		
		return map;
	}

}
