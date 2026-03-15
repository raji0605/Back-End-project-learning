package ExecutableLc;



import BusinessLc.Republic;

public class rectangle_properties {
void main() {
	double width = Double.parseDouble(IO.readln("Enter rectangle Width:"));
			double height = Double.parseDouble(IO.readln("Enter rectangle height:"));
			
			Republic r = new Republic(width,height);
			IO.println("Area: "+r.getArea());
			IO.println("Perimeter: "+r.getPerimeter());
}
}
