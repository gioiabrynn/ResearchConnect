import java.util.ArrayList;

/**
 * An abstract class for Student and Faculty to use, has ID, Name, Research topics, and Availability.
 * 
 * @author Benjamin Huynh, Sidney Patterson
 * @version 11 / 05 / 2026
 */

public abstract class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String researchInterest;
    private ArrayList<String> researchKeywords;
    private String startTime;
    private String endTime;

    /**
	 * Arguments for the Person constructor
	 * 
	 * @param id The person's ID
	 * @param firstName The person's first name
	 * @param lastName The person's last name
	 * @param researchInterest The person's research interest
	 * @param researchKeywords Keywords for a person's interest
	 * @param startTime The start of a person's availability
	 * @param endTime The end of a person's availability
	 */
    public Person(int id, String first, String last, String interest, ArrayList<String> keywords, String start, String end) {
        this.id = id;
        this.firstName = first;
        this.lastName = last;
        this.researchInterest = interest;
        this.researchKeywords = keywords;
        this.startTime = start;
        this.endTime = end;
    }

    // Getters
    public int getId() {return id;}
    public String getFullId() {return "Z00" + Integer.toString(id);}
    public String getFirst() {return firstName;}
    public String getLast() {return lastName;}
    public String getName() {return firstName + " " + lastName;}
    public String getInterest() {return researchInterest;}
    public ArrayList<String> getKeywords() {return researchKeywords;}
    public String getStartTime() {return startTime;}
    public String getEndTime() {return endTime;}
    public String getAvailability() {return getStartTime() + " - " + getEndTime();}
}