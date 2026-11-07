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
	private ResearchRepository facultyRepository;
	
	/**
	 * Finds the information of a faculty by ID
	 * 
	 * @return Faculty's information by ID
	 */
	public <T> Optional<T> findByID()
	{
		return facultyRepository.findByID();
	}
	
	/**
	 * Finds all faculty information
	 * 
	 * @return all of the information of faculty
	 */
	public Iterable<Object> findAll()
	{
		return facultyRepository.findAll();
	}
	
	/**
	 * Adds a new faculty member into the data
	 */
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
	
	/**
	 * Updates a faculty's information
	 */
	public void update()
	{
		System.out.print("Enter Faculty ID: ");
		int id = in.nextInt();
		for (Faculty faculty : f)
		{
			if (faculty.getId() == id)
			{
				in.nextLine();
				
				System.out.print("Enter faculty's new first name: ");
				String newFirst = in.nextLine();
				
				System.out.print("Enter faculty's new last name: ");
				String newLast = in.nextLine();
				
				System.out.print("Enter faculty's new department: ");
				String newDep = in.nextLine();
				
				System.out.print("Enter faculty's new interest of research: ");
				String newInterest = in.nextLine();
				
				System.out.print("Enter faculty's new research keywords (can be multiple): ");
				ArrayList<String> newKeywords = new ArrayList<String>();
				while(in.hasNext())
				{
					newKeywords.add(in.hasNext());
				}
				
				System.out.print("Enter faculty's start availability time: ");
				String newStart = in.nextLine();
				
				System.out.print("Enter faculty's end availability time: ");
				String newEnd = in.nextLine();
				f.set(f.indexOf(f), new Faculty(id, newFirst, newLast, newDep, newInterest, newKeywords, newStart, newEnd));
				
				System.out.println("Updated "+ f);
			}
		}
	}
	
	/**
	 * Removes a faculty member from the data by inputting their ID number to remove it.
	 */
	public void removeByID()
	{
		System.out.print("Enter Student ID: ");
		int id = in.nextInt();
		for (Faculty faculty : f)
		{
			if (faculty.getId() == id)
			{
				f.remove(faculty);
				System.out.println("Removed " + f);
				return;
			}
		}
	}
}
