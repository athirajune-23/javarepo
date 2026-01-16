package exception_handling;

public class ThrowSample {

	public static void main(String[] args) 
	{
		int age=20;
		if(age<18)
		{
			throw new ArithmeticException("Not eligible for vote"); //manually throw an exception
			
		}
			System.out.println("Eligible for vote");		

	}

}


/*
public class ThrowSample {

	public static void main(String[] args) 
	{
		int age=20;
		if(age<18)
		{
			try {
			throw new Exception("Not eligible for vote"); //manually throw an exception
			
		}
			catch(Exception r)
			{
				System.out.println(r.getMessage()); nammal kodukuna message allathe get chyth edukanum patum
			}
		}
		
	}

}

 */