package arrayList;

import java.util.ArrayList;
import java.util.Collections;

public class Sort_an_ArrayList {

	public static void main(String[] args) 
	{
		ArrayList<String> names=new ArrayList<>();
		
		names.add("Sangames");
		names.add("Abhishek");
		names.add("Basu");
		names.add("Mayank");
		names.add("Kohli");
		names.add("Rohit");
		
		Collections.sort(names);
		
		System.out.println(names);
		
		

	}

}
