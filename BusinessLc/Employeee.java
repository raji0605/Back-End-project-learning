package BusinessLc;

public class Employeee {
private int employeeNumber;
private String employeeName;
private double employeeSalary;
public Employeee(int employeeNumber,String employeeName,double employeeSalary) {
	this.employeeNumber = employeeNumber;
	this.employeeName = employeeName;
	this.employeeSalary = employeeSalary;
	
	}
public void setNumber(int employeeNumber) {
	this.employeeNumber = employeeNumber;
	
}
public void setName(String employeeName) {
	this.employeeName = employeeName;
}
public void setSalary(double employeeSalary) {
	this.employeeSalary = employeeSalary;
}
public int getNumber() {
	return employeeNumber;
}
public String getName() {
	return employeeName;
}
public Double getSalary() {
	return employeeSalary;
	
}
public String getEmployeeDesignation(double employeeSalary) {
	
	this.employeeSalary+=employeeSalary;
	if(this.employeeSalary >= 120000) {
		return "Employee is a HR";
	}
	else if(this.employeeSalary >= 90000) { 
		return "Employee is a Developer";
	}
	else if(this.employeeSalary >= 60000) {
		return "Employee is a designer";
	}
	else {
	return "Employee is a Tester";
	}

}
public String toString() {
	return "Employee Details: \nEmployeeNumber: "+employeeNumber+"\nEmployeeName: "+employeeName+"\nEmployeeSalary: "+employeeSalary;
}


}
