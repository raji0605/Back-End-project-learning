package ExecutableLc;

import BusinessLc.sumOfDigits;

public class sum_of_digits {
public static void main(String [] args) {
	int number = Integer.parseInt(IO.readln("enter a number:"));
	sumOfDigits.digitsSum(number);
}
}
