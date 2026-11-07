import java.util.*;

/**
 * StudentRepository implements the ResearchRepository interface with the CRUD method.
 * 
 * @author Benjamin Huynh
 * @version 11/7/2026
 */
public class StudentRepository implements ResearchRepository
{
	ArrayList<Student> s = new ArrayList<>();
	Scanner in = new Scanner(System.in);
	private ResearchRepository studentRepository;
	
	/**
	 * Finds the information of a student by ID
	 * 
	 * @return student's information by ID
	 */
	public <T> Optional<T> findByID()
	{
		return studentRepository.findByID();
	}
	
	/**
	 * Finds all students' information
	 * 
	 * @return all of the information of students
	 */
	public Iterable<Object> findAll()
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
		
		System.out.print("Enter student's first name: ");
		String first = in.nextLine();
		
		System.out.print("Enter student's last name: ");
		String last = in.nextLine();
		
		System.out.print("Enter student's major: ");
		String major = in.nextLine();
		
		System.out.print("Enter student's interest of research: ");
		String interest = in.nextLine();
		
		System.out.print("Enter student's research keywords (can be multiple): ");
		ArrayList<String> keywords = new ArrayList<String>();
		while(in.hasNext())
		{
			keywords.add(in.hasNext());
		}
		
		System.out.print("Enter student's start availability time: ");
		String start = in.nextLine();
		
		System.out.print("Enter student's end availability time: ");
		String end = in.nextLine();
		
		s.add(new Student(id, first, last, major, interest, keywords, start, end));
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
				in.nextLine();
				
				System.out.print("Enter student's new first name: ");
				String newFirst = in.nextLine();
				
				System.out.print("Enter student's new last name: ");
				String newLast = in.nextLine();
				
				System.out.print("Enter student's new major: ");
				String newMajor = in.nextLine();
				
				System.out.print("Enter student's new interest of research: ");
				String newInterest = in.nextLine();
				
				System.out.print("Enter student's new research keywords (can be multiple): ");
				ArrayList<String> newKeywords = new ArrayList<String>();
				while(in.hasNext())
				{
					newKeywords.add(in.hasNext());
				}
				
				System.out.print("Enter student's start availability time: ");
				String newStart = in.nextLine();
				
				System.out.print("Enter student's end availability time: ");
				String newEnd = in.nextLine();
				s.set(s.indexOf(s), new Student(id, newFirst, newLast, newMajor, newInterest, newKeywords, newStart, newEnd));
				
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
}
