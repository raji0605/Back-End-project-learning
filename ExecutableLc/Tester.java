package ExecutableLc;

public class Tester {
void main(String []args) {
	for(String s : args) {
		try {
		SubClass sc = new SubClass();
			sc.loadingClass(s);
		IO.println("Class "+s+" loaded successfully.");
		}
		catch (ClassNotFoundException e) {
			e.getMessage();
			e.toString();
			e.printStackTrace();
		}
	}
}
}
class ParentClass{
	public void loadingClass(String name) throws ClassNotFoundException {
		Class.forName(name);
//		 try {
//			IO.println("Class "+Class.forName(name)+" loaded successfully");;
//		 } catch (ClassNotFoundException e) {
//			
//			e.printStackTrace();
//		 }
	}
}
class SubClass extends ParentClass{
	public void loadingClass(String name) throws ClassNotFoundException{
		if(name.equals(null) || name.isEmpty()) {
			throw new IllegalArgumentException();
		}
		super.loadingClass(name);
//		try {
//			IO.println("Class "+Class.forName(name)+"loaded successfully");
//		}
//		catch(ClassNotFoundException e) {
//			e.printStackTrace();
//		}
	}
}
