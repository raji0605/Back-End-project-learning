package ExecutableLc;

import java.util.function.Consumer;

public class ValueModifier {
	public static void main() {
		
	int num = Integer.parseInt(IO.readln("Enter the number:"));
	if(num>0) {
	Consumer<Integer> doubled=a->IO.println("After doubling the value: "+(a*2));
	Consumer<Integer> increment=a->IO.println("After incrementing the value by 3: "+(a+3));
	Consumer<Integer> squared=a->IO.println("After squaring the value: "+(a*a));
	IO.println("Original value: "+num);
	modifyValue(num,doubled);
	modifyValue(num,increment);
	modifyValue(num,squared);
	}
	else
	{
		Consumer<Integer> doubled=a->IO.println("After doubling the value: "+(a*2));
		Consumer<Integer> increment=a->IO.println("After incrementing the value by 3: "+(a+3));
		IO.println("Original value: "+num);
		modifyValue(num,doubled);
		modifyValue(num,increment);
	}
	
	
  }
	public static void modifyValue(int value,Consumer<Integer> consumer)
	{
		consumer.accept(value);
	}
}
