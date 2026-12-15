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
	/**
	 * Unique identifier for serialization compatibility.
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * The {@code String} data element stored in this node.
	 */
	private String element;
	
	/**
	 * Reference to the left child node.
	 */
	private BSTreeNode left;
	
	/**
	 * Reference to the right child node.
	 */
	private BSTreeNode right;
	
	/**
	 * Constructs a new {@code BSTreeNode} with the specified data element and child references.
	 *
	 * @param element the {@code String} value to store in this node
	 * @param left    the left child {@code BSTreeNode}
	 * @param right   the right child {@code BSTreeNode}
	 */
	public BSTreeNode(String element, BSTreeNode left, BSTreeNode right) {
		super();
		this.element = element;
		this.left = left;
		this.right = right;
	}
	
	/**
	 * Constructs a new leaf {@code BSTreeNode} with the specified data element
	 * and {@code null} left and right child references.
	 *
	 * @param element the {@code String} value to store in this node
	 */
	public BSTreeNode(String element) {
		super();
		this.element = element;
		this.left = null;
		this.right = null;
	}

	/**
	 * Retrieves the data element stored in this node.
	 *
	 * @return the {@code String} element stored in this node
	 */
	public String getElement() {
		return element;
	}

	/**
	 * Retrieves the left child of this node.
	 *
	 * @return the left child {@code BSTreeNode}, or {@code null} if none exists
	 */
	public BSTreeNode getLeft() {
		return left;
	}

	/**
	 * Retrieves the right child of this node.
	 *
	 * @return the right child {@code BSTreeNode}, or {@code null} if none exists
	 */
	public BSTreeNode getRight() {
		return right;
	}

	/**
	 * Updates the data element stored in this node.
	 *
	 * @param element the new {@code String} value to store in this node
	 */
	public void setElement(String element) {
		this.element = element;
	}

	/**
	 * Updates the left child reference of this node.
	 *
	 * @param left the {@code BSTreeNode} to set as the left child
	 */
	public void setLeft(BSTreeNode left) {
		this.left = left;
	}

	/**
	 * Updates the right child reference of this node.
	 *
	 * @param right the {@code BSTreeNode} to set as the right child
	 */
	public void setRight(BSTreeNode right) {
		this.right = right;
	}
   
}