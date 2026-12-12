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

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private BSTreeNode root;
	private int size = 0;
	
	public BSTree() {
		this.root = null;
	}
	
	public BSTree(String element) {
		this.root = new BSTreeNode(element, null, null);
		size += 1;
	}

	@Override
	public BSTreeNode getRoot() throws NullPointerException {
		if (root == null) {
			throw new NullPointerException();
		}
		return root;
	}

	@Override
	public int getHeight() { 
		if (root == null) {
			return 0;
		}
		return getNodeHeight(root);
	}
	
	private int getNodeHeight(BSTreeNode node) {
		int leftHeight = 0;
		int rightHeight = 0;
		
		if (node.getLeft() != null) {
			leftHeight = getNodeHeight(node.getLeft());			
		}
		if (node.getRight() != null) {			
			rightHeight = getNodeHeight(node.getRight());
		}
		
		return 1 + Math.max(leftHeight, rightHeight);
	}

	@Override
	public int size() {
		return size;
	}

	@Override
	public boolean isEmpty() {
		if (size == 0) {
			return true;
		}
		return false;
	}

	@Override
	public void clear() {
		root = null;
		size = 0;
		
	}

	@Override
	public boolean contains(String entry) throws NullPointerException {
		if (entry == null) {
			throw new NullPointerException();
		}

		if (search(entry) != null) {
			return true;
		}
		return false;
	}

	@Override
	public BSTreeNode search(String entry) throws NullPointerException {
		if (entry == null) {
			throw new NullPointerException();
		}
		
		BSTreeNode current = root;
		
		while (current != null) {
			int comparison = entry.compareTo(current.getElement());
			
			if (comparison < 0) {
				if (current.getLeft() == null) {
					return null;
				}
				current = current.getLeft();
			
			}
			else if (comparison > 0){
				if (current.getRight() == null) {
					return null;
				}
				current = current.getRight();
			}
			else { // when element is found
				return current;
			}			
		}		
		return null;
	}

	@Override
	public boolean add(String newEntry) throws NullPointerException {
		if (newEntry == null) {
			throw new NullPointerException();
		}
		
		if (root == null) {
			root = new BSTreeNode(newEntry);
			size += 1;
			return true;
		}
		
		BSTreeNode current = root;
		
		while (current != null) {
			int comparison = newEntry.compareTo(current.getElement());
			
			if (comparison < 0) {
				if (current.getLeft() == null) {
					current.setLeft(new BSTreeNode(newEntry));
					size += 1;
					return true;
				}
				current = current.getLeft();					
			}
			else if (comparison > 0){
				if (current.getRight() == null) {
					current.setRight(new BSTreeNode(newEntry));
					size += 1;
					return true;
				}				
				current = current.getRight();
			}
			else { // if element already exists
				return false;
			}			
		}

		size += 1;
		return true;
	}

	@Override
	public BSTreeNode findMin() {
		if (root == null) {
			return null;
		}
		
		BSTreeNode current = root;
		
		while (current.getLeft() != null) {
			current = current.getLeft();
		}
		return current;
	}

	@Override
	public BSTreeNode findMax() {
		if (root == null) {
			return null;
		}
		
		BSTreeNode current = root;
		
		while (current.getRight() != null) {
			current = current.getRight();
		}
		return current;
	}

	@Override
	public BSTreeNode removeMin() {
		if (root == null) {
			return null;
		}
		
		if (root.getLeft() == null) {
			BSTreeNode min = root;
			root = root.getRight();
			size -= 1;
			return min;
		}
		
		BSTreeNode current = root;
		
		while (current.getLeft().getLeft() != null) {
			current = current.getLeft();
		}
		BSTreeNode min = current.getLeft();
		
		current.setLeft(min.getRight());
		min.setRight(null);
		size -= 1;
		return min;
	}

	@Override
	public BSTreeNode removeMax() {
		if (root == null) {
			return null;
		}
		
		if (root.getRight() == null) {
			BSTreeNode max = root;
			root = root.getLeft();
			size -= 1;
			return max;
		}
		
		BSTreeNode current = root;
		
		while (current.getRight().getRight() != null) {
			current = current.getRight();
		}
		BSTreeNode max = current.getRight();
		
		current.setRight(max.getLeft());
		max.setLeft(null);
		size -= 1;
		return max;
	}

	@Override
	public Iterator inorderIterator() {
		// putting everything in order
		BSTreeNode[] inorderCopy = new BSTreeNode[size];
		int copyIndex = 0;
		BSTreeNode[] stack = new BSTreeNode[size];
		int stackIndex = -1;
		BSTreeNode current = root;
		
		
		while (current != null || stackIndex >= 0) {
			
			// go very left till null
			while (current != null) {
				stackIndex += 1;
				stack[stackIndex] = current;
				current = current.getLeft();
			}
			
			//put last element in copy
			current = stack[stackIndex];
			inorderCopy[copyIndex] = current;
			copyIndex += 1;
			stack[stackIndex] = null;
			stackIndex -= 1;
			
			// move to right child 
			current = current.getRight();
		}
		
		return new Iterator() {
			int index = 0;

			/**
			 * Returns {@code true} if the iteration has more elements.
			 *
			 * @return {@code true} if there are remaining elements to iterate over
			 */
			@Override
			public boolean hasNext() {
				if (index < inorderCopy.length) {
					return true;
				}
				return false;
			}
			
			/**
			 * Returns the next {@link String} element in the iteration.
			 *
			 * @return the next {@link String} element in the iteration
			 * @throws NoSuchElementException if the iteration has no more elements
			 */
			@Override
			public String next() throws NoSuchElementException {
				if (!hasNext()) {
					throw new NoSuchElementException();
				}
				
				String element = inorderCopy[index].getElement();
				index += 1;
				return element;
			}
		};
		
	}

	@Override
	public Iterator preorderIterator() {
		// putting everything in order
		BSTreeNode[] preorderCopy = new BSTreeNode[size];
		int copyIndex = 0;
		BSTreeNode[] stack = new BSTreeNode[size];
		int stackIndex = -1;
		BSTreeNode current = root;
		
		
		while (current != null || stackIndex >= 0) {
			
			// go very left till null
			while (current != null) {
				preorderCopy[copyIndex] = current;
				copyIndex += 1;
				
				stackIndex += 1;
				stack[stackIndex] = current;
				current = current.getLeft();
			}
			
			current = stack[stackIndex];
			stack[stackIndex] = null;
			stackIndex -= 1;
			
			// move to right child 
			current = current.getRight();
		}
		
		return new Iterator() {
			int index = 0;

			/**
			 * Returns {@code true} if the iteration has more elements.
			 *
			 * @return {@code true} if there are remaining elements to iterate over
			 */
			@Override
			public boolean hasNext() {
				if (index < preorderCopy.length) {
					return true;
				}
				return false;
			}
			
			/**
			 * Returns the next {@link String} element in the iteration.
			 *
			 * @return the next {@link String} element in the iteration
			 * @throws NoSuchElementException if the iteration has no more elements
			 */
			@Override
			public String next() throws NoSuchElementException {
				if (!hasNext()) {
					throw new NoSuchElementException();
				}
				
				String element = preorderCopy[index].getElement();
				index += 1;
				return element;
			}
		};
	}

	@Override
	public Iterator postorderIterator() {
		// putting everything in order
		BSTreeNode[] postorderCopy = new BSTreeNode[size];
		int copyIndex = 0;
		BSTreeNode[] stack = new BSTreeNode[size];
		int stackIndex = -1;
		BSTreeNode current = root;
		BSTreeNode lastVisited = null;
		
		
		while (current != null || stackIndex >= 0) {
			
			// go very left till null
			while (current != null) {
				stackIndex += 1;
				stack[stackIndex] = current;
				current = current.getLeft();
			}
			
			BSTreeNode peekNode = stack[stackIndex];
			
			if (peekNode.getRight() != null && peekNode.getRight() != lastVisited) {
				current = peekNode.getRight();
			}
			else {
				
				postorderCopy[copyIndex] = peekNode;
				copyIndex += 1;
				
				stack[stackIndex] = null;
				stackIndex -= 1;
				lastVisited = peekNode;
			}
		}
		
		return new Iterator() {
			int index = 0;

			/**
			 * Returns {@code true} if the iteration has more elements.
			 *
			 * @return {@code true} if there are remaining elements to iterate over
			 */
			@Override
			public boolean hasNext() {
				if (index < postorderCopy.length) {
					return true;
				}
				return false;
			}
			
			/**
			 * Returns the next {@link String} element in the iteration.
			 *
			 * @return the next {@link String} element in the iteration
			 * @throws NoSuchElementException if the iteration has no more elements
			 */
			@Override
			public String next() throws NoSuchElementException {
				if (!hasNext()) {
					throw new NoSuchElementException();
				}
				
				String element = postorderCopy[index].getElement();
				index += 1;
				return element;
			}
		};
	}
    
}