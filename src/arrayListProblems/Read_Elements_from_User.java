package arrayListProblems;

import java.util.ArrayList;
import java.util.Scanner;

public class Read_Elements_from_User {

	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		ArrayList<Integer>list=new ArrayList<>();
		System.out.println("Add Elements");
	    int n=sc.nextInt();
	    for(int i=0;i<n;i++)
	    {
	    	list.add(sc.nextInt());
	    }
	    
	    System.out.println(list);
		

	}

}
