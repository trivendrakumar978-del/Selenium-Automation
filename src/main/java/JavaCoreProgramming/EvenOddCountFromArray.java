package JavaCoreProgramming;

public class EvenOddCountFromArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[]= {5,6,1,3,8,9,4,7,2};
/*
System.out.println("Even Numbers in Array");
for(int i=0;i<a.length;i++)
{
	if(a[i]%2==0)
		System.out.println(a[i]);
}
System.out.println("Odd Numbers in Array");
for(int i=0;i<a.length;i++)
{
	if (a[i]%2!=0)
		System.out.println(a[i]);
}
*/

//Using Anhance for loop
System.out.println("Even Numbers in Array");
for(int value:a)
{
	if(value%2==0)
		System.out.print(value+ ",");

}

System.out.println("\nOdd Numbers in Array");
for(int value:a)
{
	if(value%2!=0)
		System.out.print(value+ ",");


	}

	}
}
