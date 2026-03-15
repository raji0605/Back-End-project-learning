package ExecutableLc;

import java.util.function.Consumer;

public class StudentNotification {
void main() {
	int n = Integer.parseInt(IO.readln("Enter number of Students: "));
	for(int i = 1;i<=n;i++) {
		IO.println("Enter the details of Student "+i);
		int id = Integer.parseInt(IO.readln("Enter ID: "));
		String name = IO.readln("Enter Name: ");
		String course = IO.readln("Enter Course: ");
		Student s = new Student(id,name,course);
		Consumer<Student> c = stud -> 
		IO.println("Hello "+stud.getName()+"! Welcome to the "+stud.getCourse()+"course");
		c.accept(s);
	}
}
}
class Student{
	private int id;
	private String name;
	private String course;
	
	Student(int id, String name,String course){
		this.id = id;
		this.name = name;
		this.course = course;
		
	}
	public String getName() {
		return name;
	}
	public String getCourse() {
		return course;
	}
	
}
