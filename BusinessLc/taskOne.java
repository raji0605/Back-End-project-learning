package BusinessLc;

public class taskOne {
int productId;
String productName;
double productPrice;
public void setProductData(int id,String name,double price) {
	productId = id;
	productName = name;
	productPrice = price;
	}
public void getProductInfo(){
	IO.println("Product ID is: "+productId);
	IO.println("Product name is: "+productName);
	IO.println("Product price is: "+productPrice);
}
}
