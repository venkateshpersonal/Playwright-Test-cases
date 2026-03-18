package Work_Order_Test;

public class Pr1s {





	public static void main(String[] args) {

		String s="venkatesh is great";
		String rev="";

		String[]arr= s.split(" ");

		for(String x:arr)
		{
			String revin=" ";
			for(int i=x.length()-1;i>=0;i--)
			{
				revin=revin+x.charAt(i);


			}
			System.out.println(rev);

		}
	}}

