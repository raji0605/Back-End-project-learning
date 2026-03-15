package ExecutableLc;

public class ClassNotFoundExc {
void main(){
	String str = IO.readln("Enter the class name to load: ");
	ClassNotFound c = new ClassNotFound(str);
}


}
class ClassNotFound{
	ClassNotFound(String name){
		try {
			IO.println("Class loaded successfully: "+Class.forName(name));
		}
		catch(ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
}
/* package Exception_handling;

public class ClassNotexcep 
{
	public static void main(String[] args) 
	{
		
		String str = IO.readln("Enter the class name to load:");
		ClassNotFound ee= new ClassNotFound(str);//java.lang.String
		
	}

}

class ClassNotFound
{
	public ClassNotFound(String str)
	{
		try
		{
			Class name=  Class.forName(str);
			System.out.println("Class loaded successfully :"+name);
		}
		catch(ClassNotFoundException e)
		{
			e.printStackTrace();
		}
	}
}*/
