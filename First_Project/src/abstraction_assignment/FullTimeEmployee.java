//package abstraction_assignment;
//
//public class FullTimeEmployee extends Employee
//{
//	 FullTimeEmployee(double paymenthours) {
//		super(paymenthours);
//		
//	}
//
//	 void calculateSalary()
//	 {
//		double salary=paymenthours*8; 
//		System.out.println("Full time employee salary:"+salary);
//	 }
//	 public static void main(String args[])
//	 {
//		 Contractor c=new Contractor(1000,5);
//		 FullTimeEmployee f=new FullTimeEmployee(2000);
//		 c.calculateSalary();
//		 f.calculateSalary();
//	 }
//}

package abstraction_assignment;
public class FullTimeEmployee extends Employee
{
	public void calculateSalary(int paymentperhour)
	{
		int salary=paymentperhour*8;
		System.out.println("Employee salary is:"+""+salary);
	}
	
	public static void main(String args[])
	{
		Contractor c=new Contractor();
		FullTimeEmployee f=new FullTimeEmployee();
		
		c.calculateSalary(200);
		f.calculateSalary(300);
	
	}
}