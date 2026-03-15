package ExecutableLc;

import BusinessLc.Book;

public class Book_Properties {
	void main() {
String title = IO.readln("Enter the title:");
String author = IO.readln("Enter the author name:");
double price = Double.parseDouble(IO.readln("Enter the price of the book:"));
double discount = Double.parseDouble(IO.readln("Enter discount percentage:"));

Book b = new Book(title,author,price);
b.applyDiscount(price);
IO.println(b.toString());
	}
}
