package ExecutableLc;

//import java.sql.Array;

public class SwappingArray {
void main() {
	int size = Integer.parseInt(IO.readln("Enter the size of an array:"));
	int arr[] = new int[size];
	int temp = 0;
	for(int i = 0;i < size; i++) {
		arr[i] = Integer.parseInt(IO.readln("Enter the array values: "));
	}
	IO.println("Printing array values: ");
	IO.print("Array elements in ascending order: {");
	for(int i = 0 ; i < arr.length; i++) {
		for(int j= i+1;j<arr.length;j++) {
			if(arr[i]>arr[j]) {
				
				temp = arr[i];
				arr[i] = arr[j];
				arr[j] = temp;
			}
		}
		IO.print(+arr[i]);
		IO.print(",");
	}
	IO.print("}");
}
}
