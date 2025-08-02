package understandingAbstractions;

	public abstract class Shape {
	    protected String color;

	    public Shape(String color) {
	        this.color = color;
	    }

	    // Abstract method – must be implemented by subclasses
	    public abstract double calculateArea();

	    // Concrete method – common to all shapes
	    public void displayColor() {
	        System.out.println("Shape color: " + color);
	    }
	}

