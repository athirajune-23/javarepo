package exception_handling;

public class ExceptionTest 
{
	
	public static void main(String[] args) 
	{
		try {
			int a=10;
			int b=0;
			int result=10/0;
			System.out.println(result);
		}
		
		catch(ArithmeticException r) 
		{
			System.out.println("Cannot divided by zero");
		}
		
		finally 
		{
			System.out.println("finally block is also known as cleanup block");
		}
	}

}
