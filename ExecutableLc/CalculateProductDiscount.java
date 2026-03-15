package ExecutableLc;

import java.util.function.Function;

public class CalculateProductDiscount {
	void main() {
		int id = Integer.parseInt(IO.readln("Enter the id: "));
		String name = IO.readln("Enter the name: ");
		double price = Double.parseDouble(IO.readln("Enter the amount: "));
		Product p1 = new Product(id,name,price);
		Function<Product,Double> f = prd ->{ 
//			IO.println(prd.getPrice());
			double price1 = prd.getPrice();
			if(price1>=5000) {
				return price1-(price1*0.1);
			}
			else {
				return price1-(price1*0.05);
			}
			
				};
				IO.println("Final price on the product is: "+f.apply(p1));
				
	}
}
class Product{
	private int id;
	private String name;
	private double price;
	 Product(int id,String name,double price){
		this.id = id;
		this.name = name;
		this.price = price;
	 }
	 public void setPrice(double price) {
		 this.price = price;
	 }
	 
	 public double getPrice() {
		return price;
	 }
	
	
	
}
