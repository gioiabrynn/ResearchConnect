import java.util.*;

/**
 * ResearchRepository is an interface that implements the repository contract.
 * 
 * @author Benjamin Huynh
 * @version 11/2/2026
 */
public interface ResearchRepository 
{
	/**
	 * Finds a person by ID number.
	 * @param id the ID number
	 */
	public default Person findByID(int id, ArrayList<Person> a)
	{
		int left = 0;
		int right = a.size() - 1;
		
		while (left <= right)
		{
			int mid = left + (right - left) / 2;
			
			if (a.get(mid).getId() == id)
				return a.get(mid);
			else if (a.get(mid).getId() > id)
				right = mid - 1;
			else
				left = mid + 1;
		}
		
		return null;
	}
	
	/**
	 * Adds a person into the list.
	 */
	public void add();
	
	/**
	 * Updates a person's information.
	 */
	public void update();
	
	/**
	 * Deletes a person by ID.
	 */
	public void removeByID();
}
