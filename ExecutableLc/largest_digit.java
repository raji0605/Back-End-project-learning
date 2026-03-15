package ExecutableLc;

import BusinessLc.largestDigit;

public class largest_digit {
public static void main(String [] args) {
	int number = Integer.parseInt(IO.readln("enter a number:"));
	largestDigit.maxDigit(number);
}
}
