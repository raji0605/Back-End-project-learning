

package ExecutableLc;

import BusinessLc.Car_properties;

public class Car {
void main(String []args) {
	String model = IO.readln("Enter car model:");
	int year = Integer.parseInt(IO.readln("Enter car manufacturing year:"));
	double price = Double.parseDouble(IO.readln("Enter car price:"));
	if(year<2010) {
		System.err.println("Year must be greater than 2010");
		System.exit(0);
	}
	if(price<=0){
		System.err.println("price must be positive integer");
		System.exit(0);
	}
	Car_properties c = new Car_properties(model,year,price);
	IO.println(c.toString());
}
}
