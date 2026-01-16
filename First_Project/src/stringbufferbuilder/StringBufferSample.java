package stringbufferbuilder;

class StringBufferSample
{
	public static void main (String args[])
	{
		StringBuffer sb=new StringBuffer("Hello");
	
	sb.append("world");
	System.out.println(sb); //Hello world
	
	sb.insert(5,"java");
	System.out.println(sb);
	
	sb.replace(5,9,"welcome");
	System.out.println(sb);
	
	sb.reverse();
	System.out.println(sb);
	
	System.out.println(sb.length()); //return number of character present
	System.out.println(sb.capacity()); // return current capacity(total space)
	}
}