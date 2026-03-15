package ExecutableLc;

import BusinessLc.Employee;

public class EmployeeData {
void main() {
	String fname = IO.readln("Enter your firstname:");
	String lname = IO.readln("Enter your lastname");
	int empId = Integer.parseInt(IO.readln("Enter your employeeId:"));
	double salary = Double.parseDouble(IO.readln("Enter Employee salary:"));
	int noOfProjects = Integer.parseInt(IO.readln("Enter noOfProjects:"));
	if(noOfProjects<=0) 
	{
		System.err.println("Number of projects cannot be negative");
		IO.println("Salary remains same:"+salary);
		System.exit(0);
		
		
		}
	Employee e = new Employee(fname,lname,empId,salary,noOfProjects);
	e.calculateSalary();
	IO.println(e.toString());
	}
}
