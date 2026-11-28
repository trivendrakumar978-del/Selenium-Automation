package learning;

import org.testng.annotations.Test;

public class Calculation {
	static int sum(int a,int b)
		{
			//System.out.println("sum:" +" "+ (a+b));
			return(a+b);
		}

	 void printmesaage()
	{
		System.out.println("welcome");
	}
	public static void main(String[]arg) {
		Calculation cal=new Calculation();
		cal.printmesaage();
		int result=sum(5,5);
		System.out.println(result);
		
	}
}
