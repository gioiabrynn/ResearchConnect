import java.util.*;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * @author: Sidney Patterson
 * @version: 10 / 13 / 26
 * Reads single-column excel files.
 */

public class SingleLineReader {
	public static void main(String args[]) throws EncryptedDocumentException, IOException {
		
		// TODO: Replace with your .xlsx file, make sure your file is at the same level as pom.xml
		String fileName = new String("Stockton Departments.xlsx"); 
		/**
		 * Used:
		 * "Names2020_FirstNames_Sex_Top1000.xlsx"
		 * "Names_2010Census_Top1000.xlsx"
		 * "Stockton Departments.xlsx"
		 */
		
		// TODO: Change to however many values you need from the column
		int reps = 100; 
		
		// TODO: For every value in the sheet BEFORE the data you want, add 1 to this (default: 0)
		int startOffset = 0;
		
		// TODO: For every value in the sheet AFTER the data you want, add 1 to this (default: 0)
		int endOffset = 0;
		
		// TODO: If you need a column other than the first, change this (0 is the first column)
		int column = 0;
		
// ----------------------------------------------------------------------------------------------------------
		
		// Finds the file and opens a stream
		File readFile = new File(fileName); 
		FileInputStream stream = new FileInputStream(readFile);
		
		// Opens the sheet
		Workbook wb = WorkbookFactory.create(stream);
		Sheet sheet0 = wb.getSheetAt(0);
		
		Random rand = new Random();
		for (int i = 0; i < reps; i++) {
			int randomRowIndex = rand.nextInt(sheet0.getLastRowNum() +1 -endOffset -startOffset) +startOffset; 
			
			Row randomRow = sheet0.getRow(randomRowIndex);
			
			// TODO: Only uncomment this print statement if you need to debug the program
			// System.out.println("Row Index: " + randomRowIndex + " (Excel Row " + (randomRowIndex + 1) + ")");
			
			
			if (randomRow != null) {
				// Read a random row from your chosen column
				Cell cell0 = randomRow.getCell(column); 
				
				if (cell0 != null) {
					System.out.println(cell0);
				} else { // - - ! is so errors stick out more in the terminal
					System.out.println("[Cell is empty] - - - - - - - - - !");
				}
			} else {
				System.out.println("[Row is null] - - - - - - - - - - !");
			}
		}
		
		wb.close();
		stream.close();
	}
}