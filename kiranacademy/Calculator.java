package kiranacademy;

class Calculator {

	int addTwo(int num1, int num2) {
		int sum = num1 + num2;
		// System.out.println("Addition is" + sum);
		return sum;
	}

	int avgTwo(int a, int b) {
		Calculator c2 = new Calculator();
		int result = c2.addTwo(a, b);
		int avg = result / 2;
		// System.out.println("Average is " + avg);
		return avg;
	}

	int discount(int p, int q) {
		Calculator c3 = new Calculator();
		int result2 = c3.avgTwo(p, q);
		int discnt = result2 * 10 / 100;
		// System.out.println("discount is" + discnt);
		return discnt;
	}
}