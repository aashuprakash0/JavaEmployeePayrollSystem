package payroll_system;

import java.util.ArrayList;

public class payRollSystem {
	private ArrayList<Employee>employeeList;
	public payRollSystem() {
		employeeList= new ArrayList<>();
	}
	public void addEmployee(Employee employee) {
		employeeList.add(employee);
	}
	public void removeEmployee(int id) {
		Employee employeeToRemove=null; 
		for(Employee employee: employeeList) {
			if (employee.getID()==id) {
				employeeToRemove=employee; 
				break ; 	
			}
		}
		if(employeeToRemove != null) {
			employeeList.remove(employeeToRemove);
		}
	}
	public void displayEmployeInfo() {
		for(Employee employee : employeeList) {
		System.out.println(employee);
		}
	}
	
}
