package patterns;

public class pattern_06 {
public static void main(String []args) {
	int c = 0;
	for(int i=1;i<=4;i++) {
		for(int j=1;j<=i;j++) {
			IO.print(++c+" ");
		}
		IO.println();
	}
}
}
