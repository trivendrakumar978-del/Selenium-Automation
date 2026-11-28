package learning;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

public class Arrays_using_Loops {

	 public static void main(String[] args) {
	
			char[]ch= {'a','c','b','t','h','r'};	
			//String newStr = original.replace(char oldChar, char newChar
			String s=new String(ch).replace("b","z");
//			for(int i=0;i<ch.length;i++)
		//	s="";
			System.out.println(s.isEmpty());	
			System.out.println("index of h");
			System.out.println(s.indexOf("h"));
			for(int i=0;i<s.length();i++)
			{
//				System.out.println("ch["+i+"]="+ch[i]);
			
		System.out.println("s["+i+"]="+s.charAt(i));
		
			}
			System.out.println("---------------------end of lowercase character ----------------------");
		//convert to upper case
			System.out.println("uppercase character");
		for(int i=0;i<s.length();i++)
		{
		String abc=String.valueOf(s.charAt(i));
		
		System.out.println("s["+i+"]="+abc.toUpperCase());
			}
		System.out.println("---------------------end of uppercase character ----------------------");
		
	 //new//
		
		 int[][]a= {{10,20},{30,40},{50,60},{70,80},{90,100} };
		     
		        System.out.println(a.length);//length of row
		        System.out.println(a[0].length);//length of column
		        for(int i=0;i<a.length;i++)//loop for rows
		        {
		        	for(int j=0;j<a[0].length;j++)//loop for column
		        	{
		        
		        
		           System.out.println("a[" + i + "][" + j + "] = " + a[i][j]);
		        }
		    }
	 }
}