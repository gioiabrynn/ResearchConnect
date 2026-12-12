import java.util.ArrayList;

/**
 * Faculty is a class with information about a Person and their Department.
 * 
 * @author Benjamin Huynh, Sidney Patterson
 * @version 11 / 5 / 2026
 */

public class Faculty extends Person {
    private String department;

    /**
	 * @param department The faculty member's department
	 * Refer to Person for other parameters
	 */
    public Faculty(int id, String first, String last, String department, String interest, ArrayList<String> keywords, String start, String end) {
    	super(id, first, last, interest, keywords, start, end);
        this.department = department;
    }

    // Getters
    public String getDepartment() {return department;}
    
    // Setters
    public void setDepartment(String department) {
        this.department = department == null ? "" : department.trim();
    }

    // Custom toString() method
    @Override
    public String toString() {	
        return getFullId() + ", " + getName() + ", " + getDepartment() + ", " +
        	   getInterest() + ", " + getKeywords() + ", " + getAvailability();
    }
}