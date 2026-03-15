package ExecutableLc;

import BusinessLc.factorialOfNumber;

public class factorial_of_number {
public static void main(String []args) {
	int number = Integer.parseInt(IO.readln("enter a number:"));
	factorialOfNumber.factorial(number);
}
}
