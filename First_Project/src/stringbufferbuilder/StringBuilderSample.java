package stringbufferbuilder;

public class StringBuilderSample 
{
	public static void main(String args[])
	{
		StringBuilder sb1=new StringBuilder("python");
		
		sb1.append("java");
		System.out.println(sb1);
		
	sb1.delete(6, 10);
	System.out.println(sb1);
		
		
	}
}
