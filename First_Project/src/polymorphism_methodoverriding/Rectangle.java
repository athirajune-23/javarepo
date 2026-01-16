package polymorphism_methodoverriding;

public class Rectangle extends Shape
{
	void draw()
	{
		System.out.println("Draw a rectangle");
	}
	public static void main(String[] args)
	{
		Shape s2=new Shape();
		s2.draw();
		
		Shape s=new Circle(); //upcasting
		s.draw();
		
		Shape s1=new Rectangle();
		s1.draw();
	
	}

}
