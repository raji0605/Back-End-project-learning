package ExecutableLc;

import BusinessLc.Student;

public class Student_properties {
void main() {
	
	while(true) {
		String name = IO.readln("Enter the name of the student:");
		int age = Integer.parseInt(IO.readln("Enter the student age:"));
		String grade = IO.readln("Enter the grade:");
		Student s  = Student.studentObject(name, age, grade);
		IO.println(s);
		String b = IO.readln();
		if(b.equalsIgnoreCase("no"))
		{
			IO.println("Task is Completed");
			System.exit(0);
		}
	}
}
}
