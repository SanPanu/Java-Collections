package setInterface;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.TreeSet;

public class Basic_Example_with_HashSet {

	public static void main(String[] args) 
	{
		//HashSet---Not maintain Order
		HashSet<String>set=new HashSet<>();
		set.add("Apple");
		set.add("cucumber");
		set.add("Banana");
		set.add("watermelon");
		set.add("deed");
		set.add("Apple");//Duplicate Not allowed it ignore 
		
		System.out.println("List of all set : "+set);
		
		Iterator<String>itr=set.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		
		
		
		
		//Linked HashSet --Maintain Order 
		LinkedHashSet<String>set2=new LinkedHashSet<>();
		set2.add("Apple");
		set2.add("cucumber");
		set2.add("Banana");
		set2.add("watermelon");
		set2.add("deed");
		
		System.out.println("List of all Linkedset : "+set2);
		
		//TreeSet---Sorted Order
		
		TreeSet<String>set3=new TreeSet<>();
		set3.add("Apple");
		set3.add("cucumber");
		set3.add("Banana");
		set3.add("watermelon");
		set3.add("deed");
		
		System.out.println("List of all TreeSet : "+set3);

	}

}
