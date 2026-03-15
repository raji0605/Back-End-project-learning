package ExecutableLc;

import java.util.function.Function;

public class FunctionApplier {
public static void main() {
	int num = Integer.parseInt(IO.readln("Enter a number:"));
	Function<Integer,Integer> add = a -> {
		return a+5;
	};
	Function<Integer,Integer> mul = a -> {
		return a * 2;
	};
	Function<Integer,Integer> sub = a ->{
		return a - 3;
	};
	
	IO.println("Original value: "+num);
	IO.println("After adding 5: "+applyFunction(num,add));
	IO.println("After Multiplying 2: "+applyFunction(num,mul));
	IO.println("After subtracting 3: "+applyFunction(num,sub));
	
}
public static int applyFunction(int value,Function<Integer,Integer> obj) {
	return obj.apply(value);
}

}
