package Work_Order_Test;

public class StringSentenceRev3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub	
		String s="Krishna is great";
		
		//I want to reverse only one word
		
		String arr[]=s.split(" ");
		
		for(String x:arr)
			
		{
			
			if(x.equals("Krishna"))
			{
				String rev="";
				for(int i=x.length()-1;i>=0;i--)
				{			
					rev=rev+x.charAt(i);
				}
				System.out.print(rev+" ");
			}
			else
			{
				System.out.print(x+" ");
			}
		}
	}

}
