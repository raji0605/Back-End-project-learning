package ExecutableLc;

public class DivisionExample {
	void main() {
		IO.println("Input as: ");
		int a = Integer.parseInt(IO.readln("Enter dividend: "));
		int b = Integer.parseInt(IO.readln("Enter divisor: "));
		try{
			IO.println("Output as: ");
			IO.println("Result of division: "+performDivision(a,b));
		}
		catch(ArithmeticException e) {
			System.err.println("ArithmeticException caught: Division by zero: dividend="+a+", divisor="+b
					);
		}
	}
public static int performDivision(int a,int b) {
	return a/b;
}
}
