import java.util.Stack;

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
    
    // Tracks the number of steps performed
    private static long stepCounter = 0;
    
    // Constructor
    public Node(Person data) {
        this.data = data;
    }
    
    /**
     * Resets the step counter.
     */
    public static void resetStepCounter() {
        stepCounter = 0;
    }
    
    /**
     * Returns the current step count.
     *
     * @return Number of steps performed
     */
    public static long getStepCounter() {
        return stepCounter;
    }
    
    /**
     * Prints the tree in ascending ID order without recursion.
     */
    public static void printTree(Node root, boolean verbose) {
        Stack<Node> stack = new Stack<>();
        Node current = root;

        while (current != null || !stack.isEmpty()) {

            // Traverse left subtree
            while (current != null) {
                stack.push(current);
                current = current.getLeft();
            }

            // Process the next node
            current = stack.pop();
            stepCounter++;

            if (verbose) {
                System.out.println(current.getData());
            } else {
                System.out.println(
                    current.getData().getId() + ", " +
                    current.getData().getName()
                );
            }

            // Traverse right subtree
            current = current.getRight();
        }
    }

    /**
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
	    	stepCounter++;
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
	 * Inserts a person into the tree using iteration.
	 * 
	 * @param person The new Person object to be added
	 * @param root The root node of the binary tree
	 * @return Node The root node of the updated tree
	 */
    public static Node add(Person person, Node root) {
        stepCounter++;

        if (person == null) {
            return root;
        }

        if (root == null) {
            return new Node(person);
        }

        Node current = root;
        Node parent = null;

        while (current != null) {
            stepCounter++;
            parent = current;

            int currentId = current.getData().getId();

            if (person.getId() < currentId) {
                current = current.getLeft();
            } else if (person.getId() > currentId) {
                current = current.getRight();
            } else {
                System.out.println(
                    "A person with the ID '" + person.getId()
                    + "' already exists, no changes made"
                );
                return root;
            }
        }

        Node newNode = new Node(person);

        if (person.getId() < parent.getData().getId()) {
            parent.setLeft(newNode);
        } else {
            parent.setRight(newNode);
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
	            root = remove(target, root);
	            root = add(person, root);
	        }
	        return root;
	    }

	    // If the IDs are the same, update as normal
	    Node current = root;
	    while (current != null) {
	    	stepCounter++;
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
	 * Removes a person by ID using iteration and restores BST sorting.
	 * 
	 * @param target The ID number of the person to remove
	 * @param root The root node of the binary tree
	 * @return The updated root node of the tree
	 */
	/**
     * 
     */
    public static Node remove(int target, Node root) {
        Node current = root;
        Node parent = null;

        // Find the node to remove
        while (current != null) {
            stepCounter++;

            int currentId = current.getData().getId();

            if (target == currentId) {
                break;
            }

            parent = current;

            if (target < currentId) {
                current = current.getLeft();
            } 
            else {
                current = current.getRight();
            }
        }

        // Target not found
        if (current == null) {
            return root;
        }

        // If the node has two children, find its in order successor
        if (current.getLeft() != null && current.getRight() != null) {
            Node successorParent = current;
            Node successor = current.getRight();

            while (successor.getLeft() != null) {
                stepCounter++;
                successorParent = successor;
                successor = successor.getLeft();
            }

            // Copy successor's data into the node being removed
            current.setData(successor.getData());

            // Remove the successor instead
            parent = successorParent;
            current = successor;
        }

        // At this point, current has at most one child
        Node child;

        if (current.getLeft() != null) {
            child = current.getLeft();
        } 
        else {
            child = current.getRight();
        }

        // Removing the root
        if (parent == null) {
            return child;
        }

        // Connect the parent to the remaining child
        if (parent.getLeft() == current) {
            parent.setLeft(child);
        } 
        else {
            parent.setRight(child);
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
