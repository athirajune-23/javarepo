package polymorphism_assignment;

public class Seasondiscount {

	public static void main(String[] args) 
	{
		float TotalAmount=2000;
		
		OffSeason obj = new OffSeason();
		obj.discount(TotalAmount);
		
		OffSeason obj1 = new OnSeason(); //upcasting
		obj1.discount(TotalAmount);
	
	}

}
