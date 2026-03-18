package Work_Order_Test;

import java.util.LinkedHashMap;
import java.util.Map.Entry;

 class Studentss {
	
	
		
		private String name ="ajay";
		
		public String getName()
		{
			return name;
		}
		
		public void setname(String name)
		{
			this.name=name;

	}
		
		

}

 class InteQ
{
	
	public static void main(String[] args) {
		
		Studentss st=new Studentss();
		
		st.setname("Virat");
		
		System.out.println(st.getName());
		
	}
}
