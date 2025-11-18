package HRD_Application;

public class Intern extends Employee {
	private double stipend;
	public Intern(String name, int id, double baseSalary,double stipend) {
		super(name, id, baseSalary);
		// TODO Auto-generated constructor stub
		this.stipend=stipend;
	}
	@Override
    public double calculateSalary() {
        return baseSalary + stipend;
    }

    @Override
    public String getRole() {
        return "Intern";
    }

    @Override
    public void work() {
        System.out.println(name + " is assisting in projects and learning new skills.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Stipend: " + stipend);
        System.out.println("Total Salary: " + calculateSalary());
        System.out.println("Role: " + getRole());
    }

}
