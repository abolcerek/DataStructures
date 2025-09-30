// Stack A - Aaron Bolcerek - 10/25/23 - this program implements a stack using an array
public class StackA {
	
	private int n; //  declaring our variables
	private Node[] s;
	
	public StackA() {
		n = 0; // creating the stack
		s = new Node[100];	
	}
	
	public boolean isEmpty() {
		return n == 0; // checking if the array is empty
	}
	
	public Node top() { // returning the last element in the array
		if (isEmpty())
			return null;
		else 
			return s[n-1];
	}
	
	public Node pop() { //  returns and removes last node in the array
		n--;
		return s[n];
	}
	
	public void push(Node x) { //  adds an element to the array by setting n = to the desired element and incrementing the array
		s[n] = x;
		n++;
	}
	
	public void printStack() { // printing out the elements in the stack
		System.out.println(n);
		for(int i = n-1; i >= 0; i--) {
            		System.out.println(s[i].getKey());
       		}
    	}
}
	
		
