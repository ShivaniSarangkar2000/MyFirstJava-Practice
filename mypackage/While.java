package mypackage;

import java.util.Scanner;

public class While {

	public static void main(String[] args) {
		// WAP to count total digits from given number
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number :");
		int num = sc.nextInt();
//		int count = 0;
//
//		while (num > 0) {
//			num = num / 10;
//			count++;
//		}
//		System.out.println("Total digits =" + count);
		
		int rev = 0;
		int rem = 0;
		while(num > 0) {
			rem = num % 10;
			rev = rev*10 + rem;
			num = num/10;
			
		}
		System.out.println(rev);
		
		
		
		
		
		
		
		
		
	}
}
