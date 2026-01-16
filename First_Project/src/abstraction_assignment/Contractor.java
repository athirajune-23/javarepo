//package abstraction_assignment;
//
//public class Contractor extends Employee
//{
//	int workinghours;
//	Contractor(double paymenthours,int workinghours)
//	{
//		super(paymenthours);
//		this.workinghours=workinghours;
//		
//	}
//
//	@Override
//	void calculateSalary() 
//	{
//	
//		double contractsalary=paymenthours*workinghours;
//		System.out.println("contract base salary is"+contractsalary);
//	}
//	
//}

package abstraction_assignment;
public class Contractor extends Employee
{
	public void calculateSalary(int paymentperhour)
	{
		int workinghours=15;
		int salary=paymentperhour*workinghours;
		System.out.println("Contractor salary is:"+""+salary);
	}
}