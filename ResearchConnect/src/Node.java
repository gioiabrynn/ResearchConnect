import java.util.LinkedList;
import java.util.Queue;

/**
 * Supporting class for the Binary Tree data structure
 * @author Sidney Patterson
 * @version 11/9/2026
 */
public class Node {
	// Node with data and two pointers to the left and right children
    private Person data;
    private Node left;
    private Node right;
    
    // Constructor
    public Node(Person data) {
        this.data = data;
    }
    
    /** Recursively prints the full tree in ascending ID order
     * 
     * @param t The root of the tree to print
     * @param verbose 'true' to print full data for each person, 'false' to print only ID and Name
     */
    public static void printTree(Node t, boolean verbose) {
	    if (t == null) {
	        return;
	    }

	    // Go to smallest ID first
	    printTree(t.getLeft(), verbose);

	    // Prints the current person
	    if (verbose) {
	    	System.out.println(t.getData());
	    } else {
	    	System.out.println(t.getData().getId() + ", " + t.getData().getName());
	    }
	    

	    // Goes to the right, from the leftmost node
	    printTree(t.getRight(), verbose);
    }
    
    /**
	 * Finds a person by ID number using a loop.
	 * 
	 * @param target The ID number
	 * @param root The root node of the tree to search through
	 * @return Person The person with the desired ID
	 */
	public static Person findByID(int target, Node root) {
		Node current = root;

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
	 * Inserts a new Person into the tree.
	 * 
	 * @param person The new Person object to be added
	 * @param root The root node of the binary tree
	 * @return Node The root node of the updated tree
	 */
	public static Node add(Person person, Node root) {
		// Handles nonexistent person
		if (person == null) {
	        return root;
	    }
		
		// Handles nonexistent tree
	    if (root == null) {
	        return new Node(person);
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
	 * Updates a Person's information, if the ID changes, removes and re-inserts to maintain BST sorting.
	 * 
	 * @param root The root node of the binary tree
	 * @param target The current ID of the person to update
	 * @param person The Person object containing the updated details
	 * @return Node The root node of the updated tree
	 */
	public static Node update(int target, Node root, Person person) {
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
	    Node current = root;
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
	 * Removes a person by ID and restores BST sorting.
	 * 
	 * @param target The ID number of the person to remove
	 * @param root The root node of the binary tree
	 * @return The updated root node of the tree
	 */
	public static Node removeByID(int target, Node root) {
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
	        Node successor = root.getRight();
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
    
    /**
	 * Helper method to swap the Person data stored inside two nodes.
	 */
	public static void swapPersonData(Node parent, Node child) {
		Person temp = parent.getData();
		parent.setData(child.getData());
		child.setData(temp);
	}    

    // Getters
    public Person getData() {return data;}
    public Node getLeft() {return left;}
    public Node getRight() {return right;}
    
    
    // Setters
    public void setData(Person data) {this.data = data;}
    public void setLeft(Node left) {this.left = left;}
    public void setRight(Node right) {this.right = right;}
    
    @Override
	public String toString() {
    	return data.getId() + ", " + data.getFirst() + " " + data.getLast();
    }
}
