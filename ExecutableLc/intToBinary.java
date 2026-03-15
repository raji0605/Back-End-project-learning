package ExecutableLc;

public class intToBinary {
public static void main(String [] args)
{
	int num = Integer.parseInt(IO.readln("enter a number"));
	int remainder=0;
	IO.print("Integer to binary:");
	while(num!=0) {
		 remainder = num % 2;
		 IO.print(remainder);
		num = num/2;
	} 
	} 
}
