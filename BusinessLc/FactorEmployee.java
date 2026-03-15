package BusinessLc;

public class FactorEmployee {
  private String name;
  private int id;
  private String department;
  private double salary;
  private FactorEmployee(String name,int id,String department,double salary) {
	  this.name = name;
	  this.id = id;
	  this.department = department;
	  this.salary = salary;
  }
  
  public static FactorEmployee EmployeeObject(String name,int id,String department,double salary) {
	  return new FactorEmployee(name,id,department,salary);
  }

  
  
  
  public double calculateAnnualSalary() {
	 double bonus = 0.0;
	switch(department.toUpperCase()){
	case "Sales" ->  salary = salary + (salary*0.1);
	case "Engineering" -> salary = salary + (salary*0.15);
	case "HR" -> salary = salary + (salary*0.08);
	default -> salary = salary + (salary*0.05);
	}
	return  salary;
  }

  @Override
  public String toString() {
	return "FactorEmployee [name=" + name + ", id=" + id + ", department=" + department + ", salary=" + salary + "]";
  }
  
}
