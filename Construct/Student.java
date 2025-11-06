package Construct;
//Homework : Write one class with minimum two constructors in it. 

//Test your code with both the constructors.

public class Student {

	int roll;
	String name;

	Student() {
		System.out.println("Default Constructor is running...");
	}

	Student(int r, String n) {
		System.out.println("Parameterized Constructor is running...");
		name = n;
		roll = r;
		System.out.println("roll = " + roll);
		System.out.println("name = " + name);

	}
}
