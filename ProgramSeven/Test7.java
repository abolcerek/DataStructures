// Aaron Bolcerek - Test 7 - this program stores data inputed from the user - 11/19/23
import java.io.PrintWriter;
import java.io.FileReader;
import java.util.Scanner;
import java.io.IOException;

public class Test7 {
    public static void main(String[] args) {
	try {
		int hold[] = new int[5];
		FileReader reader = new FileReader("input.txt");
		Scanner in = new Scanner(reader);
		for (int i = 0; i < 5; i++) {
			hold[i] = 2 * Integer.parseInt(in.nextLine()); 
		}
		reader.close();
		PrintWriter out = new PrintWriter("file.txt");
		for (int i = 0; i < 5; i++) {
			out.println(hold[i]);
		}
		out.close();
	}
	catch(IOException e) {
		System.out.println("Input/output error " + e);
	}
	catch(NumberFormatException e) {
		System.out.println("One of the input is not a number " + e);
	}		
    }
}

	
