package multipleinheritance;

public class child extends Father,Mother
{
	
	void job()
	{
		System.out.println("iam a student");
	}
	public static void main(String[] args)
	{
	child c=new child();
	c.job();
	c.sing();
	}

}
