package programms;

public class ReverseEachWordFromString {

	public static void main(String[] args) {
		
		String Original="Sangamesh please Read";
		String[] words = Original.split(" ");
		String reversedString="";
		
		for(String w:words)
		{
			String reversed="";
			
			for(int i=w.length()-1;i>=0;i--)
			{
				reversed+=w.charAt(i);
			}
			
			reversedString=reversedString+reversed+" ";
			
			
		}
		System.out.println(reversedString);
		

	}

}
