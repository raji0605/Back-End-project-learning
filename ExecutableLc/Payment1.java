/**
 * 
 */
package ExecutableLc;
class Payment1{
	void main() {
		double amount = Double.parseDouble(IO.readln("Enter Your Total bill amount:"));
		ShoppingCart amt=new ShoppingCart(amount);
		IO.println("Choose Payment Method:");
		IO.println("1. Credit Card");
		IO.println("2. Debit Card");
		IO.println("3. UPI");
		int choice = Integer.parseInt(IO.readln("Enter a choice"));
		
		switch(choice) {
		case 1:
			String CHname = IO.readln("Enter the name");
			Shopping1 c = new CreditCardPayment(CHname);
			amt.checkOut(c);
			amt.cancelOrder(c);
			break;
			
		case 2:
		    String bankname = IO.readln("Enter bank name");
		    Shopping1 c1 = new DebitCardPayment(bankname);
		    amt.checkOut(c1);
			amt.cancelOrder(c1);
			break;
		case 3:
			String upiId = IO.readln("upi statenmnt");
			Shopping1 c2= new UpiPayment(upiId);
			amt.checkOut(c2);
			amt.cancelOrder(c2);
			
			
		default :
			IO.println("Invalid input");
		}
		
		
	}
}



 sealed interface Shopping1 permits CreditCardPayment,DebitCardPayment,UpiPayment{
	 
	
public void makePayment(double amount);
public void makeRefund(double amount);
}
 
 final class CreditCardPayment implements Shopping1{
	 private String cardHolderName;
	 CreditCardPayment(String cardHolderName){
		 this.cardHolderName = cardHolderName;
	 }
	 public void makePayment(double amount) {
		 IO.println("Paid RS:"+amount+ "using Credit Card Holder :"+cardHolderName);
	 }
	 public void makeRefund(double amount) 
	 {
		 IO.println("Refunfed RS:"+amount+ "using Credit Card Holder :"+cardHolderName);
	 }
	 
 }
 
 final class DebitCardPayment implements Shopping1{
	 private String bankName;
	 DebitCardPayment(String bankName){
		 this.bankName = bankName;
	 }
public void makePayment(double amount) {
	 IO.println("Paid RS:"+amount+ "using Debit Card Holder :"+bankName);

	 }
	 public void makeRefund(double amount) {
		 IO.println("Refunded RS:"+amount+ "using Debit Card Holder :"+bankName);
	 }
 }
 final class UpiPayment implements Shopping1{
	 private String upiId;
	 UpiPayment(String upiId){
		 this.upiId = upiId;
	 }
public void makePayment(double amount) {
	 IO.println("Paid RS:"+amount+ "using UPI ID :"+upiId);

	 }
	 public void makeRefund(double amount) {
		 IO.println("Refunded RS:"+amount+ "using UPI ID :"+upiId);
	 }
 }
 
 class ShoppingCart{
	 private double totalAmount;
	 ShoppingCart(double totalAmount){
		 this.totalAmount = totalAmount;
	 }
	 
	 public void checkOut(Shopping1 payment) {
		 IO.println("Starting checkout for amount RS : "+totalAmount);
		 payment.makePayment(totalAmount);
	 } 
public void cancelOrder(Shopping1 payment) {
		  IO.println("Order Cancelled.Initiating Refund....");
		  IO.println("Cancelling order for amount RS :"+totalAmount);
		  payment.makeRefund(totalAmount);
	 }
 }
