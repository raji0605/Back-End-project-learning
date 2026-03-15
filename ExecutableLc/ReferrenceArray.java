package ExecutableLc;

public class ReferrenceArray {
void main() {
	int size = Integer.parseInt(IO.readln("Enter the size of an array:"));
	Reference r[] = new Reference[size];
	for(int i = 0;i<size;i++) {
		int id = Integer.parseInt(IO.readln("Enter the id: "));
		String name = IO.readln("Enter the name: ");
		int roll = Integer.parseInt(IO.readln("Enter the roll no: "));
		String sub = IO.readln("Enter the sub: ");
		r[i] = new Reference(id,name,roll,sub);
		IO.println(r[i].toString());
		}
	IO.println("Printing the reference values:");
	for(Reference reference:r) {
		
		IO.println("students data at "+reference);
	}
	int searchId = Integer.parseInt(IO.readln("Enter the id you want to search for: "));
	boolean isFound = false;
	for(Reference reference:r) {
		if(searchId == reference.getId()) {
			IO.println(reference);
			isFound = true;
			break;
		}
	}
	if(!isFound) {
		IO.println("The element you are searching with "+searchId+"is not found ");
	}
}
}
class Reference{
	private int id;
	private String name;
	private int roll;
	private String sub;
	Reference(int id,String name,int roll,String sub){
		this.id = id;
		this.name = name;
		this.roll = roll;
		this.sub = sub;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getRoll() {
		return roll;
	}
	public void setRoll(int roll) {
		this.roll = roll;
	}
	public String getSub() {
		return sub;
	}
	public void setSub(String sub) {
		this.sub = sub;
	}
	public int getId() {
		return id;
	}
	@Override
	public String toString() {
		return "Reference [id=" + id + ", name=" + name + ", roll=" + roll + ", sub=" + sub + "]";
	}
	
	
}
