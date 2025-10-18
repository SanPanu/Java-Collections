package programms;

import java.util.Scanner;

public class ReverseStringPassingByUser {

	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter your String  :  ");
		
		String original = scan.nextLine();
		
        String reversed = "";
        
        for(int i=original.length()-1;i>=0;i--)
        {
        	reversed+=original.charAt(i);
        }
		System.out.println(reversed);

	}

}
