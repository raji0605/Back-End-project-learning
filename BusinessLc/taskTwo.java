package BusinessLc;

public class taskTwo {
int employeeId;
String employeeName;
double employeeSalary;
public void setEmployeeData(int id,String name,double salary){
	employeeId = id;
	employeeName = name;
	employeeSalary = salary;
}
public void getEmployeeData() {
	IO.println("Employee id is: "+employeeId);
    IO.println("Employee name is: "+employeeName);
    IO.println("Employee salary is: "+employeeSalary);
}
}
