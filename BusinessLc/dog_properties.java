package BusinessLc;

public class dog_properties {
String dogName;
double dogHeight;
int dogAge;

public void getDogInformation(String name,double height,int age) {
	dogName = name;
	dogHeight = height;
	dogAge = age;
	IO.println("Hello Iam: "+dogName);
	IO.println("My height is: "+dogHeight);
	IO.println("My Age is: "+dogAge);
}
public void bark() {
	IO.println("When thiefs came inside the house "+dogName+" is barking");
}
}
