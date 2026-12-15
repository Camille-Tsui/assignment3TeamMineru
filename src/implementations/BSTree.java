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
//AI usage disclaimer: AI was used for creating the Java Doc comments
public class BSTree implements BSTreeADT, Serializable
{

	/**
	 * Unique identifier for serialization compatibility.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Reference to the root node of the binary search tree.
	 */
	private BSTreeNode root;
	
	/**
	 * The total number of elements currently stored in the tree.
	 */
	private int size = 0;
	
	/**
	 * Constructs an empty {@code BSTree} with a {@code null} root.
	 */
	public BSTree() {
		this.root = null;
	}
	
	/**
	 * Constructs a {@code BSTree} initialized with a single root node containing the specified element.
	 *
	 * @param element the {@code String} value to store in the root node
	 */
	public BSTree(String element) {
		this.root = new BSTreeNode(element, null, null);
		size += 1;
	}

	/**
	 * Retrieves the root node of the binary search tree.
	 *
	 * @return the root {@link BSTreeNode} of this tree
	 * @throws NullPointerException if the tree is empty and the root is {@code null}
	 */
	@Override
	public BSTreeNode getRoot() throws NullPointerException {
		if (root == null) {
			throw new NullPointerException();
		}
		return root;
	}

	/**
	 * Determines the height of the binary search tree, defined as the number of nodes
	 * along the longest path from the root node down to the farthest leaf node.
	 *
	 * @return the height of the tree, or {@code 0} if the tree is empty
	 */
	@Override
	public int getHeight() { 
		if (root == null) {
			return 0;
		}
		return getNodeHeight(root);
	}
	
	/**
	 * Recursively calculates the height of the subtree rooted at the specified node.
	 *
	 * @param node the root {@link BSTreeNode} of the subtree to measure
	 * @return the height of the subtree rooted at {@code node}
	 */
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

	/**
	 * Returns the number of elements currently stored in this binary search tree.
	 *
	 * @return the number of elements in the tree
	 */
	@Override
	public int size() {
		return size;
	}

	/**
	 * Checks whether the binary search tree contains no elements.
	 *
	 * @return {@code true} if the tree has no elements, {@code false} otherwise
	 */
	@Override
	public boolean isEmpty() {
		if (size == 0) {
			return true;
		}
		return false;
	}

	/**
	 * Removes all elements from the binary search tree, resetting it to an empty state.
	 */
	@Override
	public void clear() {
		root = null;
		size = 0;
		
	}

	/**
	 * Checks if the binary search tree contains the specified {@code String} entry.
	 *
	 * @param entry the {@code String} element to search for
	 * @return {@code true} if the element exists in the tree, {@code false} otherwise
	 * @throws NullPointerException if {@code entry} is {@code null}
	 */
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

	/**
	 * Searches the binary search tree for the node containing the specified {@code String} entry.
	 *
	 * @param entry the {@code String} element to locate
	 * @return the {@link BSTreeNode} containing {@code entry}, or {@code null} if not found
	 * @throws NullPointerException if {@code entry} is {@code null}
	 */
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

	/**
	 * Inserts a new {@code String} element into its proper position in the binary search tree.
	 * Duplicate elements are not added.
	 *
	 * @param newEntry the {@code String} element to add to the tree
	 * @return {@code true} if the element was successfully added, or {@code false} if it already exists
	 * @throws NullPointerException if {@code newEntry} is {@code null}
	 */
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

	/**
	 * Finds and returns the node containing the smallest element in the binary search tree
	 * without removing it.
	 *
	 * @return the {@link BSTreeNode} with the minimum element, or {@code null} if the tree is empty
	 */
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

	/**
	 * Finds and returns the node containing the largest element in the binary search tree
	 * without removing it.
	 *
	 * @return the {@link BSTreeNode} with the maximum element, or {@code null} if the tree is empty
	 */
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

	/**
	 * Removes and returns the node containing the smallest element in the binary search tree.
	 *
	 * @return the removed {@link BSTreeNode} containing the minimum element, or {@code null} if the tree is empty
	 */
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

	/**
	 * Removes and returns the node containing the largest element in the binary search tree.
	 *
	 * @return the removed {@link BSTreeNode} containing the maximum element, or {@code null} if the tree is empty
	 */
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

	/**
	 * Generates an iterator that traverses the binary search tree in-order
	 * (left subtree, current node, right subtree), yielding elements in natural ascending order.
	 *
	 * @return an {@link Iterator} over the tree's {@code String} elements in in-order sequence
	 */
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

	/**
	 * Generates an iterator that traverses the binary search tree in pre-order
	 * (current node, left subtree, right subtree).
	 *
	 * @return an {@link Iterator} over the tree's {@code String} elements in pre-order sequence
	 */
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

	/**
	 * Generates an iterator that traverses the binary search tree in post-order
	 * (left subtree, right subtree, current node).
	 *
	 * @return an {@link Iterator} over the tree's {@code String} elements in post-order sequence
	 */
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