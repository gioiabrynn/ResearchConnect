import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * @author: Sidney Patterson
 * @version: 11 / 06 / 26
 * Builds Student and Faculty objects from a .xlsx file
 */
public class PersonBuilder {
	//formatter allows the application to read cell values as text more consistently
	private final DataFormatter formatter = new DataFormatter(Locale.US);
	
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
		// Check to verify that the Excel file exists
		//
		File file = new File(filePath);

		if (!file.isFile()) {
		    throw new IOException("Could not find data file: " + file.getPath());
		}

		try (FileInputStream stream = new FileInputStream(file);
		     Workbook wb = WorkbookFactory.create(stream)) {

		    Sheet sheet = wb.getSheetAt(0);
		
			// Loop through all rows of the sheet
		    for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null || row.getCell(0) == null) {
                    continue;
                }

                try {
                    int id = (int) row.getCell(0).getNumericCellValue();
                    String first = cellText(row.getCell(1));
                    String last = cellText(row.getCell(2));
                    String program = cellText(row.getCell(3));
                    String interest = cellText(row.getCell(4));
                    ArrayList<String> keywords = parseKeywords(cellText(row.getCell(5)));
                    String start = cellTime(row.getCell(6));
                    String end = cellTime(row.getCell(7));
					// Adds a Student or Faculty member depending on input
                    if (isStudent) {
                        personList.add(new Student(id, first, last, program,
                                interest, keywords, start, end));
                    } else {
                        personList.add(new Faculty(id, first, last, program,
                                interest, keywords, start, end));
                    }
                } catch (RuntimeException ex) {
                    throw new IOException("Invalid data in row " + (i + 1)
                            + " of " + file.getName() + ": " + ex.getMessage(), ex);
                }
            }
        }
        return personList;
	}
	
    private String cellText(Cell cell) {
        return cell == null ? "" : formatter.formatCellValue(cell).trim();
    }

    private String cellTime(Cell cell) {
        if (cell == null) {
            return "";
        }
        if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.NUMERIC
                && org.apache.poi.ss.usermodel.DateUtil.isCellDateFormatted(cell)) {
            return cell.getLocalDateTimeCellValue()
                    .format(DateTimeFormatter.ofPattern("HH:mm"));
        }
        return cellText(cell);
    }

    private ArrayList<String> parseKeywords(String value) {
        ArrayList<String> keywords = new ArrayList<String>();
        if (value == null || value.trim().isEmpty()) {
            return keywords;
        }
        for (String keyword : value.split(",")) {
            if (!keyword.trim().isEmpty()) {
                keywords.add(keyword.trim());
            }
        }
        return keywords;
    }
	
	public void savePersonList(String filePath, List<? extends Person> people) throws IOException {
        File file = new File(filePath);
        Workbook workbook;
        if (file.isFile()) {
            try (FileInputStream stream = new FileInputStream(file)) {
                workbook = WorkbookFactory.create(stream);
            } catch (EncryptedDocumentException ex) {
                throw new IOException("Could not open data workbook: " + file.getName(), ex);
            }
        } else {
            workbook = new XSSFWorkbook();
            workbook.createSheet("ResearchConnect");
        }
        try (Workbook wb = workbook) {
            Sheet sheet = wb.getSheetAt(0);
            int last = sheet.getLastRowNum();
            for (int rowIndex = last; rowIndex >= 1; rowIndex--) {
                Row row = sheet.getRow(rowIndex);
                if (row != null) sheet.removeRow(row);
            }
            if (sheet.getRow(0) == null) {
                Row header = sheet.createRow(0);
                String[] labels = {"ID", "First Name", "Last Name", "Major / Department", "Research Interest", "Keywords", "Start Time", "End Time"};
                for (int i = 0; i < labels.length; i++) header.createCell(i).setCellValue(labels[i]);
            }
            int rowIndex = 1;
            for (Person person : people) {
                Row row = sheet.createRow(rowIndex++);
                row.createCell(0).setCellValue(person.getId());
                row.createCell(1).setCellValue(person.getFirst());
                row.createCell(2).setCellValue(person.getLast());
                row.createCell(3).setCellValue(person instanceof Student
                        ? ((Student) person).getMajor() : ((Faculty) person).getDepartment());
                row.createCell(4).setCellValue(person.getInterest());
                row.createCell(5).setCellValue(String.join(", ", person.getKeywords()));
                row.createCell(6).setCellValue(person.getStartTime());
                row.createCell(7).setCellValue(person.getEndTime());
            }
            try (FileOutputStream output = new FileOutputStream(file)) {
                wb.write(output);
            }
        }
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
		List<Person> people = PersonList(filePath, isStudent);
        people.sort((a, b) -> Integer.compare(a.getId(), b.getId()));
        return balancedBST(people, 0, people.size() - 1);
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
	    
	    root.setLeft(balancedBST(personList, left, mid - 1));
        root.setRight(balancedBST(personList, mid + 1, right));
	    
	    return root;
	}

	/**
     * Creates a hash map containing the selected records.
     *
     * @param filePath path to the Excel workbook
     * @param isStudent true to create students, false for faculty
     * @return populated custom HashMap
     * @throws EncryptedDocumentException if the workbook is encrypted
     * @throws IOException if the file cannot be read
     */
	public HashMap PersonMap(String filePath, boolean isStudent) throws EncryptedDocumentException, IOException {
				HashMap map = new HashMap();
        for (Person person : PersonList(filePath, isStudent)) {
            map.add(person);
        }
        return map;
	}

}