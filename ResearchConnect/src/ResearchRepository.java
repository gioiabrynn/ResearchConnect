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
	 * @param id The ID number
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
	 * Finds a person by ID number using a recursive search of a min-heap tree.
	 * @param id The ID number
	 * @param root The root node of the tree to search through
	 * @return Person The person with the desired ID
	 */
	public static Person findByID(int target, BinaryTreeNode root) {
	    // Node doesn't exist
	    if (root == null) {
	        return null;
	    }
	    
	    // Target ID found
	    if (root.getData().getId() == target) {
	        return root.getData();
	    }
	    
	    // Uses min-heap property; if the target ID is less than the current node's ID, go back
	    if (target < root.getData().getId()) {
	        return null;
	    }
	    
	    // Search the left subtree
	    Person leftResult = findByID(target, root.getLeft());
	    if (leftResult != null) {
	        return leftResult;
	    }
	    
	    // Otherwise, search the right subtree
	    return findByID(target, root.getRight());
	}
	
	/**
	 * TODO: Finds a person by ID number using a HashMap
	 * @param id The ID number
	 * @param map The HashMap to pull from
	 */
	
	

	/**
	 * Inserts a new Person into the list while maintaining its sort by ID.
	 * 
	 * @param array The array to add the person to
	 * @param person The persont to add to the array
	 * @return ArrayList<Person> The updated list of People
	 */
	public static List<Person> add(List<Person> array, Person person) {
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
	 * Inserts a new Person into the binary tree while maintaining the min-heap property.
	 * 
	 * @param root The root node of the binary tree
	 * @param person The new Person object to be added
	 * @return BinaryTreeNode The root node of the updated tree
	 */
	public static BinaryTreeNode add(BinaryTreeNode root, Person person) {
		BinaryTreeNode newNode = new BinaryTreeNode(person);
		
		// If the tree is empty, the new node becomes the root
		if (root == null) {
			return newNode;
		}
		
		// Finds the first available slot in the tree with a queue
		Queue<BinaryTreeNode> queue = new LinkedList<>();
		queue.add(root);
		
		while (!queue.isEmpty()) {
			BinaryTreeNode current = queue.poll();
			
			if (current.getLeft() == null) {
				current.setLeft(newNode);
				break;
			} else {
				queue.add(current.getLeft());
			}
			
			if (current.getRight() == null) {
				current.setRight(newNode);
				break;
			} else {
				queue.add(current.getRight());
			}
		}
		
		// Restore the heap
		BinaryTreeNode.restoreHeapUp(root, newNode);
		
		return root;
	}
	
	/**
	 * TODO: Adds a new Person to the HashMap
	 * @param person The Person to be added
	 * @param map The HashMap to add to
	 */
	

	
	/**
	 * Add a Person to all data structures simultaneously.
	 * Ensure all structures hold the same type of Person (Student / Faculty).
	 * 
	 * @param array Array to add to
	 * @param node Tree root to add to
	 * @param map HashMap to add to
	 * @param person Person to add into all of the structures
	 */
	public static void addToAll(List<Person> array, BinaryTreeNode node, Person person) { // Add HashMap
		add(array, person);
		add(node, person);
		// add(map, person);
	}
	
	/**
	 * Updates a Person's information in the sorted ArrayList.
	 * If the ID changes, removes and re-inserts to maintain sort order.
	 * 
	 * @param array The sorted ArrayList of people
	 * @param target The current ID of the person to update
	 * @param person The Person object containing the updated details
	 * @return Boolean True if the Person was found and updated, False otherwise
	 */
	public static boolean update(List<Person> array, int target, Person person) {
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
					add(array, person);
				}
				return true;
			} else if (array.get(mid).getId() < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		
		return false; // Person not found
	}

	/**
	 * Updates a Person's information in the min-heap BinaryTreeNode.
	 * If the ID changes, removes and re-inserts to maintain the min-heap property.
	 * 
	 * @param root The root node of the binary tree
	 * @param targetId The current ID of the person to update
	 * @param updatedPerson The Person object containing the updated details
	 * @return The updated root node of the tree
	 */
	public static BinaryTreeNode update(BinaryTreeNode root, int target, Person person) {
		// Handles empty / nonexistent tree or person
		if (root == null || person == null) {
			return root;
		}
		
		// If the ID didn't change, find the node and update its data in place
		if (target == person.getId()) {
			Queue<BinaryTreeNode> queue = new LinkedList<>();
			queue.add(root);
			
			while (!queue.isEmpty()) {
				BinaryTreeNode current = queue.poll();
				
				if (current.getData().getId() == target) {
					current.setData(person);
					return root;
				}
				
				// Uses min-heap property; if the target ID is less than the current node's ID, go back
				if (target >= current.getData().getId()) {
					if (current.getLeft() != null) {
						queue.add(current.getLeft());
					}
					if (current.getRight() != null) {
						queue.add(current.getRight());
					}
				}
			}
			return root;
		} else {
			// If ID changed, remove old entry and add updated one to keep heap
			if (findByID(target, root) != null) {
				root = removeByID(root, target);
				root = add(root, person);
			}
			return root;
		}
	}

	
	/**
	 * Removes a Person by ID from the ArrayList.
	 * 
	 * @param array The sorted ArrayList of people
	 * @param id The ID number of the person to remove
	 * @return Boolean True if found and removed, False if not found
	 */
	public static boolean removeByID(List<Person> array, int target) {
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
	 * Removes a person by ID from the min-heap BinaryTreeNode and restores heap order.
	 * 
	 * @param root The root node of the binary tree
	 * @param id The ID number of the person to remove
	 * @return The updated root node of the tree
	 */
	public static BinaryTreeNode removeByID(BinaryTreeNode root, int target) {
		return root; // Not finished
	}
	
	public static Person getInfo(Boolean isStudent) {
		Scanner in = new Scanner(System.in);
		String department = null;
		String major = null;
		
		System.out.print("Enter the faculty member's ID (After 'Z00'): ");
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
