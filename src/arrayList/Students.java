package arrayList;

import java.util.ArrayList;

//Store_and_Display_Objects_in_ArrayList

public class Students 
{
	int id;
	String name;
	
	Students(int id,String name)
	{
		this.id=id;
		this.name=name;

		
	}
	
	

	public static void main(String[] args) 
	{
		ArrayList<Students>students=new ArrayList<>();
		
		students.add(new Students(101,"Sangamesh"));
		students.add(new Students(102,"Poornima"));
		students.add(new Students(103,"Satish"));
		
		
		for(Students s:students)
		{
			System.out.println(s.id +" - "+s.name);
		}
		
	}

}
