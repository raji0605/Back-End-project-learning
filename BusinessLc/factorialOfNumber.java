package BusinessLc;

public class factorialOfNumber {
public static void factorial(int num) {
	int fact = 1;
	for (int i=1;i<=num;i++) {
		 
		fact = fact * i;
		
	}
	
	IO.println("Factorial of digits is:"+fact);
}
}
