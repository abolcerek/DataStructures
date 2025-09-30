public class Student { // declaring the class student

	private String name; // privating string and grade so that it is only accessed within the file
	private int grade;

	public Student(String name, int grade) { // creating the method Student, and the parameters that will be called back into the method
	
	this.name = name; // grabbing name and grade
	this.grade = grade;
	}

	public String getName() { // returns the variable name 
	return name;
	}
	
	public void setGrade(int grade) { // sets the grade equal to the variable grade
	this.grade = grade;
	}
	
	public int getGrade() { // returns the variable grade
	return grade;
	}
	
	
	
	
	
}

