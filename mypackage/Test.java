package mypackage;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int number = sc.nextInt();
		
		Homework h1 = new Homework();
		
		int total = h1.Totalcount(number); 
		System.out.println("Count is :" + total);
		
		int reversed = h1.reversenum(number);
		System.out.println("Reversed number :" + reversed);
		
		boolean palindrome = h1.Ispalindrome(number);
		System.out.println("The given number is palindrome :" + palindrome);
		
		
		
		System.out.println("Enter a number  of terms to print fibonacci series");
		int number1 = sc.nextInt();
		
		h1.Fibonacci(number1);
		
		

	}

}
