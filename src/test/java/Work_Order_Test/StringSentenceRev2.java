package Work_Order_Test;

public class StringSentenceRev2 {

	
	public static void main(String[] args) {
		
		String s="Krishna is great";	
		
		String arr[]=s.split(" ");
		
		for(String x:arr)	
		{
				String rev="";
			for(int i=x.length()-1;i>=0;i--)			
			{
				rev=rev+x.charAt(i);  //it is not s it is x
			}
			System.out.print(rev+" ");
		}
	}
}
