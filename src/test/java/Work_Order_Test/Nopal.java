package Work_Order_Test;

public class Nopal {
	
	
	public static void main(String[] args) {
		
		
		int rem;
		int rev=0;
		int no=121;
		int original=no;
		
		
		
		while(no!=0)
		{
			
			rem=no%10;
			rev=rev*10+rem;
			no=no/10;
		}
		
		if(original==rev)
			
		{
			
			System.out.println("palindrome");
		}
		
		else {
			
			System.out.println("not a palindrome");
		}
	}

}
