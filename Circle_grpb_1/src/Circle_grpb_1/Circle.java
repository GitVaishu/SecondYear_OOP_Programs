package Circle_grpb_1;

public class Circle extends shape {
    
	
	private double radius;
	public Circle(double radius)
	{ super("Circle");
		this.radius=radius;
	}
	public double getArea()
	{
		return Math.PI * radius * radius;
	}
	public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
 
}
