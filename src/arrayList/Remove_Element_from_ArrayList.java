package arrayList;

import java.util.ArrayList;

public class Remove_Element_from_ArrayList {

	public static void main(String[] args) 
	{
		ArrayList<String> cities=new ArrayList<>();
		
		cities.add("Benagluru");
		cities.add("Bagalkot");
		cities.add("mysore");
		
		cities.remove("mysore");
		cities.remove(0);
		
		System.out.println(cities);

	}

}
