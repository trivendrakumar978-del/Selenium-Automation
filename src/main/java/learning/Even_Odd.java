package learning;

public class Even_Odd {

	public static void main(String[] args) {
		
int[]number= {33,12,4,5,6,7,8,9,10,11};
System.out.println(number.length);	
System.out.println("\nEven Numbers:");
for(int num:number)
{
	if(num% 2==0) {
		System.out.print(num +"," );
}
	}
	
	System.out.println("\nOdd Numbers:");
	for(int num:number)
	{
		if(num% 2!=0) {
			System.out.print(num +"," );
	}
		}
	}
}
