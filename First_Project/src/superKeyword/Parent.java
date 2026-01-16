package superKeyword;

public class Parent {
	
	int x=101;
	
	Parent(int a)
	{
		//this("hello");
		System.out.println("this is parent constructor" +" " + a);
	}
	
	Parent(String b)
	{
		this(22);
		System.out.println("this is string argument constructor" +" "+b);
	}

		void show() 
		{
			System.out.println("This is parent show method");		
		}
}
