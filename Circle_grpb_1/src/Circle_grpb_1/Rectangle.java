package Circle_grpb_1;

public class Rectangle extends shape {
	 private double length, width;

	    public Rectangle(double length, double width) {
	        super("Rectangle");
	        this.length = length;
	        this.width = width;
	    }

	    @Override
	    public double getArea() {
	        return length * width;
	    }

	    @Override
	    public double getPerimeter() {
	        return 2 * (length + width);
	    }

}
