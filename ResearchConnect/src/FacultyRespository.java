import java.util.*;

/**
 * FacultyRepository implements the ResearchRepository interface with the CRUD method.
 * 
 * @author Benjamin Huynh
 * @version 11/7/2026
 */
public class FacultyRespository implements ResearchRepository
{
	ArrayList<Faculty> f = new ArrayList<>();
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
		System.out.print("Enter Faculty ID: ");
		int id = in.nextInt();
		
		System.out.print("Enter faculty's first name: ");
		String first = in.nextLine();
		
		System.out.print("Enter faculty's last name: ");
		String last = in.nextLine();
		
		System.out.print("Enter faculty's department: ");
		String department = in.nextLine();
		
		System.out.print("Enter faculty's interest of research: ");
		String interest = in.nextLine();
		
		System.out.print("Enter faculty's research keywords (can be multiple): ");
		ArrayList<String> keywords = new ArrayList<String>();
		while(in.hasNext())
		{
			keywords.add(in.hasNext());
		}
		
		System.out.print("Enter faculty's start availability time: ");
		String start = in.nextLine();
		
		System.out.print("Enter faculty's end availability time: ");
		String end = in.nextLine();
		
		f.add(new Faculty(id, first, last, department, interest, keywords, start, end));
	}
	
	public void update()
	{
		System.out.print("Enter Faculty ID: ");
		int id = in.nextInt();
	}
	
	public void removeByID()
	{
		System.out.print("Enter Faculty ID: ");
		int id = in.nextInt();
		f.remove(id);
	}
}
