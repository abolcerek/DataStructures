// Queue array - Aaron Bolcerek - 10/26/23 - this program creates an aray that implements a queue 
public class QueueA {

	private Node[] q; // declaring our variables
	private int front;
	private int n;
	
	public QueueA() {
		n = 0; // creating the queue
		front = 0;
		q = new Node[100];
	}
	
	public Node front() {
		return q[front]; // returns the first node of the queue
	}
	
	public Node enqueue(Node x) {
		int end = (front + n) % 100; // adds an element to the end of the queue
		q[end] = x;
		n++;
		return x; 
	}
	
	public Node dequeue() { // returns and removes the first node of queue
		int temp = front;
		front = (front + 1) % 100;
		n--;
		return q[temp];
	}
	
	public boolean isEmpty() { // checking if the array is empty
		return n == 0;
	}
	
	public void printQueue() { // prints out every element in the array
        	int tail = (front + n) % 100;
        	System.out.println(front);
        	System.out.println(tail);
        	if (front <= tail)
           		for(int i = front; i < tail; i++) 
               			System.out.println(q[i].getKey());
        	else {
           		for(int i = front; i < 100; i++) 
               			System.out.println(q[i].getKey());          
           		for(int i = 0; i < tail; i++) 
               			System.out.println(q[i].getKey());
        	}          
    	}
}
