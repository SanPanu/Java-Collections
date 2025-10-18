package arrayList;

import java.util.ArrayList;

public class Merge_Two_ArrayLists {

	public static void main(String[] args) 
	{
		ArrayList<String> list1 =new ArrayList<>();
		list1.add("Sangamesh");
		list1.add("soppimath");
		
		ArrayList<String> list2 =new ArrayList<>();
		list2.add("San");
		list2.add("man");
		
		list1.addAll(list2);
		
		System.out.println(list1);
		
	

	}

}
