package ExecutableLc;

import java.util.Random;
import java.util.function.Supplier;

public class PasswordGenerator {
public static void main() {
	 String upper = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	 String lower = "abcdefghijklmnopqrstuvwxyz";
	 String digits = "0123456789";
	 String special = "@#$%!&*"; 
String totalChar = upper + lower + digits + special;

Supplier<String> pwd = () ->{
	Random random = new Random();
	String password = "";
	for(int i = 1;i<=8;i++) {
		int randomNum = random.nextInt(totalChar.length());
		char randomChar = totalChar.charAt(randomNum);
		password = password+randomChar;
	}
	return password;
	
};
String password = pwd.get();
IO.println(password);
}
}
