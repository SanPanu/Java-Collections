package arrayListProblems;

import java.util.ArrayList;
import java.util.Collections;

public class Sum_of_All_Elements {

	public static void main(String[] args) 
	{
		ArrayList<Integer>list=new ArrayList<>();
		list.add(10);
		list.add(23);
		list.add(43);
		list.add(25);
		
		int sum=0;
		for(int l:list)
		{
			sum=sum+l;
		}
		
		System.out.println(sum);
		
		
		//Find max and min value
		
		int maxval = Collections.max(list);
		int minval = Collections.min(list);
		
		System.out.println(maxval+"  "+minval);
		
		
		
	}

}
