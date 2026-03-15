package ExecutableLc;

public class AreaCalculator {
void main() throws IllegalArgumentException{
	IO.println("Input");
	int length = Integer.parseInt(IO.readln("Enter length of rectangle: "));
	int width = Integer.parseInt(IO.readln("Enter Breadth of rectangle: "));
	try {
		
		IO.println("Output");
		IO.println("Area of rectangle with length "+length+" and width "+width+" is: "+calculateArea(length,width));
	}
	catch(IllegalArgumentException e) {
		System.err.print(e);
		System.err.println("Error: Length and width must be > 0");
	}
}
public static double calculateArea(double length,double width) {
	if(length<=0||width<=0) 
		throw new IllegalArgumentException();
	
	return length * width;
	}

}
