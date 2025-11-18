package HRD_Application;
import java.util.ArrayList;
import java.util.Scanner;
public class Main {
  public static void main(String[] args)
  {
	  ArrayList<Employee> employees= new ArrayList<>();
	  Scanner sc= new Scanner(System.in);
	  int choice;
	  do {
		  System.out.println("\n--- Employee Management System ---");
          System.out.println("1. Add Manager");
          System.out.println("2. Add Intern");
          System.out.println("3. Display All Employees");
          System.out.println("4. Exit");
          System.out.print("Enter your choice: ");
          choice = sc.nextInt();
          sc.nextLine();  // consume newline
          switch(choice) {
          case 1 : 
        	  System.out.println("Enter Name: ");
        	  String mName=sc.nextLine();
        	  System.out.print("Enter ID: ");
              int mId = sc.nextInt();
              System.out.print("Enter base salary: ");
              double mBase = sc.nextDouble();
              System.out.print("Enter bonus: ");
              double bonus = sc.nextDouble();
              employees.add(new Manager(mName, mId, mBase, bonus));
              System.out.println("Manager added successfully!");
              break;    
          case 2:
              System.out.print("Enter name: ");
              String iName = sc.nextLine();
              System.out.print("Enter ID: ");
              int iId = sc.nextInt();
              System.out.print("Enter base salary: ");
              double iBase = sc.nextDouble();
              System.out.print("Enter stipend: ");
              double stipend = sc.nextDouble();
              employees.add(new Intern(iName, iId, iBase, stipend));
              System.out.println("Intern added successfully!");
              break;

          case 3:
              if (employees.isEmpty()) {
                  System.out.println("No employees to display.");
              } else {
                  System.out.println("\n--- Employee Details ---");
                  for (Employee e : employees) {
                      System.out.println("----------------------------");
                      e.displayInfo();
                      e.work();
                  }
              }
              break;

          case 4:
              System.out.println("Exiting... Thank you!");
              break;

          default:
              System.out.println("Invalid choice! Try again.");
      }

  } while (choice != 4);
	  sc.close(); 
          }
	  

  }

