package ExecutableLc;

import BusinessLc.countDigits;

public class countOfDigits {
public static void main(String [] args) {
	int number = Integer.parseInt(IO.readln("enter a number:"));
	countDigits.digitsCount(number);
}
}
