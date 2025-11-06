package mypackage;

public class Calculator {
	int price = 999; //G1
	String cname = "CASIO"; //G2

	void addTwo(double n1, double n2) { //L1 L2
		System.out.println("Start of addTwo method");
		double result = n1 + n1;  //L3
		System.out.println(result);
		System.out.println("End of addTwo method");
	}
}
