import java.util.*;

/**
 * StudentRepository implements the ResearchRepository interface with the CRUD method.
 * 
 * @author Benjamin Huynh
 * @version 11/7/2026
 */
public class StudentRepository implements ResearchRepository
{
	// TODO: fix some of the methods like findByID and findAll
	ArrayList<Student> s = new ArrayList<>();
	HashMap<Student, Integer> sMap = new HashMap<>();
	Scanner in = new Scanner(System.in);
	private ResearchRepository studentRepository;
	
	/**
	 * Finds the information of a student by ID
	 * 
	 * @return student's information by ID
	 */
	public <T> Optional<T> findByID(int id)
	{
		return studentRepository.findByID(id);
	}
	
	/**
	 * Finds all students' information
	 * 
	 * @return all of the information of students
	 */
	public <T> List<T> findAll()
	{
		return studentRepository.findAll();
	}
	
	/**
	 * Adds a new student into the data
	 */
	public void add()
	{
		System.out.print("Enter Student ID: ");
		int id = in.nextInt();
		s.add(getInfo(id));
	}
	
	/**
	 * Updates a student's information
	 */
	public void update()
	{
		System.out.print("Enter Student ID: ");
		int id = in.nextInt();
		for (Student student : s)
		{
			if (student.getId() == id)
			{
				s.set(s.indexOf(s), getInfo(id));
				System.out.println("Updated "+ s);
			}
		}
	}
	
	/**
	 * Removes a student from the data by inputting their ID number to remove it.
	 */
	public void removeByID()
	{
		System.out.print("Enter Student ID: ");
		int id = in.nextInt();
		for (Student student : s)
		{
			if (student.getId() == id)
			{
				s.remove(student);
				System.out.println("Removed " + s);
				return;
			}
		}
	}
	
	/**
	 * Gather's information about the student
	 * 
	 * @param id Student's ID
	 * @return Student
	 */
	private Student getInfo(int id) {
		System.out.print("Enter student's first name: ");
		String first = in.nextLine();
		
		System.out.print("Enter student's last name: ");
		String last = in.nextLine();
		
		System.out.print("Enter student's major: ");
		String major = in.nextLine();
		
		System.out.print("Enter student's interest of research: ");
		String interest = in.nextLine();
		
		System.out.print("Enter student's research keywords as \"interest 1, interest 2, interest 3, ...\": ");
		ArrayList<String> keywords = new ArrayList<>(Arrays.asList(in.nextLine().split(", ")));
		
		System.out.print("Enter student's start availability time (HH:MM): ");
		String start = in.nextLine();
		
		System.out.print("Enter student's end availability time (HH:MM): ");
		String end = in.nextLine();
		
		return new Student(id, first, last, major, interest, keywords, start, end);
	}
}
