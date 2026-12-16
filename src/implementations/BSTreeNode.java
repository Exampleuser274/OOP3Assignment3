package implementations;

import java.io.Serializable;

/**
 * A single node in a Binary Search Tree (BST), used as the building block
 * for BST implementations in CPRG 304 at SAIT.
 * <p>
 * Each node stores a {@link String} element and maintains references to its
 * left and right child nodes. The left child holds a value that is
 * lexicographically less than this node's element, and the right child holds
 * a value that is lexicographically greater, consistent with BST ordering
 * via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTreeNode<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the node. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its usages.
 * </p>
 */

public class BSTreeNode implements Serializable
{
	
	private static final long serialVersionUID = 1L;
	String node;
	BSTreeNode left;
	BSTreeNode right;
   
   private Metadata metadata;
   
   /**
    * Constructor for the BSTreeNode
    * @param node the String that the BSTreeNode stores
    */
   public BSTreeNode(String node) {
	super();
	this.node = node;
	
	this.metadata = new Metadata();
}
   /**
    * returns the string stored in the BSTreeNode
    * @return the String stored in the node
    */
   public String getElement() {
	return node;
   }
   
   /**
    * Sets the stored string to the supplied value
    * @param content the new node value
    */
   public void setElement(String content) {
	this.node = content;
   }
   
   /**
    * returns the left child node
    * @return the left child BSTreeNode
    */
   public BSTreeNode getLeft() {
	return left;
   }
   
   /**
    * sets the left child node to the supplied node
    * @param left the new left child node
    */
   public void setLeft(BSTreeNode left) {
	this.left = left;
   }
   
   /**
    * returns the right child node
    * @return the right child BSTreeNode
    */
   public BSTreeNode getRight() {
	return right;
   }
   
   /**
    * sets the right child node to the supplied value
    * @param right the new right child node
    */
   public void setRight(BSTreeNode right) {
	this.right = right;
   }
   
   /**
    * Returns the metadata associated with this error code.
    *
    * @return the node's metadata
    */
   public Metadata getMetadata() {
	return metadata;
   }
   
   /**
    * Sets the metadata associated with this error code.
    *
    * @param metadata the metadata to store
    */
   public void setMetadata(Metadata metadata) {
	this.metadata = metadata;
   }
}