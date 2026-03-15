package BusinessLc;

public class carProperties {
String carName;
int carModel;
String carColor;
public void getCarInformation(String name,int model,String color) {
	carName = name;
	carModel = model;
	carColor = color;
	IO.println("My vehicle name is: "+carName);
	IO.println("My vehicle model is: "+carModel);
	IO.println("My vehicle color is: "+carColor);
}
public void drive() {
	IO.println("I travel in my "+carName+" to my village");
}
}
