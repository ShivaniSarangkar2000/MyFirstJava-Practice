package kiranacademy;

public class Apple16 {
	void sellingPrice(int MRP, int discount) {
		int sellprice = (MRP - (MRP * discount) / 100);
		System.out.println(sellprice);
	}
}
