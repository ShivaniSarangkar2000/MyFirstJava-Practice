package kiranacademy;

//import mypackage.A;

public class Test {
	public static void main(String[] args) {

		Calculator c1 = new Calculator(); // object creation or initialize custom variable
		int sum = c1.addTwo(10, 5); // method invoke or calling
		System.out.println("Addition is " + sum);
		Calculator c2 = new Calculator();
		int avg1 = c2.avgTwo(10, 5);
		System.out.println("Average is " + avg1);
		Calculator c3 = new Calculator();
		int disc1 = c3.discount(900, 4);
		System.out.println("Discount is " + disc1);
		System.out.println(c1);
		System.out.println(c2);
		System.out.println(c3);
//kiranacademy.A a = new kiranacademy.A();
//a.m1();
//mypackage.A b = new mypackage.A();
//b.m1();
	}

}
