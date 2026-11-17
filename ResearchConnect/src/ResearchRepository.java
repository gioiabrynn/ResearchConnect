import java.util.*;

/**
 * ResearchRepository is an interface that implements the repository contract.
 * 
 * @author Benjamin Huynh, Sidney Patterson
 * @version 11/12/2026
 */
public interface ResearchRepository {
	/**
	 * Finds a person by ID number using a binary search.
	 * 
	 * @param target The ID number
	 * @param array The array of people to search through 
	 * @return Person The person with the desired ID
	 */
	public static Person findByID(int target, List<Person> array) {
		int left = 0;
		int right = array.size() - 1;
		
		while (left <= right)
		{
			int mid = left + (right - left) / 2;
			
			if (array.get(mid).getId() == target)
				return array.get(mid);
			else if (array.get(mid).getId() > target)
				right = mid - 1;
			else
				left = mid + 1;
		}
		
		return null;
	}

	/**
	 * Inserts a new Person into the list while maintaining its sort by ID.
	 * 
	 * @param person The person to add to the array
	 * @param array The array to add the person to
	 * @return ArrayList<Person> The updated list of People
	 */
	public static List<Person> add(Person person, List<Person> array) {
		// Handles empty or nonexistent array
		if (array == null) {
			array = new ArrayList<>();
		}
		
		// Handles nonexistent person
		if (person == null) {
			return array;
		}
		
		int left = 0;
		int right = array.size() - 1;
		
		// Binary search to find the index to insert at
		while (left <= right) {
			int mid = left + (right - left) / 2;
			
			if (array.get(mid).getId() == person.getId()) {
				// Handles duplicate IDs
				System.out.println("The person you entered shares an ID with " + array.get(mid).getName());
				break;
			} else if (array.get(mid).getId() < person.getId()) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		
		// Insert the person at the sorted position
		array.add(left, person);
		return array;
	}
	
	/**
	 * Add a Person to all data structures simultaneously.
	 * Ensure all structures hold the same type of Person (Student / Faculty).
	 * 
	 * @param person Person to add into all of the structures
	 * @param array Array to add to
	 * @param node Tree root to add to
	 * @param map HashMap to add to
	 */
	public static void addToAll(Person person, List<Person> array, Node node, HashMap map) {
		add(person, array);
		Node.add(person, node);
		map.add(person);
	}
	
	/**
	 * Updates a Person's information in the sorted ArrayList.
	 * If the ID changes, removes and re-inserts to maintain sort order.
	 * 
	 * @param target The current ID of the person to update
	 * @param array The sorted ArrayList of people
	 * @param person The Person object containing the updated details
	 * @return Boolean True if the Person was found and updated, False otherwise
	 */
	public static boolean update(int target, List<Person> array, Person person) {
		// Handles empty / nonexistent array or person
		if (array == null || person == null) {
			return false;
		}
		
		// Binary Search for the correct ID
		int left = 0;
		int right = array.size() - 1;
		
		while (left <= right) {
			int mid = left + (right - left) / 2;
			
			if (array.get(mid).getId() == target) {
				// If ID didn't change, replace update as normal
				if (target == person.getId()) {
					array.set(mid, person);
				} else {
					// If ID changed, remove and re-insert to preserve sort
					array.remove(mid);
					add(person, array);
				}
				return true;
			} else if (array.get(mid).getId() < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		
		return false;
	}
	
	/**
	 * Update a Person in all data structures simultaneously.
	 * Ensure all structures hold the same type of Person (Student / Faculty).
	 * 
	 * @param person Person to update for all of the structures
	 * @param array Array to access
	 * @param node Tree root to access
	 * @param map HashMap to access
	 */
	public static void updateAll(int id, Person person, List<Person> array, Node node, HashMap map) {
		update(id, array, person);
		Node.update(id, node, person);
		map.update(id, person);
	}

	/**
	 * Removes a Person by ID from the ArrayList.
	 * 
	 * @param target The ID number of the person to remove
	 * @param array The sorted ArrayList of people
	 * @return Boolean True if found and removed, False if not found
	 */
	public static boolean remove(int target, List<Person> array) {
		// Handles empty / nonexistent array
		if (array == null || array.isEmpty()) {
			return false;
		}
		
		int left = 0;
		int right = array.size() - 1;
		
		while (left <= right) {
			int mid = left + (right - left) / 2;
			
			if (array.get(mid).getId() == target) {
				array.remove(mid);
				return true;
			} else if (array.get(mid).getId() < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		
		return false;
	}
	
	/**
	 * Remove a Person from all data structures simultaneously.
	 * Ensure all structures hold the same type of Person (Student / Faculty).
	 * 
	 * @param person Person to remove for all of the structures
	 * @param array Array to access
	 * @param node Tree root to access
	 * @param map HashMap to access
	 */
	public static void removeAll(int id, List<Person> array, Node node, HashMap map) {
		remove(id, array);
		Node.remove(id, node);
		map.remove(id);
	}
	
	public static Person getInfo(Boolean isStudent) {
		Scanner in = new Scanner(System.in);
		String department = null;
		String major = null;
		
		System.out.print("Enter the person's ID (After 'Z00'): ");
		int id = in.nextInt();
		
		in.nextLine();
		System.out.print("Enter first name: ");
		String first = in.nextLine();
		
		System.out.print(first);
		
		System.out.print("Enter last name: ");
		String last = in.nextLine();
		
		if (isStudent) {
			System.out.print("Enter major: ");
			major = in.nextLine();
		} else {
			System.out.print("Enter department: ");
			department = in.nextLine();
		}
		
		System.out.print("Enter research interest: ");
		String interest = in.nextLine();
		
		System.out.print("Enter research keywords as \"interest 1, interest 2, interest 3, ...\": ");
		ArrayList<String> keywords = new ArrayList<>(Arrays.asList(in.nextLine().split(", ")));
		
		System.out.print("Enter the start of the availability time (HH:MM): ");
		String start = in.nextLine();
		
		System.out.print("Enter the end of the availability time (HH:MM): ");
		String end = in.nextLine();
		
		in.close();
		
		if (isStudent) {
			return new Student(id, first, last, major, interest, keywords, start, end);
		} else {
			return new Faculty(id, first, last, department, interest, keywords, start, end);
		}
	}
}
