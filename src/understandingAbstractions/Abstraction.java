package understandingAbstractions;

public class Abstraction
{
	    public static void main(String[] args) 
	    {
	        Shape circle = new Circle("Red", 5);
	        Shape rectangle = new Rectangle("Blue", 4, 6);

	        Drawable d1 = (Drawable) circle;
	        Drawable d2 = (Drawable) rectangle;

	        circle.displayColor();
	        System.out.println("Circle Area: " + circle.calculateArea());
	        d1.draw();

	        rectangle.displayColor();
	        System.out.println("Rectangle Area: " + rectangle.calculateArea());
	        d2.draw();
	    }
}