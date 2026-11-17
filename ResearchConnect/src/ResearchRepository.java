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
	 * Finds a person by ID number using a loop.
	 * 
	 * @param target The ID number
	 * @param root The root node of the tree to search through
	 * @return Person The person with the desired ID
	 */
	public static Person findByID(int target, BinaryTreeNode root) {
		BinaryTreeNode current = root;

	    while (current != null) {
	        if (target == current.getData().getId()) {
	            return current.getData(); // Target ID matches current node's, return the node
	        } else if (target < current.getData().getId()) {
	            current = current.getLeft(); // Target ID is smaller than current, go left
	        } else {
	            current = current.getRight(); // Target ID is larger than current, go right
	        }
	    }

	    return null; // Target ID is not in the tree
	}
	
	/**
	 * TODO: Finds a person by ID number using a HashMap
	 * @param id The ID number
	 * @param map The HashMap to pull from
	 */
	
	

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
	 * Inserts a new Person into the tree.
	 * 
	 * @param person The new Person object to be added
	 * @param root The root node of the binary tree
	 * @return BinaryTreeNode The root node of the updated tree
	 */
	public static BinaryTreeNode add(Person person, BinaryTreeNode root) {
		// Handles nonexistent person
		if (person == null) {
	        return root;
	    }
		
		// Handles nonexistent tree
	    if (root == null) {
	        return new BinaryTreeNode(person);
	    }

	    int currentId = root.getData().getId();

	    // Goes left if the target is smaller than the current, right if larger
	    if (person.getId() < currentId) {
	        root.setLeft(add(person, root.getLeft()));
	    } else if (person.getId() > currentId) {
	        root.setRight(add(person, root.getRight()));
	    } else {
	    	// Handles equal IDs
	        System.out.println("A person with the ID '" + person.getId() + "' already exists, no changes made");
	    }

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
	 * @param person Person to add into all of the structures
	 * @param array Array to add to
	 * @param node Tree root to add to
	 * @param map HashMap to add to
	 */
	public static void addToAll(Person person, List<Person> array, BinaryTreeNode node) { // Add HashMap
		add(person, array);
		add(person, node);
		// add(map, person);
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
	 * Updates a Person's information, if the ID changes, removes and re-inserts to maintain BST sorting.
	 * 
	 * @param root The root node of the binary tree
	 * @param target The current ID of the person to update
	 * @param person The Person object containing the updated details
	 * @return BinaryTreeNode The root node of the updated tree
	 */
	public static BinaryTreeNode update(int target, BinaryTreeNode root, Person person) {
		// Handles nonexistent tree / person
		if (root == null || person == null) {
	        return root;
	    }

	    // If the target ID and person's ID differ, remove the old node and add the new one
	    if (target != person.getId()) {
	        if (findByID(target, root) != null) {
	            root = removeByID(target, root);
	            root = add(person, root);
	        }
	        return root;
	    }

	    // If the IDs are the same, update as normal
	    BinaryTreeNode current = root;
	    while (current != null) {
	        if (target == current.getData().getId()) {
	            current.setData(person);
	            break;
	        } else if (target < current.getData().getId()) {
	            current = current.getLeft();
	        } else {
	            current = current.getRight();
	        }
	    }
	    
	    return root;
	}

	
	/**
	 * Removes a Person by ID from the ArrayList.
	 * 
	 * @param target The ID number of the person to remove
	 * @param array The sorted ArrayList of people
	 * @return Boolean True if found and removed, False if not found
	 */
	public static boolean removeByID(int target, List<Person> array) {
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
	 * Removes a person by ID and restores BST sorting.
	 * 
	 * @param target The ID number of the person to remove
	 * @param root The root node of the binary tree
	 * @return The updated root node of the tree
	 */
	public static BinaryTreeNode removeByID(int target, BinaryTreeNode root) {
		// Handles nonexistent tree
		if (root == null) {
	        return null;
	    }

		// Recursive call to find the node to remove
	    if (target < root.getData().getId()) {
	        root.setLeft(removeByID(target, root.getLeft()));
	    } else if (target > root.getData().getId()) {
	        root.setRight(removeByID(target, root.getRight()));
	    } else {
	        // If the node has 0 children, remove it
	    	// If the child has 1 child, replace the node with its child
	        if (root.getLeft() == null) {
	            return root.getRight();
	        } else if (root.getRight() == null) {
	            return root.getLeft();
	        }

	        // If the node has 2 children
	        // Find the leftmost node in the right subtree
	        BinaryTreeNode successor = root.getRight();
	        while (successor.getLeft() != null) {
	            successor = successor.getLeft();
	        }

	        // Copy the successor's data into the current node
	        root.setData(successor.getData());

	        // Recursively delete the successor from the right subtree
	        root.setRight(removeByID(successor.getData().getId(), root.getRight()));
	    }

	    return root;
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
