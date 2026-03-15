package BusinessLc;

public class Republic {
private double width;
private double height;
public Republic(double width,double height) {
	this.width = width;
	this.height = height;
	
if(width<0 || height <0) {
	System.err.println("Width and height must be non-negative.");
	System.exit(0);
}
}
public double getArea() {
	return height * width;
}
public double getPerimeter() {
	return 2 * (width + height);
}

}
