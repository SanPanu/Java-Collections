package arrayList;

import java.util.ArrayList;

public class Convert_ArrayList_to_Array {

	public static void main(String[] args) 
	{
		ArrayList<String> students=new ArrayList<>();
		students.add("San");
		students.add("man");
		students.add("pan");
		
		String arr[]=students.toArray(new String[0]);
		
		for(String s:students)
		{
			System.out.println(s);
		}

	}

}
