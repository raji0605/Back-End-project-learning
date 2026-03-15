package ExecutableLc;

public class ArrayStroreExample {
void main() {
	try {
		IO.println("Output as :");
		storeObjects();
	}
	catch(ArrayStoreException e) {
		
		IO.println("ArrayStoreException caught: "+e.getMessage()+" Cannot be Stored in an array of java.lang.String");
//		e.printStackTrace();
	}
	}
public static void storeObjects() {
	Object arr[] = new String[5];
	arr[0] = "Hello";
	arr[1] = "World";
	arr[2] = "Java";
	arr[3] =7;
	arr[4] = 2.1;
	IO.println("Objects stored successfully.");
	 
}
}
