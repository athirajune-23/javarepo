package exception_handling;

public class ExceptionTesttwocatch 
{
	public static void main(String args[])
	{
		
	try 
	{
		int []array= {10,20,30};
	
		System.out.println(array[5]);
	
		int a=10/0;
		System.out.println(a);
	}
	
	catch(ArithmeticException e)
	{
		System.out.println("ArithmeticException occured");
	}
	catch(Exception ee)
	{
		System.out.println("ArrayIndexOutOfBound occured");
	}
}
			
}

