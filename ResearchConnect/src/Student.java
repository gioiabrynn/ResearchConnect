/**
 * Student is an abstract class which has information regarding Student's research interests.
 * 
 * @author Benjamin Huynh
 * @version 11/?/2026
 */
public abstract class Student 
{
	/**
	 * Data fields for the class Student
	 * 
	 */
	private int studentID;
	private String firstName;
	private String lastName;
	private String major;
	private String researchInt;
	private String researchWords;
	private String startTime;
	private String endTime;
	
	/**
	 * Argument constructors for the class Student
	 * 
	 * @param studentID the student's ID
	 * @param firstName the student's first name
	 * @param lastName the student's last name
	 * @param major the student's field of study
	 * @param researchInt the student's research interests
	 * @param researchWords the research keywords for a student
	 * @param startTime the start time for a student's availability
	 * @param endTime the end time for a student's availability
	 */
	public Student(int studentID, String firstName, String lastName, String major, String researchInt, String researchWords, String startTime, String
			endTime)
	{
		this.studentID = studentID;
		this.firstName = firstName;
		this.lastName = lastName;
		this.major = major;
		this.researchInt = researchInt;
		this.researchWords = researchWords;
		this.startTime = startTime;
		this.endTime = endTime;
	}
	
	/**
	 * Gets the ID number of a student
	 * @return ID number of a student
	 */
	public int getStudentID()
	{
		return studentID;
	}
	
	/**
	 * Gets the Stockton ID number of a student
	 * @return Stockton ID number of a student
	 */
	public String getStocktonStudentID()
	{
		return "Z00" + studentID;
	}
	
	
	
}
