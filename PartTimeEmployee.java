package payroll_system;

public class PartTimeEmployee extends Employee {
	private int hoursWorked; 
	private double hourlyrate;
	public PartTimeEmployee(String name, int id,int hoursWorked ,double hourlyrate) {
		super(name, id);
		this.hoursWorked=hoursWorked; 
		this.hourlyrate=hourlyrate; 
	}
	//override
		public double calculateSalary() {
			return hoursWorked*hourlyrate;
		}

}
