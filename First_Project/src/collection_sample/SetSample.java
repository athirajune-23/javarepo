package collection_sample;

import java.util.HashSet;
import java.util.Set;

public class SetSample 
{
	public static void main(String args[])
	{
		Set<String>names = new HashSet<String>();
		names.add("vinisha");
		names.add("athira");
		names.add("soofi");
		names.add("nithya");
		names.add("soofi");  //duplicate not allowed
		
	    System.out.println(names);
	    
	   Set<String>moreName= new HashSet<>();
	   moreName.add("athira");
	   moreName.add("shilpa");
	   
	   System.out.println(names.isEmpty());
	   names.addAll(moreName);
	   System.out.println("After addAll() :" +names);
	   
	   Set<String>temp= new HashSet<>(names);
	   temp.retainAll(moreName);               //keeps only common elements
	   System.out.println("After retainAll():" + temp);
	   
	   Set<String>temp2= new HashSet<>(names);
	   temp2.removeAll(moreName);               
	   System.out.println("After removeAll():" + temp2);
	   
	   names.clear();
	   System.out.println("After clear(),is names empty ?" +names.isEmpty());
	    
	
		System.out.println(names.contains("nithya")); //true or false
		
		names.remove("vinisha");
		
		System.out.println(names);
		
		System.out.println("****************************************");
		
		for(String n:names)
		{
			System.out.println(n);
		}
		
		System.out.println(names.size());
		
	}
}
