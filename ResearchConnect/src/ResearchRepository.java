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
	public default <T> Optional<T> findByID(int id, ArrayList a)
	{
		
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
