package arrayList;

import java.util.ArrayList;

public class Search_an_Element {

	public static void main(String[] args) 
	{
		ArrayList<String> Colours=new ArrayList<>();
		
		Colours.add("Black");
		Colours.add("green");
		Colours.add("Pink");
		
		String search ="green";
		
		if(Colours.contains(search))
		{
			System.out.println("colour found : " + search);
		}
		else
			System.out.println("Colour not found");
		

	}

}
