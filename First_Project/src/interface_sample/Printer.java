package interface_sample;

public class Printer implements Printable,Scannable // multiple inheritance
{
	public void Print()
	{
		System.out.println("Printing Documents");
	}
	
	public void Scan()
	{
		System.out.println("Scan documents");
	}
	
	public static void main(String args[])
	{
		Printer p=new Printer();
		p.Print();
		p.Scan();
	}	
}
