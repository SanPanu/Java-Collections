package programms;

public class RevesreStringUsingStringBuilder {

	public static void main(String[] args) 
	{
		String original = "Hello World";
        
		String reverse = "";
        
        StringBuilder sb=new StringBuilder(original);
        
       sb.reverse();
     //  reverse=reverse+sb.toString();
       reverse+=sb.toString();
       
       System.out.println(reverse);
       
       
        
		


	}

}
