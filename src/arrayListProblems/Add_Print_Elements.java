package arrayListProblems;

import java.util.ArrayList;
import java.util.Iterator;

public class Add_Print_Elements {

	public static void main(String[] args) 
	{
		ArrayList<Integer>list=new ArrayList<>();
		list.add(101);
		list.add(102);
		list.add(103);
		list.add(104);
		list.add(105);
		
		System.out.println("List of Numbers : "+list);
		
		for(int i=0;i<list.size();i++)
		{
			System.out.println(list.get(i));
		}
		
		System.out.println("Using ForEach Loop");
		for(int l:list)
		{
			System.out.println(l);
		}
		
		Iterator<Integer>itr=list.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		
		
	}

}
