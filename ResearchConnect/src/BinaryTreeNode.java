import java.util.LinkedList;
import java.util.Queue;

/**
 * Supporting class for the Binary Tree data structure
 * @author Sidney Patterson
 * @version 11/9/2026
 */
public class BinaryTreeNode {
	// Node with data and two pointers to the left and right children
    private Person data;
    private BinaryTreeNode left;
    private BinaryTreeNode right;
    
    // Constructor
    public BinaryTreeNode(Person data) {
        this.data = data;
    }
    
    /** Recursively prints the full tree in ascending ID order
     * 
     * @param t The root of the tree to print
     * @param verbose 'true' to print full data for each person, 'false' to print only ID and Name
     */
    public static void printTree(BinaryTreeNode t, boolean verbose) {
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
	 * Helper method to swap the Person data stored inside two nodes.
	 */
	public static void swapPersonData(BinaryTreeNode parent, BinaryTreeNode child) {
		Person temp = parent.getData();
		parent.setData(child.getData());
		child.setData(temp);
	}    

    // Getters
    public Person getData() {return data;}
    public BinaryTreeNode getLeft() {return left;}
    public BinaryTreeNode getRight() {return right;}
    
    
    // Setters
    public void setData(Person data) {this.data = data;}
    public void setLeft(BinaryTreeNode left) {this.left = left;}
    public void setRight(BinaryTreeNode right) {this.right = right;}
    
    @Override
	public String toString() {
    	return data.getId() + ", " + data.getFirst() + " " + data.getLast();
    }
}
