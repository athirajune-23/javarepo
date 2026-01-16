package collection_sample;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class ArrayListSample
{
	public static void main(String[] args) 
	{
		
		ArrayList<String> fruits=new ArrayList<String>();
	
		fruits.add("banana"); //add elements to ArrayList
		fruits.add("orange");
		fruits.add("mango");
		System.out.println(fruits);

		fruits.add(0,"lemon"); //add elements on index
		System.out.println(fruits);
		
		System.out.println(fruits.get(2)); //get elements from ArrayList
		
		fruits.set(0,"kiwi"); // use to modify elements in ArrayList
		System.out.println(fruits);
		
		fruits.remove(3); //remove based on index
		System.out.println(fruits);
		
		System.out.println(fruits.size()); // to return size-how many elements on ArrayList
		
//		fruits.clear(); //clear all elements
//		System.out.println(fruits);

		Collections.sort(fruits);
		System.out.println(fruits);
		
		for(int i=0;i<fruits.size();i++)
		{
			System.out.println(fruits.get(i));
		}
		
		for(String f:fruits)
		{
			System.out.println(f + ",");
		}
		
		Iterator<String> it=fruits.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
	
//		ArrayList<Integer>numbers=new ArrayList<Integer>();
//		numbers.add(10);
//		numbers.add(20);
//		numbers.add(30);
//		numbers.add(40);
//		System.out.println(numbers);


//	for(int i=0;i<numbers.size();i++)
//	{
//		System.out.println(numbers.get(i));
//	}
//	
//	for(int f:numbers)
//	{
//		System.out.println(f);
//	}

//		ArrayList list= new ArrayList();
//		
//		list.add("java");
//		list.add("apple");
//		list.add(5);
//		list.add(4.5);
//		list.add(true);
//		list.add(5);
//		System.out.println(list);
			
	}
}
