package JavaCoreProgramming;

public class SwapingTwoNumbers {

	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		System.out.println("Numbers Before Swapping:"+a+" "+b);
		
		//Using + & - Operator
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("Numbers After Swapping:"+a+" "+b);
}
}