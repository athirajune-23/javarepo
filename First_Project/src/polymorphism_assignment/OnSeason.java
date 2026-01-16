package polymorphism_assignment;

public class OnSeason extends OffSeason
{
	void discount(float Amount)
	{
		float dis=Amount * 0.40f;
		
		float finalAmount=Amount-dis;
		
		System.out.println("OnSeason finalAmount is"+" " + finalAmount);
					
	}
}
