import java.util.*;
class TreeSetCRUD
{
	public static void main(String args[])
	{
		TreeSet <Integer> ts = new TreeSet<>();
		
		//create
		ts.add(30);
		ts.add(18);
		ts.add(96);
		System.out.println("After Adding: "+ts);
		//read
		System.out.println("Read Elements from TreeSet: ");
		for(Integer i: ts)
		{
			System.out.println(i);
		}
		//update
		ts.remove(96);
		ts.add(45);
		System.out.println("Updated Set: " +ts);
		//remove
		ts.remove(45);
		System.out.println("After Deletion: " +ts);
	}
}