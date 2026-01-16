package interface_assignment;

public class HDFC implements RBI
{
	public void recurringDeposit()
	{
		double Monthlyamount=5000;
		int Duration=12;
		
		double Totalamount = Monthlyamount * Duration;
		
		double Interest=(Totalamount*Interestrate*Duration)/100;
		
		double Finalamount = Totalamount + Interest;
		
		System.out.println("Finalamount for the customer is:"+Finalamount);
	}
	
	public static void main(String args[])
	{
		HDFC h = new HDFC();
		
		h.recurringDeposit();
	}
}