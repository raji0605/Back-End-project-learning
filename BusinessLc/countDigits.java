package BusinessLc;

public class countDigits {
public static void digitsCount(int num) {
	int count = 0;
	while(num!=0) {
		int digit = num % 10;
		if(digit>=0) {
//		count = digit;
		count++;
		}
	
	num = num/10;
	}
	IO.println("The count of digits:"+count);
}
}
