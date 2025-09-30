// Queue linked list - Aaron Bolcerek - 10/26/23 - this program creates a linked list that implements a queue 
public class QueueLL { 

	private Node front; // declaring our variables
	private Node end;
	
	public QueueLL() {
		front = null; // creating the queue
		end = null;
	}
	
	public Node front() { // returns the first node of the queue
		return front;
	}
	
	public void enqueue(Node x) { // adds an element to the end of the queue
		if (front == null) {
			front = x;
			end = x;
		} 
		else {
			end.setNext(x);
			end = x;
		}
	}
		
	public Node dequeue() { // returns and removes the first node of the queue
		Node temp = front;
		front = front.getNext();
		temp.setNext(null);
		return temp;
	}
	
	public boolean isEmpty() { // checking if the linked list is empty
		return front == null;
	}
	
	public void printQueue() { // printing out every element in the linked list
        	Node temp = front;
        	while (temp != null) {
            		System.out.println(temp.getKey());
            		temp = temp.getNext();
        	}
    	}
}
