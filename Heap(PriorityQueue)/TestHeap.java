public class TestHeap {
    public static void main(String[] args){
        Heap a = new Heap();
        System.out.println("isEmptyHeap = " + a.isEmptyHeap());
        Node xNode = new Node("Jane", 123456789);
        Node yNode = new Node("Joe", 934567890);
        Node zNode = new Node("Jack", 223452234);
        Node kNode = new Node("Jill", 934567856);
        Node aNode = new Node("Abe", 123456788);
        Node mNode = new Node("Mike", 723452237);
        Node nNode = new Node("Nick", 734567857);
        Node oNode = new Node("Otis", 734562222);
        a.insert(xNode);
        a.printHeap();
        a.insert(yNode);
        a.printHeap();
        a.insert(zNode);
        a.printHeap();
        a.insert(kNode);
        a.printHeap();
        
        System.out.println("IsEmptyHeap = " + a.isEmptyHeap());
        
        a.insert(nNode);
        a.printHeap();
        a.insert(oNode);
        a.printHeap();
        
        System.out.println("the min is = " + a.findMin());
        System.out.println(" ");
        a.deleteMin();
        a.printHeap();
	/*a.deleteMin();
	a.printHeap();
	a.deleteMin();
	a.printHeap();
	
	System.out.println("the min is = " + a.findMin());
        System.out.println(" ");
        
        a.deleteMin();
	a.printHeap();
	
	System.out.println("the min is = " + a.findMin());
        System.out.println(" ");
        
        a.deleteMin();
	a.printHeap();
	
	a.insert(aNode);
	a.printHeap();
	
	System.out.println("the min is = " + a.findMin());
        System.out.println(" ");
	*/
	
        }
}
