//package abstraction_assignment;
//
//public abstract class Employee 
//
//{
//	double paymenthours;
//	Employee(double paymenthours)
//	{
//		this.paymenthours=paymenthours;
//	}
//	abstract void calculateSalary();
// 
//}

package abstraction_assignment;
public abstract class Employee
{
	abstract void calculateSalary(int paymenthour);
}