package BusinessLc;

public class largestDigit {
public static void maxDigit(int num) {//879
	int max = 0;
	while(num!=0) {
		int digit = num % 10;
		if(max < digit) {
			max = digit;
		}
		num = num / 10;
	}
	IO.println("largest digit is:"+max);
	}
}
