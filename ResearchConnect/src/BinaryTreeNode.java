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

    // Getters
    public Person getData() { return data; }
    public BinaryTreeNode getLeft() {return left;}
    public void setLeft(BinaryTreeNode left) {this.left = left;}
    public BinaryTreeNode getRight() {return right;}
    public void setRight(BinaryTreeNode right) {this.right = right;}
    
    @Override
	public String toString() {
    	return data.getFirst() + " " + data.getLast();
    }
}
