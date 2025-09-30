public class HelloPrinter {
	public static void printCount(int n){
        	for (int i = 0; i < 10; i++) {
            	if (i % 2 == 0) {
                	System.out.print((i/2) + n);
            	}
            	else if (i % 3 == 0) {
                	System.out.print(0);
            	}
            	else {
                	System.out.print(i);
            	}
        	}
        	System.out.println();
		}
	public static void main(String[] args) {
		printCount(5);
		printCountWhile(5);
	}
	public static void printCountWhile(int n) {
        	int i = 0;
        	while (i < 10) {
            	if (i % 2 == 0) {
                	System.out.print((i/2) + n);
               		i = i + 1;
            	}
            	else if (i % 3 == 0) {
                	System.out.print(0);
                	i = i + 1;
            	}
		else {
	            	System.out.print(i);
            		i = i + 1;
		}        	
	}
    }
}
