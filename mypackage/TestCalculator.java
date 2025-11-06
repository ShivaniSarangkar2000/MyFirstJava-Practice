package mypackage;

public class TestCalculator {

	public static void main(String[] args) { //L4
		System.out.println("Start of main method");
		Calculator c1 = new Calculator(); //L5
		System.out.println(c1.price);
		System.out.println(c1.cname);
		c1.addTwo(10, 20); 
		System.out.println("End of main method");

	}

}
