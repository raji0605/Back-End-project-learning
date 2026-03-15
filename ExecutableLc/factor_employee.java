package ExecutableLc;

import BusinessLc.FactorEmployee;

public class factor_employee {
void main() {
	while(true) {
		String name = IO.readln("Enter the name:");
		int id = Integer.parseInt(IO.readln("Enter the ID:"));
		String department = IO.readln("Enter department:");
		double salary = Double.parseDouble(IO.readln("Enter salary:"));
		String s = IO.readln();
		FactorEmployee f = FactorEmployee.EmployeeObject(name, id, department, salary);
		IO.println(f.calculateAnnualSalary());
		IO.println(f.toString());
		if(s.equalsIgnoreCase("no")) {
			IO.println("Terminated");
			System.exit(0);
		}
		
	}
}
}
