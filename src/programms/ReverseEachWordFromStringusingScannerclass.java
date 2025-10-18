package programms;

import java.util.Scanner;

public class ReverseEachWordFromStringusingScannerclass {

	public static void main(String[] args) 
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your String");
		String orginalString = scan.nextLine();
		String[] words = orginalString.split(" ");
		
		String reversedString="";
		
		for(String word:words)
		{
			String reversed="";
		
		for(int i=word.length()-1;i>=0;i--)
		{
			
			reversed+=word.charAt(i);
			
		}
		
		reversedString=reversedString+reversed+" ";
		
		
		}
		System.out.println(reversedString);
		

	}

}
