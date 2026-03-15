package ExecutableLc;

import BusinessLc.Employeee;

public class employee_properties {
	void main() {
int employeeNumber = Integer.parseInt(IO.readln("Enter Employee Number:"));
String employeeName = IO.readln("Enter employee name:");
double employeeSalary = Double.parseDouble(IO.readln("Enter Employee Salary: "));

Employeee e = new Employeee(employeeNumber,employeeName,employeeSalary);
       e.setSalary(employeeSalary);
       IO.println(e.toString());
       double Increment = Double.parseDouble(IO.readln("Enter the increment amount:"));
       e.getEmployeeDesignation(Increment);
       IO.println(e.toString());
       IO.println( e.getEmployeeDesignation(Increment)); 

	}
}
