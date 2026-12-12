import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Locale;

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
    
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("h:mm a", Locale.US);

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
        this.researchKeywords = keywords == null
                ? new ArrayList<String>() : new ArrayList<String>(keywords);
        this.startTime = formatTime(start);
        this.endTime = formatTime(end);
    }

    // Getters
    public int getId() {return id;}
    public String getFullId() {return "Z00" + Integer.toString(id);}
    public String getFirst() {return firstName;}
    public String getLast() {return lastName;}
    public String getName() {return firstName + " " + lastName;}
    public String getInterest() {return researchInterest;}
    public ArrayList<String> getKeywords() {return new ArrayList<String>(researchKeywords);}
    public String getStartTime() {return formatTime(startTime);}
    public String getEndTime() {return formatTime(endTime);}
    public String getAvailability() {return getStartTime() + " - " + getEndTime();}
    
    
    
    public static String formatTime(String value) {
        if (value == null || value.trim().isEmpty()) {
            return "";
        }

        String timeValue = value.trim().toUpperCase(Locale.US);

        String[] patterns = {
            "h:mm a", "hh:mm a",
            "H:mm", "HH:mm",
            "H:mm:ss", "HH:mm:ss",
            "h:mm:ss a", "hh:mm:ss a"
        };

        for (String pattern : patterns) {
            try {
                LocalTime time = LocalTime.parse(
                    timeValue,
                    DateTimeFormatter.ofPattern(pattern, Locale.US)
                );

                return time.format(TIME_FORMAT);

            } catch (DateTimeParseException ignored) {
                // Try the next supported input format.
            }
        }

        return value.trim();
    }
    
    //Modifiers
    public void setFirstName(String firstName) {
        this.firstName = firstName == null ? "" : firstName.trim();
    }

    public void setLastName(String lastName) {
        this.lastName = lastName == null ? "" : lastName.trim();
    }

    public void setInterest(String researchInterest) {
        this.researchInterest = researchInterest == null
                ? "" : researchInterest.trim();
    }

    public void setKeywords(ArrayList<String> keywords) {
        this.researchKeywords = keywords == null
                ? new ArrayList<String>()
                : new ArrayList<String>(keywords);
    }

    public void setStartTime(String startTime) {
        this.startTime = formatTime(startTime);
    }

    public void setEndTime(String endTime) {
        this.endTime = formatTime(endTime);
    }
    
}