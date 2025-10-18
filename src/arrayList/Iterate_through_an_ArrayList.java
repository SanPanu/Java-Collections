package arrayList;

import java.util.ArrayList;

public class Iterate_through_an_ArrayList {

	public static void main(String[] args) 
	{
		ArrayList<Integer> number=new ArrayList<>();
		
		number.add(11);
		number.add(12);
		number.add(13);
		
		for(int n:number)
		{
			System.out.println(n);
		}
		

	}

}
