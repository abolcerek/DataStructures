// Priority Queue(heap) - this program implements all of the heap functions using an priority queue - Aaron Bolcerek - 11/13/23
public class Heap {

	private Node[] heap;
	private int n;
	
	public Heap() {
		n = 0;
		heap = new Node[120];
	}
	
	public boolean isEmptyHeap() {
		return n == 0;
	}
	
	public int findMin() {
		return heap[0].getKey();
	}
	
	public int findParent(int index) {
		return (index - 1) / 2;
	}
	
	public void insert(Node x) {
		if (n == 120) {
			System.out.println("Priority queue is full");
		}
		else {
			heap[n] = x;
			n++;
			heapUp(n-1);
		}
	}

	public void heapUp(int z) { 
		int parent = findParent(z);
		while (z > 0 && heap[z].getKey() < heap[parent].getKey()) {
			swap(z, parent);
			z = findParent(z);
			parent = findParent(parent);
		}
	}
	
	public void swap(int x, int y) {
		Node temp = heap[x];
		heap[x] = heap[y];
		heap[y] = temp;
		temp = null;
	}
	
	public void deleteMin() {
		if (isEmptyHeap()) {
			System.out.println("The Queue is empty");
		}
		n--;
		swap(0, n);
		heapDown(0);
	}	
	
	public void heapDown(int z) {
		int lChild = findChild(z, true);
		int rChild = findChild(z, false);
		int temp = z;
		
		if ((lChild < n && rChild < n) && (heap[lChild].getKey() < heap[temp].getKey() || heap[rChild].getKey() < heap[temp].getKey())) { 
			if (heap[lChild].getKey() < heap[rChild].getKey()) {
				swap(temp, lChild);
				temp = temp*2 + 1;
				heapDown(temp);
			}
			else {
				swap(temp, rChild);
				temp = temp*2 + 2;
				heapDown(temp);
			}
		}
		
		if (lChild < n && heap[lChild].getKey() < heap[temp].getKey()) {
			swap(temp, lChild);
			temp = temp*2 + 1;
			heapDown(temp);
		}
		else if (rChild < n && heap[rChild].getKey() < heap[temp].getKey()) {
			swap(temp, rChild);
			temp = temp*2 + 2;
			heapDown(temp);
		}
	
		if (z != temp) {
			swap(z, temp);
			heapDown(temp);
		}
	}
		
	public int findChild(int parent, boolean left) {
		int child = 2 * parent + 1;
		if (!left) {
			child++;
		}
		return child;
	}
	
	public void printHeap() {
		printHeap2(0);
		System.out.println();
  	}

	private void printHeap2(int index) {
		if (index < n) {
			System.out.print(heap[index].getKey() + " ");
			if (heap[index*2 + 1] != null)
            			System.out.print("Left: " + heap[index*2+1].getKey() + " ");
            		else
                		System.out.print("Left: null ");
			if (heap[index*2 + 2] != null)
            			System.out.println("Right: " + heap[index*2+2].getKey() + " ");
	       		else
                		System.out.println("Right: null ");
	    		printHeap2(index*2+1);
	       	 	printHeap2(index*2+2);
		}
    	}
}		
