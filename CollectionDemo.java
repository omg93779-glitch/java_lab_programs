import java.util.*;
class CollectionDemo
{
	public static void main(String[] args)
	{
		List<String> n = new ArrayList<>();
		n.add("C");
		n.add("JAVA");
		n.add("C++");
		n.add("PYTHON");
		System.out.println(n);
		Set<String> set = new HashSet<>(n);
		System.out.println(set);
		Map<Integer,String> map = new HashMap<>();
		map.put(1,"Bellam");
		map.put(2,"Prasad");
		System.out.println(map);
 	}
}