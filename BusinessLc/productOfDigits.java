package BusinessLc;

public class productOfDigits {
public static void digitsProduct(int num) {
	int product = 1;
	while(num!= 0) {
		int digit = num % 10;
		product = product *digit;
		num = num / 10;
	}
	IO.println("product of digits is:"+product);
}
}
