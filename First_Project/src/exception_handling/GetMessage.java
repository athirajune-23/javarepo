package exception_handling;

public class GetMessage {

	public static void main(String[] args) 
	{
		try
		{
			int a=3/0;
		}
		catch(ArithmeticException aa)
		{
			System.out.println("The number is not"+ aa.getMessage());
			
			System.out.println("PrintStackTrace():"); // e line venonn ila
			aa.printStackTrace();
		}

	}

}
