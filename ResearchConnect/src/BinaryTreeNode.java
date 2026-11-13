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
    
    public static void PrintTree(BinaryTreeNode t) {
    	Queue<BinaryTreeNode> node = new LinkedList<>();
    	node.add(t);
    	
    	while (!node.isEmpty()) {
    		BinaryTreeNode n = node.poll();
    		System.out.println(n);
    		
    		if (n.getLeft() != null) {
    			node.add(n.getLeft());
    		}
    		
    		if (n.getRight() != null) {
    			node.add(n.getRight());
    		}
    	}
    }
    
    /**
	 * Helper method to swap the Person data stored inside two nodes.
	 */
	public static void swapPersonData(BinaryTreeNode parent, BinaryTreeNode child) {
		Person temp = parent.getData();
		parent.setData(child.getData());
		child.setData(temp);
	}
	
	/**
	 * Goes down to target node, swaps data on the way back up.
	 */
	public static boolean restoreHeapUp(BinaryTreeNode current, BinaryTreeNode target) {
		if (current == null) {
			return false;
		}
		if (current == target) {
			return true;
		}
		
		// Check if target is in the left or right subtree
		if (restoreHeapUp(current.getLeft(), target)) {
			if (current.getLeft().getData().getId() < current.getData().getId()) {
				swapPersonData(current, current.getLeft());
			}
			return true;
		}
		
		if (restoreHeapUp(current.getRight(), target)) {
			if (current.getRight().getData().getId() < current.getData().getId()) {
				swapPersonData(current, current.getRight());
			}
			return true;
		}
		
		return false;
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
