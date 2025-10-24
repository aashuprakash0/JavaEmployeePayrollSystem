package payroll_system;

abstract class Employee {

	private String name; 
	
	private int id ;
	
 public Employee(String name, int id) {
	this.name=name; 
	this.id=id;
}
 public String getName() {
	 return name; 
 }
 public int getID() {
	 return id; 
 }
 
  public abstract double calculateSalary();
  //@overide 
  public String toString() {
	  return "Employee[Name="+name+ ", id="+id+ ", salary="+calculateSalary()+"]";
  }
	
}
