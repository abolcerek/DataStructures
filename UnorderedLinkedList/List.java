// Program One - 10/23/23 - Aaron Bolcerek - my program creates an unordered linked list that keeps track of length, determines if the list is empty, returns a node with a key imputed by the user, removes a node from the list, inserts a node to the list, and prints the list.
public class List {

	private Node next; // declaring the variables that I will use in my class
	private int n;
	private Node head;
	
	public List() { // creating a method that will allow the user to create a new List	
	}
	
	public void createEmptyList() { //creating empty list
		int n = 0;
		Node head = null;	
	}
	
	public int length() { // returning n, which counts the number of elements in the list
		return n;
	}
	
	public boolean isEmptyList() { // a method that evaluates if there are elements in the list 
		return head == null;
	}
	
	public Node searchReturn(int key) { // a method that searches and returns a node with the inputed key
		if (head == null) // if head is == null then there is no element to search for hence we return null
			return null;
		
		Node temp = head; // declaring temp as our local variable
		while (temp != null) { // while loop that returns the node that has the key in the parameters
			if (temp.getKey() == key){
				return temp; 
			}
			temp = temp.getNext(); // if temp does not == key then it will move on to the next element in the list
			}
		return null; // if there is no node that has the inputed key then we return null	
	}
	
	public Node searchRemove(int key) { // a method that removed a node with the inputed key
		Node temp = head; // declaring our local variables
		Node x = null; 
		while (temp != null) { //  a while loop that goes through the list until temp is == null
			if (temp.getKey() == key) { // a conditional statement for when temp is == key that returns the node we want to remove
				if (x == null){ // setting head == the node that is in front of the node we want to remove
					head = temp.getNext(); 
				}
				else { // we set x == the node that is infront of the node we want to remove
					x.setNext(temp.getNext());
				}
				n-- ; // negatively increment n so that we can keep track of the length of our list
				return temp; // returns the node that we removed
			}
			x = temp; // searches through the list until we find an element == key
			temp = temp.getNext();
		}	
		return null; // if there is no element in the list with the key then we return null
	}
		
	public void insert(Node newNode) { //  a method that inserts a node inputed by the user
		if (head == null) { // a conditional statement for when there are no elements in the list
			head = newNode;
			}
		else { // adds the new node onto the list
			newNode.next = head;
			head = newNode;
		}
		n++; // increments the n so that we can keep track of the length
	}
	
	public void printList() { // a method that prints the list
		System.out.println(n); //  prints the length of the list
		Node temp = head; //  declaring temp variable
		while (temp != null) { //  a while loop that prints the key for every element until there are no elements left
			System.out.println(temp.getKey());
			temp = temp.getNext();
			}
	}
}
			
	
	
		

	
	

	
