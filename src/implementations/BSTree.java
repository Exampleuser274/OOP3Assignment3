package implementations;

import java.io.Serializable;
import java.util.NoSuchElementException;
import java.util.Stack;
import utilities.*;

/**
 * A concrete Binary Search Tree (BST) implementation for use in CPRG 304
 * at SAIT.
 * <p>
 * This class implements {@link BSTreeADT} and provides full functionality
 * for all standard BST operations, including insertion, search, removal of
 * minimum and maximum nodes, and three styles of tree traversal via
 * iterators. Elements are ordered using the natural lexicographic ordering
 * of {@link String} via {@link String#compareTo(String)}.
 * </p>
 *
 * <p><strong>Design Note – String-Specific Implementation:</strong><br>
 * This class is intentionally designed to store {@link String} elements only.
 * A fully reusable, type-safe design would use Java generics (e.g.,
 * {@code BSTree<E extends Comparable<? super E>>}), allowing any
 * {@link Comparable} type to be stored in the tree. Generic programming is
 * outside the scope of CPRG 304 and has therefore been omitted. All element
 * fields, parameters, and return types are fixed as {@link String} throughout
 * this class and its implementations.
 * </p>
 */
public class BSTree implements BSTreeADT, Serializable
{
	// We declare this to make sure everything is consistent 
	private static final long serialVersionUID = 1L;
	
	// height, size and root variables
	private int height;
	private int size;
	private BSTreeNode root;

	/**
	 * Returns the root node of the tree
	 * 
	 * @return the root BSTreeNode
	 * @throws NullPointerException if the root is null
	 */
	@Override
	public BSTreeNode getRoot() throws NullPointerException {
		if (this.root==null) {
			throw new NullPointerException();
		}
		return root;
	}
	/**
	 * returns the height of the BSTree
	 * @return the height of the tree
	 */
	@Override
	public int getHeight() {

		return height;
	}
	
	/**
	 * Recursively calculates the height of the tree or subtree.
	 *
	 * @param node the root node of the subtree
	 * @return the height of the subtree, or 0 if empty
	 */
	private int calculateHeight(BSTreeNode node) {

	    // An empty subtree has a height of zero.
	    if (node == null) {
	        return 0;
	    }

	    // Calculate the height of both subtrees.
	    int leftHeight = calculateHeight(node.getLeft());
	    int rightHeight = calculateHeight(node.getRight());

	    // Return the height of the tallest subtree plus the current node.
	    return Math.max(leftHeight, rightHeight) + 1;
	}

	/**
	 * returns the size of the BSTree
	 * @return the size of the tree
	 */
	@Override
	public int size() {

		return this.size;
	}
	/**
	 * returns true if the tree is empty
	 * @return true if the size is 0, else return false
	 */
	@Override
	public boolean isEmpty() {
		if (size==0) {
			return true;
		}else {
			return false;	
		}
	}
	/**
	 * empties the BSTree
	 * sets size and height to 0 and root to null
	 */
	@Override
	public void clear() {
		this.root = null;
		this.size = 0;
		this.height = 0;
		
	}
	/**
	 * returns true if the tree contains the specified string
	 * @param entry the string being searched for
	 * @return true if the tree contains the supplied string, false otherwise
	 * @throws NullPointerException if entry is null
	 */
	@Override
	public boolean contains(String entry) throws NullPointerException {
		if (entry == null) {
			throw new NullPointerException();
		}
		
		if(root == null) {
			return false;
		}
		BSTreeNode pos = this.root;
		boolean found = false;
		while(!found) {
			if (pos.getElement().equals(entry)){
				found = true;
			}else if (entry.compareTo(pos.getElement())<0) {
				if (pos.getLeft()==null) {
					return found;
				}else {
					pos = pos.getLeft();
				}
			}else {
				if (pos.getRight()==null) {
					return found;
				}else {
					pos = pos.getRight();
				}
			}
		}
		
		
		return found;
	}
	/**
	 * searches for specified string and returns the node
	 * @param entry the string being searched for
	 * @return the node if it is found, otherwise null
	 * @throws NullPointerException if entry is null
	 */
	@Override
	public BSTreeNode search(String entry) throws NullPointerException {
		if (entry == null) {
			throw new NullPointerException();
		}
		
		if(root == null) {
			return null;
		}
		BSTreeNode pos = this.root;
		BSTreeNode node = null;
		while(node==null) {
			if (pos.getElement().equals(entry)){
				node = pos;
			}else if (entry.compareTo(pos.getElement())<0) {
				if (pos.getLeft()==null) {
					return node;
				}else {
					pos = pos.getLeft();
				}
			}else {
				if (pos.getRight()==null) {
					return node;
				}else {
					pos = pos.getRight();
				}
			}
		}
		
		
		return node;
	}
	/**
	 * adds the supplied string to the BSTree
	 * @param newEntry the string being added
	 * @return true if the string is added, false otherwise
	 * @throws NullPointerException if newEntry is null
	 */
	@Override
	public boolean add(String newEntry) throws NullPointerException {
		if (newEntry==null) {
			throw new NullPointerException();
		}
		if (this.root==null) {
			this.root = new BSTreeNode(newEntry);
			this.size = 1;
			this.height = 1;
			return true;
		}
		if( this.contains(newEntry)) {
			return false;
		}
		int depth = 1;
		boolean placed=false;
		BSTreeNode pos = this.root;
		while(!placed) {
			if(newEntry.compareTo(pos.getElement())<0) {
				if(pos.getLeft()==null) {
					pos.setLeft(new BSTreeNode(newEntry));
					
					this.size +=1;
					depth+=1;
					if (this.height < depth) {
						this.height+=1;
					}
					placed=true;
				}else {
					pos = pos.getLeft();
					depth+=1;
				}
			}else {
				if(pos.getRight()==null) {
					pos.setRight(new BSTreeNode(newEntry));
					this.size +=1;
					depth+=1;
					if (this.height < depth) {
						this.height+=1;
					}
					placed = true;
				}else {
					pos = pos.getRight();
					depth+=1;
				}
			}
		}
		return placed;
	}
	/**
	 * finds and returns the minimum value of the tree
	 * @return the BSTreeNode with the smallest value
	 */
	@Override
	public BSTreeNode findMin() {
		BSTreeNode pos = root;
		if(root==null) {
			return root;
		}
		while(pos.getLeft()!=null) {
			pos = pos.getLeft();
		}
		return pos;
	}
	/**
	 * finds and returns the maximum value in the tree
	 * @return the BSTreeNode with the largest value
	 */
	@Override
	public BSTreeNode findMax() {
		BSTreeNode pos = root;
		if(root==null) {
			return root;
		}
		while(pos.getRight()!=null) {
			pos = pos.getRight();
		}
		return pos;
	}
	
	/**
	 * Finds and removes the BSTreeNode with the smallest value.
	 * Preserves its right child and recalculates the tree height.
	 *
	 * @return the removed BSTreeNode, or null if the tree is empty
	 */
	@Override
	public BSTreeNode removeMin() {
	    BSTreeNode pos = root;
	    BSTreeNode prev = root;

	    if (root == null) {
	        return root;
	    }

	    // Replace the root with its right child if it is the minimum.
	    if (root.getLeft() == null) {
	        root = root.getRight();
	        size--;
	        height = calculateHeight(root);
	        return pos;
	    }

	    // Find the smallest node in the tree.
	    while (pos.getLeft() != null) {
	        prev = pos;
	        pos = pos.getLeft();
	    }

	    // Preserve the right child of the removed node.
	    prev.setLeft(pos.getRight());
	    size--;
	    height = calculateHeight(root);
	    return pos;
	}
	
	/**
	 * Finds and removes the BSTreeNode with the largest value.
	 * Preserves its left child and recalculates the tree height.
	 *
	 * @return the removed BSTreeNode, or null if the tree is empty
	 */
	@Override
	public BSTreeNode removeMax() {
		BSTreeNode pos = root;
		BSTreeNode prev = root;
		if (root==null) {
			return root;
		}
		if (root.getRight()==null) {
			root = root.getLeft();
		    size--;
		    height = calculateHeight(root);
		    return pos;
		}
		while(pos.getRight()!=null) {
			prev = pos;
			pos = pos.getRight();
		}
		prev.setRight(pos.getLeft());
		size--;
		height = calculateHeight(root);
		
		return pos;
	}
	
	/**
	 * Recursively creates a copy of the tree structure and its elements
	 * so that changes to the original tree do not affect the iterators.
	 *
	 * @param node the node being copied
	 * @return the copied node, or null if the node is empty
	 */
	private BSTreeNode copyTree(BSTreeNode node) {

	    // Stop when there are no more nodes.
	    if (node == null) {
	        return null;
	    }

	    // Create a copy of the current node.
	    BSTreeNode copy = new BSTreeNode(node.getElement());

	    // Copy the left and right subtrees.
	    copy.setLeft(copyTree(node.getLeft()));
	    copy.setRight(copyTree(node.getRight()));

	    return copy;
	}

	/**
	 * creates a new in order iterator
	 * @return the new iterator
	 */
	@Override
	public Iterator inorderIterator() {
		return new bstInOrderIterator(copyTree(this.root));
	}

	//in order Iterator class
	private class bstInOrderIterator implements Iterator{
		private Stack<BSTreeNode> stack;
		
		/**
		 * constructor for the in order iterator
		 * @param root the root node of the BSTree
		 */
		public bstInOrderIterator(BSTreeNode root) {
			stack = new Stack<>();
			pushAllLeft(root);
		}

		/**
		 * checks if the temporary iterator stack has more values
		 * @return true if the stack contains more objects, false otherwise
		 */
		@Override
		public boolean hasNext() {

			return !stack.isEmpty();
		}
		
		/**
		 * Iterates to the next value in the tree.
		 *
		 * @return the current value
		 * @throws NoSuchElementException if no element to iterate to
		 */
		@Override
		public String next() throws NoSuchElementException {
		    if (!hasNext()) {
		        throw new NoSuchElementException();
		    }

		    BSTreeNode node = stack.pop();

		    if (node.right != null) {
		        pushAllLeft(node.right);
		    }

		    return node.getElement();
		}

		/**
		 * adds all left nodes to the stack as they are already sorted for in order iterator
		 * @param node
		 */
		private void pushAllLeft(BSTreeNode node) {
			while(node!=null) {
				stack.push(node);
				node = node.left;
			}
		}
		
	}

	/**
	 * creates a new pre order iterator and returns it
	 * @return the new pre order iterator
	 */
	@Override
	public Iterator preorderIterator() {
		return new bstPreOrderIterator(copyTree(this.root));
	}

	//Pre order iterator class
	private class bstPreOrderIterator implements Iterator{
		private Stack<BSTreeNode> stack;
		/**
		 * constructor for the pre order iterator
		 * @param root the root of the tree
		 */
		public bstPreOrderIterator(BSTreeNode root) {
			stack = new Stack<>();
			if (root!=null) {
				stack.push(root);
			}
		}
		/**
		 * checks if the temporary iterator stack has more values
		 * @return true if the stack contains more objects, false otherwise
		 */
		@Override
		public boolean hasNext() {
			return !stack.isEmpty();
		}
		/**
		 * iterates to the next object in pre order
		 * @return the current element
		 * @throws NoSuchElementException if no element to iterate to
		 */
		@Override
		public String next() throws NoSuchElementException {
			if(!hasNext()) {
				throw new NoSuchElementException();
			}
			BSTreeNode current = stack.pop();
			if (current.right!=null) {
				stack.push(current.getRight());
			}
			if(current.left!=null) {
				stack.push(current.getLeft());
			}
			return current.getElement();
		}
		
	}

	/**
	 * creates a new post order iterator
	 * @return the new post order iterator
	 */
	@Override
	public Iterator postorderIterator() {
		return new bstPostOrderIterator(copyTree(this.root));
	}

	//Post order iterator class
    private class bstPostOrderIterator implements Iterator{
    	private Stack<BSTreeNode> stack;
    	private BSTreeNode current;
    	private BSTreeNode lastVisited;
    	/**
    	 * constructor for post order iterator
    	 * @param root the root of the tree
    	 */
    	public bstPostOrderIterator(BSTreeNode root) {
    		stack = new Stack<>();
    		this.current = root;
    	}
    	/**
		 * checks if the temporary iterator stack has more values
		 * @return true if the stack contains more objects, false otherwise
		 */
		@Override
		public boolean hasNext() {
			return current != null || !stack.isEmpty();
		}
		/**
		 * iterates to the next object in post order
		 * @return the current element
		 * @throws NoSuchElementException if no element to iterate to
		 */
		@Override
		public String next() throws NoSuchElementException {
			if (!hasNext()) {
				throw new NoSuchElementException();
			}
			
			while (current!=null || !stack.isEmpty()) {
				if (current!=null) {
					stack.push(current);
					current = current.getLeft();
				}else {
					BSTreeNode peekNode = stack.peek();
					if (peekNode.right != null && lastVisited != peekNode.right) {
						current = peekNode.getRight();
					}else {
						lastVisited = stack.pop();
						return lastVisited.getElement();
					}
				}
			}
			throw new NoSuchElementException();
		}
    	
    }
}