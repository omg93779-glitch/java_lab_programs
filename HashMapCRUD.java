import java.util.*;
class HashMapCRUD
{
	public static void main(String args[])
	{
		HashMap<Integer,String> hmap=new HashMap<>();
		hmap.put(1,"Java");
		hmap.put(2,"C");
		hmap.put(3,"C++");
		for(Map.Entry<Integer,String> entry : hmap.entrySet())
		{
			System.out.println(entry.getKey()+"---->"+entry.getValue());
		}
		hmap.put(2,"Python");
		System.out.println("After updating key 2"+hmap.get(2));
		hmap.remove(1);
		System.out.println(hmap);
	}
}