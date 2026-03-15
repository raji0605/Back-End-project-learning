package ExecutableLc;

public class CommandLineDivision {
public static void main(String []args) throws NumberFormatException{
	try {
		
	if(args.length!=2) {
		throw new IllegalArgumentException("Two Arguments required");
		}
	int div = Integer.parseInt(args[0]);
	int divs = Integer.parseInt(args[1]);
	try {
		int result = div/divs;
		IO.println("Expected Output:");
		IO.println("Division result: "+result);
	}
	catch(ArithmeticException e) {
		IO.println("ArithmeticException: "+e.getMessage());
	}
	}
	catch(NumberFormatException e) {
		IO.println("NumberFormatException: "+e.getMessage());
	}
	catch(IllegalArgumentException e) {
		IO.println("IllegalArgumentException "+e.getMessage());
	}
	finally {
		IO.println("Division operation completed.");
	}
}
}
