package BusinessLc;

public class Car_properties {
private String model;
private int year;
private double price;

public Car_properties(String model,int year,double price) {
	this.model = model;
	this.year = year;
	this.price = price;
}
public String toString() {
	return "Car Model is:"+model+",Manufactured in the year:"+year+",and price of the car is:"+price;
}

}
