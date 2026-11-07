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
	
	public <T> Optional<T> findByID()
	{
		return null;
	}
	
	public <T> Iterable<T> findAll()
	{
		return null;
	}
	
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
	
	public void update()
	{
		System.out.print("Enter Student ID: ");
		int id = in.nextInt();
	}
	
	public void removeByID()
	{
		System.out.print("Enter Student ID: ");
		int id = in.nextInt();
		s.remove(id);
	}
}
