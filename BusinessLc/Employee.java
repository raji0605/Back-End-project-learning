package BusinessLc;

public class Employee {
private String fname;
private String lname;
private int empID;
private double salary;
private int noOfProjects;

public Employee(String fname,String lname,int empID,double salary,int noOfProjects) {
	this.fname = fname;
	this.lname =lname;
	this.empID = empID;
	this.salary = salary;
	this.noOfProjects = noOfProjects;
}
public String toString() {
	return "FirstName:\n"+fname+" "+lname+"employeeID:\n"+empID+"salary:\n"+salary+"noOfProjects:"+noOfProjects;
}
public void calculateSalary() {
	if(noOfProjects>5 && noOfProjects<10) {
		salary = salary + 5000;
	}
	else if(noOfProjects>10 && noOfProjects<20) {
		salary = salary + 1000;
	}
	else{
		salary = salary + 15000;
	}
}
}
