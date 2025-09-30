// Binary Search Tree - this program implements all of the BST functions using a binary search tree - Aaron Bolcerek - 11/8/23
public class BST {
	
	private Node root;
	
	public BST() {
		root = null;
	}
	
	private void insert2(Node r, Node p) {
		if (p.getKey() < r.getKey()) {
    			if (r.getLeft() == null) {
	 			r.setLeft(p);
	 			}
    			else {
	  			insert2(r.getLeft(), p);
	  		}
  		}
  		else {
    			if (r.getRight() == null) {
	  			r.setRight(p);
	  		}
   			else { 
	  			insert2(r.getRight(), p);
	  		}
	  	}
	}
	  
	public void insert(Node p) {
		if (root == null) {
			root = p;
		}
		else { insert2(root,p);
		}
	} 
		
	public Node search(int key) {
   		return searchr(root, key);	
   	}

	public Node searchr(Node r, int key) {
  			if (r == null){ 
  				return null;
  			}
  			else if (r.getKey() == key) { 
    				return r;
    			}
  			else if (r.getKey() > key) {
    				return searchr(r.getLeft(), key);
    			}
  			else {
    				return searchr(r.getRight(), key);
    			}	 	
	}
	
	public void traverse() {
		traverser(root);
		System.out.println();
	}

	public void traverser(Node r) {
        	if (r != null) {
    			traverser(r.getLeft());
    			System.out.print(r.getKey() + " ");  
    			traverser(r.getRight());  
			}
	}
		
	public boolean isEmptyTree() {
		return root == null;
	}
	
	public void delete(Node p) {
		if (root != null) {
			if (p.getKey() == root.getKey()) {
				root = deleteRoot(root);
			}
			else {
				delete2(root, p);
			}		
		}
	}
	
	public Node deleteRoot(Node t) {
		Node temp = t;
		if (t.getLeft() == null && t.getRight() == null) {
			return null;
			}
		else if (t.getRight() == null) {
			temp = t.getLeft();
			t.setLeft(null);
			return temp;
			}
		else if (t.getLeft() == null) {
			temp = t.getRight();
			t.setRight(null);
			return temp;
			}
		else {
			Node newRoot = findSuccessor(t.getRight());
			delete(newRoot);
			newRoot.setLeft(t.getLeft());
			newRoot.setRight(t.getRight());
			t.setLeft(null);
			t.setRight(null);
			return newRoot;
			}
	}
	
	public void delete2(Node t, Node p) {
		if (t.getLeft()!= null && p.getKey() < t.getKey()) {
			if (p.getKey() == t.getLeft().getKey())
				t.setLeft(deleteRoot(p));
			else {
				delete2(t.getLeft(), p);
			}
		}
		else if (t.getRight() != null) {
			if (p.getKey() == t.getRight().getKey())
				t.setRight(deleteRoot(p));
			else {
				delete2(t.getRight(), p);
			}
		}
	}
	
	public Node findSuccessor(Node p){
		while (p.getLeft() != null) {
			p = p.getLeft();
			}
		return p;
	}
	
	public void printTree() {
		printTree2(root);
		System.out.println();
  	}

	private void printTree2(Node tree) {
		if (tree != null) {
			System.out.print(tree.getKey() + " ");
			if (tree.getLeft() != null)
            			System.out.print("Left: " + tree.getLeft().getKey() + " ");
            		else
                		System.out.print("Left: null ");
              		if (tree.getRight() != null)
	        		System.out.println("Right: " + tree.getRight().getKey() + " ");
	       		else
                		System.out.println("Right: null ");
	    		printTree2(tree.getLeft());
	       	 	printTree2(tree.getRight());
			}
    	}
}
		
	
