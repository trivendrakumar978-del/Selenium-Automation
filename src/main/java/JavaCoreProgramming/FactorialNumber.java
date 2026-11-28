package JavaCoreProgramming;

public class FactorialNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=10;
int factorial=1;
for(int i=1;i<=num;i++)
{
	factorial=factorial*i;
	System.out.print(i+"*");
}
System.out.println("\nFactorial of Number is " + factorial);
	}

}
