package JavaCoreProgramming;

import java.util.Scanner;

public class LargestofThreeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter First Number");
int a=sc.nextInt();

System.out.println("Enter second Number");
int b=sc.nextInt();


System.out.println("Enter third Number");
int c=sc.nextInt();

//logic 1:

if(a>b && a>c)
{
	System.out.println(a+ "\n is Largest Number");
}
else if(b>a && b>c)
{
	System.out.println(b+ "\n is Largest Number");
}
else
{
	System.out.println(c+ "\n is Largest Number");
}


//logic 2:
// using Ternary Operator

//int largest1=a>b?a:b;
//int largest2=largest1>c?largest1:c;

//System.out.println(largest2+ "\n is Largest Number");
	}

}
