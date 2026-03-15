package ExecutableLc;

public class ClassCastExc {
void main() {
	ClassCast.handleClassCastException();
}
}
class ClassCast{
public static void handleClassCastException() {
	Object [] arr = {"Hello",true,"Java"};
	for(Object obj:arr) {
		try {
			String str = (String) obj;
			IO.println("Casting successful: "+str);
//			throw new ClassCastException();
		}
		catch(ClassCastException e) {
			IO.println("Cannot cast"+obj.getClass().getName()+"to String.");
			e.printStackTrace();
		}
	}

}}

