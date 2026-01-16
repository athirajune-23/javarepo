package exception_handling;

public class ThrowsSample 
{
	static void divide(int a, int b) throws ArithmeticException
	{
		int result=a/b;
		System.out.println(result);
	}

	public static void main(String[] args) 
	{
		try
		{
			divide(10,0);
		}
		catch(ArithmeticException a)
		{
			System.out.println("Exception handled");
		}
	}

}
