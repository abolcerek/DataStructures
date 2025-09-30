// Stack LL - Aaron Bolcerek - 10/25/23 - this program implements a stack using a linked list
public class StackLL {

	private Node next; // declaring our variables
	private int n;
	private Node s;
	
	public StackLL() {
		n = 0; // creating the stack
		s = null;
	}
	
	public boolean isEmpty() {
		return s == null; // checking if the LL is empty by checking s is == null
	}
	
	public Node top() { // returning the last element in the LL
		return s;
	}
	
	public Node pop() { // returning and removing the last element in the LL
		Node temp = s;
		s = s.next;
		temp.next = null;
		return temp;
	}
	
	public void push(Node x) { // Adding an element to the LL
		x.next = s;
		s = x;
	}
	
	public void printStack() { // printing out all of the elements in the LL
        Node temp = s;
        while (temp != null) {
            System.out.println(temp.getKey());
            temp = temp.getNext();
        }
    }
}
			
