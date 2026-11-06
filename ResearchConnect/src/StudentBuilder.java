import java.util.*;
import java.time.format.DateTimeFormatter;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * @author: Sidney Patterson
 * @version: 11 / 05 / 26
 * Builds Student objects from a .xlsx file
 */

public class StudentBuilder {
	public static void main(String args[]) throws EncryptedDocumentException, IOException {
		
		// File to be read
		String fileName = new String("src/StudentData.xlsx"); 
		
		// Finds the file and opens a stream
		File readFile = new File(fileName); 
		FileInputStream stream = new FileInputStream(readFile);
		
		// Opens the sheet
		Workbook wb = WorkbookFactory.create(stream);
		Sheet sheet0 = wb.getSheetAt(0);
		
		// Creates a list to hold the student objects
		List<Student> studentList = new ArrayList<>();
		
		// Loop through all rows, start at 1 to skip header
		for (int i = 1; i < sheet0.getLastRowNum(); i++) {
			
			// Tracks the row
			Row row = sheet0.getRow(i);
			if (row.getCell(0) != null) {
				// Get basic cell values
				int id = (int) row.getCell(0).getNumericCellValue();
				String first = row.getCell(1).getStringCellValue();
				String last = row.getCell(2).getStringCellValue();
				String major = row.getCell(3).getStringCellValue();
				String interest = row.getCell(4).getStringCellValue();
				
				// Create a list from the values in the Keywords cell
				ArrayList<String> keywords = new ArrayList<>(Arrays.asList(row.getCell(5).getStringCellValue().split(", ")));
				
				// Get and properly format the time values from the Start and End time cells
                String start = row.getCell(6).getLocalDateTimeCellValue().format(DateTimeFormatter.ofPattern("HH:mm"));
                String end = row.getCell(7).getLocalDateTimeCellValue().format(DateTimeFormatter.ofPattern("HH:mm"));
                				
				// Instantiate the object and add it to the list
		        Student student = new Student(id, first, last, major, interest, keywords, start, end);
		        System.out.println(student);
		        studentList.add(student);
			}
		}
		
		wb.close();
		stream.close();
	}
}
