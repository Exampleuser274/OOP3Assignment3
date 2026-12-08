package implementations;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.EmptyStackException;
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
	int height;
	int size;
	BSTreeNode root;
	
	@Override
	public BSTreeNode getRoot() throws NullPointerException {
		if (this.root==null) {
			throw new NullPointerException();
		}
		return root;
	}

	@Override
	public int getHeight() {

		return height;
	}

	@Override
	public int size() {

		return this.size;
	}

	@Override
	public boolean isEmpty() {
		if (root==null) {
			return true;
		}else {
			return false;	
		}
	}

	@Override
	public void clear() {
		this.root = null;
		this.size = 0;
		this.height = 0;
		
	}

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

	@Override
	public BSTreeNode removeMin() {
		BSTreeNode pos = root;
		BSTreeNode prev = root;
		if (root==null) {
			return root;
		}
		if (root.getLeft()==null) {
			clear();
			return pos;
		}
		while(pos.getLeft()!=null) {
			prev = pos;
			pos = pos.getLeft();
		}
		prev.setLeft(null);
		size--;
		return pos;
	}

	@Override
	public BSTreeNode removeMax() {
		BSTreeNode pos = root;
		BSTreeNode prev = root;
		if (root==null) {
			return root;
		}
		if (root.getRight()==null) {
			clear();
			return pos;
		}
		while(pos.getRight()!=null) {
			prev = pos;
			pos = pos.getRight();
		}
		size--;
		prev.setRight(null);
		return pos;
	}

	@Override
	public Iterator inorderIterator() {
		return new bstInOrderIterator(this.root);
	}
	private class bstInOrderIterator implements Iterator{
		private Stack<BSTreeNode> stack;
		
		
		public bstInOrderIterator(BSTreeNode root) {
			stack = new Stack<>();
			pushAllLeft(root);
		}
		@Override
		public boolean hasNext() {

			return !stack.isEmpty();
		}

		@Override
		public String next() throws NoSuchElementException {
			BSTreeNode node = stack.pop();		
			if (node.right!=null) {
				pushAllLeft(node.right);
			}
			return node.getElement();
		}
		private void pushAllLeft(BSTreeNode node) {
			while(node!=null) {
				stack.push(node);
				node = node.left;
			}
		}
		
	}
	@Override
	public Iterator preorderIterator() {
		return new bstPreOrderIterator(this.root);
	}
	private class bstPreOrderIterator implements Iterator{
		private Stack<BSTreeNode> stack;
		public bstPreOrderIterator(BSTreeNode root) {
			stack = new Stack<>();
			if (root!=null) {
				stack.push(root);
			}
		}
		@Override
		public boolean hasNext() {
			return !stack.isEmpty();
		}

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
	@Override
	public Iterator postorderIterator() {
		return new bstPostOrderIterator(this.root);
	}
    private class bstPostOrderIterator implements Iterator{
    	private Stack<BSTreeNode> stack;
    	private BSTreeNode current;
    	private BSTreeNode lastVisited;
    	public bstPostOrderIterator(BSTreeNode root) {
    		stack = new Stack<>();
    		this.current = root;
    	}
		@Override
		public boolean hasNext() {
			return current != null || !stack.isEmpty();
		}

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