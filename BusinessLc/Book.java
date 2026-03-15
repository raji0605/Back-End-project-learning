package BusinessLc;

public class Book {
private String title;
private String author;
private double price;
public Book(String title,String author,double price) {
	this.title = title;
	this.author = author;
	this.price = price;
}
public String toString() {
	return "Title:"+title+"\nAuthor:"+author+"\nprice:"+price;
}
public void applyDiscount(double discount) {

	price = price - (price*discount)/100;
	if(discount<0) {
		System.err.println("Discount cannot be negative");
		System.exit(0);
	}
	if(price<=0) {
		System.err.println("Book price cannot be negative.");
		System.exit(0);
	}
}

}
