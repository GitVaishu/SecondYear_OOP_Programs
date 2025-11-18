package Circle_grpb_1;
import java.util.*;
import java.util.Scanner;
public class ShapeDemo {
 public static void main(String[] args)
 {
	 Scanner sc= new Scanner(System.in);
	 try {
		 System.out.print("Enter radius of Circle: ");
	        double radius = sc.nextDouble();
	        System.out.print("Enter length and width of Rectangle: ");
	        double length = sc.nextDouble();
	        double width = sc.nextDouble();
	        System.out.print("Enter sides a, b, c of Triangle: ");
	        double a = sc.nextDouble();
	        double b = sc.nextDouble();
	        double c = sc.nextDouble();
	        if(radius<0 || a<0 || b<0||c<0 || length<0 || width<0)
	        {
	        	throw new IllegalArgumentException("This Parameter can not be negative");
	        }
	        shape circle = new Circle(radius);
	        shape rectangle = new Rectangle(length,width);
	        shape triangle = new Triangle(a,b,c);
	        circle.display();
	        rectangle.display();
	        triangle.display();
	        
	        }
	 catch(IllegalArgumentException e)
	 {
		 System.out.println("Exception caught : "+e.getMessage());
	 }
	 catch(InputMismatchException e)
	 {
		 System.out.println("This is not expected");
	 }
	 finally
	 {
		 sc.close();
		 System.out.println("This is always here for you");
		 
	 }
 }
}
