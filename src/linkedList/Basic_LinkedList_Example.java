package linkedList;

import java.util.Iterator;
import java.util.LinkedList;

public class Basic_LinkedList_Example {

	public static void main(String[] args) 
	{
		LinkedList<String>list=new LinkedList<>();
		list.add("Apple");
		list.add("Mango");
		list.add("Banana");
		
		System.out.println("List of Fruits : "+list);
		
		for(String l:list)
		{
			System.out.println(l);
			
		}
		
		//--------Add Elements at First and Last------------------------------
		
		list.addFirst("Butter Fruit");
		list.addLast("Watermelon");
		
		System.out.println("After Adding Elements at First and Last : "+list);
		
		//-------Remove Elements from LinkedList-------------------------------
		
		list.remove(1);
		list.removeFirst();
		list.removeLast();
		
		System.out.println("After Removing 1st index : "+list);
		
		//------Iterate LinkedList Elements using Iterator-------------------------------------
		
		Iterator<String>itr=list.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		//-------Check if an Element Exists----------------------------------------------------
		
		String furit = "Mango";
		if(list.contains(furit))
			System.out.println("fruit present : "+furit);
		
		else System.out.println("Not present");
		
		
		//-------Convert LinkedList to Array----------------------------------------------------
		
		LinkedList<String>list2=new LinkedList<>();
		list2.add("Apple");
		list2.add("Mango");
		list2.add("Banana");
		
		
		String[] arr = list2.toArray(new String[0]);
		
		for(String a:arr)
		{
			System.out.println(a);
		}
		
		
		
		

	}

}
