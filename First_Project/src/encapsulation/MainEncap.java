package encapsulation;

public class MainEncap 
{
	public static void main(String[] args) 
	{
		EncapTest et=new EncapTest();
		et.setName("Athira");
		et.setId("Id002");
		et.setAge(27);
		
		System.out.println("Name is" +" " + et.getName());
		System.out.println("Id is" +" " + et.getId());
		System.out.println("Age is" +" " + et.getAge());
	}
}

//real world example is ATM
