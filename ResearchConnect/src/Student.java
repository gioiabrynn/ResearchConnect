import java.util.ArrayList;

/**
 * Student is a class with information about a Person and their Major.
 * 
 * @author Benjamin Huynh, Sidney Patterson
 * @version 11 / 5 / 2026
 */

public class Student extends Person {
    private String major;

    /**
	 * @param major The student's field of study
	 * Refer to Person for other parameters
	 */
    public Student(int id, String first, String last, String major, String interest, ArrayList<String> keywords, String start, String end) {
    	super(id, first, last, interest, keywords, start, end);
        this.major = major;
    }

    // Getters
    public String getMajor() {return major;}
    
    // Setters
    public void setMajor(String major) {
        this.major = major == null ? "" : major.trim();
    }

    // Custom toString() method
    @Override
    public String toString() {	
        return getFullId() + ", " + getName() + ", " + getMajor() + ", " +
        	   getInterest() + ", " + getKeywords() + ", " + getAvailability();
    }
}