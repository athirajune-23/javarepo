package polymorphism_assignment;

public class OffSeason 
{
	void discount(float Amount)
	{
		float dis=Amount * 0.15f;
		
		float finalAmount=Amount-dis;
		
		System.out.println("OffSeason finalAmount is"+ " " + finalAmount);
					
	}
}

