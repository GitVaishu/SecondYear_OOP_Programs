package HRD_Application;

public class Manager extends Employee {
	 private double bonus;
	public Manager(String name, int id, double baseSalary,double bonus) {
		super(name, id, baseSalary);
		this.bonus=bonus;
	}
	@Override
    public double calculateSalary() {
        return baseSalary + bonus;
    }

    @Override
    public String getRole() {
        return "Manager";
    }

    @Override
    public void work() {
        System.out.println(name + " is managing team and project activities.");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("Role: " + getRole());
    }

}
