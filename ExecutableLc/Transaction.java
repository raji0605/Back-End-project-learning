package ExecutableLc;

public class Transaction 
{
void main() {
	IO.println("Payment Menu");
	IO.println("Please select any one Payment Method from the Menu :");
	IO.println("\t\t 1) Payment by using Cash ");
	IO.println("\t\t 2) Payment by using Credit Card ");
	IO.println("\t\t 3) Payment by using Debit Card ");
	IO.println("Please enter your Payment choice [1/2/3]");
	int choice = Integer.parseInt(IO.readln());
	switch(choice) {
	case 1 ->{
		double amount = Double.parseDouble(IO.readln());
		Data p = new Data();
		p.makePayment(amount);
		
		}
	case 2 ->{
		String cardHolderName = IO.readln();
		String creditCardNumber = IO.readln();
		double amount = Double.parseDouble(IO.readln());
		Data p = new Data();
		p.makePayment(cardHolderName,creditCardNumber,amount);
		}
	case 3 ->{
//		String cardHolderName = IO.readln();
		String debitCardNumber = IO.readln();
		double amount = Double.parseDouble(IO.readln());
		Data p = new Data();
		p.makePayment(debitCardNumber,amount);
		}
	}
}
}



//BLC class

class Data{
	
	
	public void makePayment(double amount)
        {
		boolean b = validateAmount(amount);
		if(b) {
			
			IO.println("Processing Payment via Cash...");
			IO.println("Amount Paid Rs :"+amount);
			IO.println("Payment successfull!");
		}
		else {
			System.err.println("Amount should be greater than zer0");
			System.exit(0);

		}
        }
	
	public void makePayment(String cardHolderName,String creditCardNumber,double amount) {
		boolean b = validateCardNumber(creditCardNumber);
		if(b) {
			
			IO.println("Processing payment via Credit Card...");
			IO.println("Card Holder:"+cardHolderName);
			IO.println("Card Number:"+creditCardNumber);
			IO.println("Amount Paid Rs :"+amount);
			IO.println("Payment successfull!");
		}
		else {
			System.err.println("Error: Invalid card number. It must be 16 digits");
//			System.exit(0);
		}
	}
	public void makePayment(String debitCardNumber,double amount) {
		maskCardNumber(debitCardNumber);
		
		IO.println("Processing payment via debit Card...");
		IO.println("Card Number:"+maskCardNumber(debitCardNumber));
		IO.println("Amount Paid Rs :"+amount);
		IO.println("Payment successfull!");
	}
	private boolean validateAmount(double amount) {
		
	if(amount<=0) {
//		System.err.println("Amount should be greater than zer0");
//		System.exit(0);
//		
		return false;
	}
	return true;
	}
	private boolean validateCardNumber(String cardNumber) {
		if(cardNumber.length()!=16) {
//			System.err.println("Error: Invalid card number. It must be 16 digits");
//			System.exit(0);
			return false;
		}
		
		return true;
	}
	private String maskCardNumber(String cardNumber) {
         String str="****-****-****-"+cardNumber.substring(12);
		return str;
	}
}
