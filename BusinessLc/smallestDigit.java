package BusinessLc;

public class smallestDigit {
public static void minDigit(int num) {
	int min = 9;
	while (num!=0) {
		int digit = num %10;
		if(min>digit) {
			min = digit;
		}
		num = num/10;
	}
	IO.println("Smallest digit is:"+min);
}
}
