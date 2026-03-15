package BusinessLc;

public class fanProperties {
String fanName;
String fanCoil;
int fanWings;
public void switchOn(String name,String coil,int wings) {
	fanName = name;
	fanCoil = coil;
	fanWings = wings;
	IO.println("My name is: "+fanName);
	IO.println("My coil name is: "+fanCoil);
	IO.println("I have "+fanWings+" wings");
}
public void switchOff() {
	IO.println("When anyone turned off the switch"+fanName+"will off");
}
}
