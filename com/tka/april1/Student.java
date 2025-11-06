package com.tka.april1;

public class Student {
	int roll;
	String name;
	int marks;

	void display() {
		System.out.println(roll);
		System.out.println(name);
	}

	void m1() {
		System.out.println("m1");
		Student s1 = new Student();
		System.out.println(s1);
		s1.m2();
	}

	void m2() {
		System.out.println("m2");
		Student s1 = new Student();
		System.out.println(s1);
		//s1.m1();
	}
}
