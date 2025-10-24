package payroll_system;

public class FulltimeEmployee extends Employee {

	private double monthSalary;
	
	public FulltimeEmployee(String name, int id,double monthSalary) {
		super(name, id);
	   this.monthSalary=monthSalary; 
	}
	//override
	public double calculateSalary() {
		return monthSalary;
	}
   
}
