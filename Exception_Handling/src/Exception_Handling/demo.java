package Exception_Handling;

public class demo {
  public static void main(String[] args)
  { 
	  
	  try
	  {
		  int age =-5;
	  if(age<0)
	  {
		  throw new IllegalArgumentException("Age can not be negative");
	  }
	  int result = 10 / age;
	  }
	  catch(IllegalArgumentException e)
	  {
		  System.out.println("Cauth: "+ e.getMessage());
	  }
	  finally
	  {
		System.out.println("Always executue ");  
	  }
  }
}
