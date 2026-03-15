package BusinessLc;

public class sumOfDigits {
public static void digitsSum(int num) {
	int sum = 0;
	while(num != 0) {
		int digit = num % 10;
		sum = sum +digit;
		num = num/10;
	}
	IO.println("sum of digits:"+sum);
}
}
