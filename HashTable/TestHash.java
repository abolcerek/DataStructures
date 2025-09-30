public class TestHash {
    public static void main(String[] args){
        Hash a = new Hash();
        System.out.println("isEmptyHash = " + a.isEmptySet());
        Node xNode = new Node("Jane", 123456789);
        Node yNode = new Node("Joe", 934567890);
        Node zNode = new Node("Jack", 223452234);
        Node kNode = new Node("Jill", 934567856);
        Node aNode = new Node("Abe", 123456788);
        Node mNode = new Node("Mike", 723452237);
        Node nNode = new Node("Nick", 734567857);
        Node oNode = new Node("Otis", 734562222);
        a.insert(xNode);
        a.printHash();
        a.insert(yNode);
        a.printHash();
        a.insert(zNode);
        a.printHash();
        a.insert(kNode);
        a.printHash();
        a.delete(xNode.getKey());
        a.printHash();
        
        System.out.println("The node at the inputed key is " + a.lookUp(7856));
        System.out.println("The node at the inputed key is " + a.lookUp(7890));
        System.out.println("The node at the inputed key is " + a.lookUp(2234));
        
        a.delete(yNode.getKey());
        a.printHash();
        a.delete(zNode.getKey());
        a.printHash();
        a.delete(kNode.getKey());
        a.printHash();
        
        System.out.println("isEmptyHash = " + a.isEmptySet());
        
        System.out.println("The node at the inputed key is " + a.lookUp(2222));
        
        a.insert(aNode);
        a.printHash();
        a.insert(mNode);
        a.printHash();
        
        System.out.println("isEmptyHash = " + a.isEmptySet());
        
        }
}
