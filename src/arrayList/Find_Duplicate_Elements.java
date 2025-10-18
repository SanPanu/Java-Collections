package arrayList;

import java.util.ArrayList;
import java.util.HashSet;

public class Find_Duplicate_Elements {

	public static void main(String[] args) 
	{
		ArrayList<String> names=new ArrayList<String>();
		
		names.add("Sangamesh");
		names.add("Soppimath");
		names.add("Sangamesh");
		names.add("satish");
		
		System.out.println("Before finding Duplicate : "+names);
		
		HashSet<String> set=new HashSet<>();
		
		for(String name:names)
		{
			if(!set.add(name))
			{
				System.out.println(name);
			}
		}
		
		

	}

}
