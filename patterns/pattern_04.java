package patterns;
//1 2 3
//4 5 6
//7 8 9
public class pattern_04 {
public static void main(String []args) {
	int count = 0;
	for(int i=1;i<=3;i++) {
		for(int j=1;j<=3;j++) {
			IO.print(++count+" ");
		}
		IO.println();
	}
}
}
