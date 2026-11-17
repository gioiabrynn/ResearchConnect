import java.util.*;

/**
 * FacultyRepository implements the ResearchRepository interface with the CRUD method.
 * 
 * @author Benjamin Huynh, Sidney Patterson
 * @version 11/7/2026
 */
public class FacultyRespository implements ResearchRepository
{
	// TODO: fix some of the methods like findByID and findAll
	ArrayList<Faculty> f = new ArrayList<>();
	java.util.HashMap<Integer, Faculty> fMap = new java.util.HashMap<>();
	Scanner in = new Scanner(System.in);
	
	/**
	 * Updates a faculty's information
	 */
	
	/**
	public void update()
	{
		System.out.print("Enter Faculty ID: ");
		int id = in.nextInt();
		for (Faculty faculty : f)
		{
			if (faculty.getId() == id)
			{
				f.set(f.indexOf(f), getInfo(id));
				System.out.println("Updated "+ f);
			}
		}
	}
	
	/**
	 * Removes a faculty member from the data by inputting their ID number to remove it.
	 */
	
	/**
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
	
	/**
	 * Gather's information about the faculty member
	 * 
	 * @param id Faculty member's ID
	 * @return Faculty
	 */
	
	/**
	private Faculty getInfo() {
		System.out.print("Enter the faculty member's ID (After 'Z00'): ");
		int id = in.nextInt();
		
		System.out.print("Enter first name: ");
		String first = in.nextLine();
		
		System.out.print("Enter last name: ");
		String last = in.nextLine();
		
		System.out.print("Enter department: ");
		String department = in.nextLine();
		
		System.out.print("Enter research interest: ");
		String interest = in.nextLine();
		
		System.out.print("Enter research keywords as \"interest 1, interest 2, interest 3, ...\": ");
		ArrayList<String> keywords = new ArrayList<>(Arrays.asList(in.nextLine().split(", ")));
		
		System.out.print("Enter the start of the availability time (HH:MM): ");
		String start = in.nextLine();
		
		System.out.print("Enter the end of the availability time (HH:MM): ");
		String end = in.nextLine();
		
		return new Faculty(id, first, last, department, interest, keywords, start, end);
	}
	*/
}
