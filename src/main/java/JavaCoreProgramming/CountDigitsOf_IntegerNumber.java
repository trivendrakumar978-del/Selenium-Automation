package JavaCoreProgramming;

public class CountDigitsOf_IntegerNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=123456789;


/*
//FIRST I HAVE TO CHANGE INTEGER INTO STRING

int count=String.valueOf(num).length();
System.out.println(count);
*/


                                                          // OR
//Best Practice 

int digits = 0;

while (num != 0) 
{
    num = num / 10;
    digits++;
}
System.out.println(digits);
	}

}
