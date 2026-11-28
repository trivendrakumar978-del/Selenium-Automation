package JavaCoreProgramming;

import java.util.Scanner;

public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter a Number");
int num=sc.nextInt();
int factor=0;

if (num>1)
{
	for(int i=1;i<=num;i++)
	{
		if(num%i==0)
			factor++;
	}
	if(factor==2)
	{
		System.out.println(num+ "\nNumber is Prime ");
		
	}
	else
	{
		System.out.println(num+ "\nNumber is not Prime ");
	}
}
else
{
	System.out.println(num+ "\nNumber is not Prime");
}



	}

}
