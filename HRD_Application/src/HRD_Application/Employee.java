package HRD_Application;

public class Employee implements Payable {
   protected String name;
   protected int id;
   protected double baseSalary;
   
   public Employee(String name,int id, double baseSalary)
   {
	   this.name=name;
	   this.id=id;
	   this.baseSalary=baseSalary;
   }

@Override
public double calculateSalary() {
	return baseSalary;
}

@Override
public String getRole() {
	
	return "General Employee";
}

@Override
public void work() {
	// TODO Auto-generated method stub
	System.out.println(name + "is working on general tasks.");
	
}
   public void displayInfo() {
	   System.out.println("Name: " + name);
       System.out.println("ID: " + id);
       System.out.println("Base Salary: " + baseSalary);

   }
}
