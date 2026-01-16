package superKeyword;

public class Child1 extends Parent
{
	int y=20;
	Child1()
	{
		super("mrng");
		System.out.println("child");
	}
	
	void show()
	{
		super.show();
			System.out.println("Child show method" +" " + y);
			System.out.println(super.x); //variable from super class
		
	}
	public static void main(String[] args) {
		
		Child1 c= new Child1();
		c.show();
	}

}
