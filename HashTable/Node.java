// Program Zero - 10/11/23 - Aaron Bolcerek - my program creates a node class that grabs and sets a SSN, a name, a key, and a pointer node called next
public class Node { 

	private String name; // declaring the variables that I will use in my class
	private int SSN;
	//public Node next;
	private Node Left;
	private Node Right;
	
	public Node(String name, int SSN) { // creating a method that grabs SSN and the name
	this.name = name;
	this.SSN = SSN;
	}
	
	public String getName() { // creating methods that return the variables that were declared 
	return name;
	}
	
	public int getSSN() {
	return SSN;
	}
	
	//public Node getNext() {
	//return next;
	//}
	
	public Node getLeft() {
	return Left;
	}
	
	public Node getRight() {
	return Right;
	}
	
	public int getKey() { // returning the key which is the last four digits of the SSN
	int key = SSN % 10000;
	return key;
	}
	
	public void setName(String name) { // calling the parameters from our test file 
	this.name = name;
	}
	
	public void setSSN(int SSN) {
	this.SSN = SSN;
	}
	
	//public void setNext(Node next) {
	//this.next = next;
	//}
	
	public void setLeft(Node Left) {
	this.Left = Left;
	}
	
	public void setRight(Node Right) {
	this.Right = Right;
	}
	

}
