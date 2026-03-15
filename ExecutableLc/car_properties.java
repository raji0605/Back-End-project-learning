package ExecutableLc;

import BusinessLc.carProperties;

public class car_properties {
public static void main(String []args) {
	carProperties car = new carProperties();
	car.getCarInformation("Benz", 2021,"black");
	car.drive();
}
}
