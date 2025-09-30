// Program JavaB - In this program I create the functionality for the array - Aaron Bolcerek 10/8/23

import java.util.Scanner; //importing the scanner used for the user input

public class Student_test { //creating the class for where we will create and execute our array 

	public Student[] fillArray(Student[] cs_students) { //A method for the array
	Scanner myObj = new Scanner(System.in);
	int i;
	for (i=0; i<5; i++) { //creating the for loop for the array of 5 students
	myObj = new Scanner(System.in);
	System.out.println("Enter name");
	String name = myObj.nextLine(); // grabbing the string that the user inputs for their desired name
	
	myObj = new Scanner(System.in);
	System.out.println("Enter grade");
	int grade = myObj.nextInt(); // grabbing the integer that the user inputs for their desired name
	
	cs_students[i] = new Student(name, grade); // assigning a name and grade for each of the 5 positions in the array
	}
	
	return cs_students; //returning the array
	
	}
	

	public static void main(String[] args) { //declaring the main of our function
	
	Student_test t = new Student_test(); // assigning the Student_test class to variable t
	Student[] cs_students = new Student[5]; // inputing the length of the array
	cs_students = t.fillArray(cs_students).clone(); // copies the names and grades of the array
	
	String position1 = cs_students[0].getName(); // getting the names and integers for positions in the array to prove the functionality of the program
	int position2 = cs_students[1].getGrade();
	String position3 = cs_students[2].getName();
	int position4 = cs_students[3].getGrade();
	String position5 = cs_students[4].getName();
	
	System.out.println("this is the name at the first spot in the array "+ position1); // printing the names and integers in the array
	System.out.println("this is the grade at the 2nd spot in the array "+ position2);
	System.out.println("this is the name at the third spot in the array "+ position3);
	System.out.println("this is the grade at the 4th spot in the array "+ position4);
	System.out.println("this is the name at the fifth spot in the array "+ position5);
	
	}		
}
