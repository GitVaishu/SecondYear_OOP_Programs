package complexoperation;
import java.util.*;

public class Main {
 public static void main(String[] args)
 {   Scanner sc=new Scanner(System.in);
	 try {
		 System.out.println("Enter real and imaginary parts of first complex number:");
	        int real1 = sc.nextInt();
	        int imaginary1 = sc.nextInt();

	        System.out.println("Enter real and imaginary parts of second complex number:");
	        int real2 = sc.nextInt();
	        int imaginary2 = sc.nextInt();
          Complex c1= new Complex(real1,imaginary1);
          Complex c2= new Complex(real2,imaginary2);
          System.out.println("Addition: " + c1.add(c2));
          System.out.println("Subtraction: " + c1.sub(c2));
          System.out.println("Multiplication: " + c1.mul(c2));
         
              System.out.println("Division: " + c1.div(c2));
	 }catch(ArithmeticException e)
	 {
		 System.out.println(e.getMessage());
	 }
	 catch(InputMismatchException e)
	 {
		 System.out.println("Input mismatch");
	 }
	 finally
	 {
		 sc.close();
		 System.out.println("fInally");
	 }
 }
}
