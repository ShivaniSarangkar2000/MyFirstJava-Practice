package mypackage;

public class Homework {

	// To reverse a given number using while loop

	public int reversenum(int num) {
		int rev = 0;
		while (num != 0) {
			int digit = num % 10;
			rev = rev * 10 + digit;
			num = num / 10;
		}
		return rev;
	}

	// To check number is Palindrome or not
	public boolean Ispalindrome(int num1) {
		int original = num1;
		int rev = 0;
		while (num1 > 0) {
			int digit = num1 % 10;
			rev = rev * 10 + digit;
			num1 = num1 / 10;
		}
		return original == rev;

	}
      //To print fibonacci series
	public int Fibonacci(int num3) {
		int first = 0;
		int second = 1;
		int next = 0;
		// System.out.println("Fibonacci Series upto " + num3 + " terms: ");
		for (int i = 1; i <= num3; i++) {
			System.out.print(first + " ");
			next = first + second;
			first = second;
			second = next;
		}
		return next;
	}
	//To count total number of digits in a number
	public int Totalcount(int num4) {
		int count = 0;
		if (num4<0) {
			num4 = num4 * (-1);
		}
		else if (num4 >0) {
			num4 = num4 /10;
			count++;
			}
		else {
			count = 0;
		}
//	System.out.println("count of digits in the given number is : " + count);
		return count;
	}
}
