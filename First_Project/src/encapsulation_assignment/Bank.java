package encapsulation_assignment;

public class Bank 
{
	private int pin;
	
	public void setPin(int pin)
	{
		this.pin=pin;
	}
	public void validatePin()
	{
		if(pin==1001 || pin==1234 || pin==1212)
		{
			System.out.println("pin is valid");
			System.out.println("transaction successfull");
			
		}
		else
		{
			System.out.println("pin is invalid");
			System.out.println("transaction failed");
			
		}
	}
}



