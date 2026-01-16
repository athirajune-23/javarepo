package encapsulation_assignment;

public class User {

	public static void main(String[] args) 
	{
		Bank b=new Bank();
		
		b.setPin(12356);
		
		b.validatePin();

	}

}
