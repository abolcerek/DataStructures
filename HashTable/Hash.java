// Hash - this program implements all of the hash functions including double hashing using an array - Aaron Bolcerek - 11/15/23
public class Hash {
	private Node[] hash;
	private int n;
	
	public Hash() {
		hash = new Node[7];
		n = 0;
	}
	
	public boolean isEmptySet() {
		return n == 0;
	}

	public void insert(Node r) {
		int index = hash1(r.getKey());
		if (n == 7) {
			System.out.print(" ");
		}
		else if (n == 0) {
			hash[index] = r;
			n++;
		}
		else {
			int index2 = hash2(r.getKey());
			while (hash[index] != null) {
				index = (index + index2) % 7; // wrapping around the array
			}
			hash[index] = r;
			n++;
			
    		}
    	}
    	
	public Node lookUp(int key) {	
		int index = hash1(key);
		for (int i = 0; i < 7; i++) {
			if (hash[index] != null && hash[index].getKey() == key ) {
				return hash[index];
			}
			else {
				index = (index + hash2(key)) % 7;
			}
		}
		return null;	
	}
    			
    	public int hash1(int key) {
    		return key % 7;
    	}
    	
    	public int hash2(int key) {
    		return (key % 5) +1;
    	}
    	
    public Node delete(int key) {
			int index = hash1(key);
			Node temp = null;
			for (int i = 0; i < 7; i++) {
				if (hash[index] != null && hash[index].getKey() == key ) {
					temp = hash[index];
					hash[index] = null; // setting the node with the matched key = null (deleting it)
					n--; 
					return temp;
				}
				else {
					index = (index + hash2(key)) % 7; // wrapping around the array
				}
			}
		return null;
        
        }	
    	
    	public void printHash() {
    		System.out.println("Printed function:");
    		for (int index = 0; index < 7; index++) {
    			if (hash[index] == null)
    				System.out.println("null");
    			else 
    				System.out.println(hash[index].getKey());
    		}
    	}
}
  	
