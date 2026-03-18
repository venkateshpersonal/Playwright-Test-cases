package Work_Order_Test;

public class StringSentenceRev {public static void main(String[] args) {
	
	String s="krishna is great";
	
	String rev="";
	
	for(int i=s.length()-1;i>=0;i--)
		
	{
		
		rev=rev+s.charAt(i);
	}
	
	System.out.println(rev);
}

}
