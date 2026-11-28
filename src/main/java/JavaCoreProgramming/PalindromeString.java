package JavaCoreProgramming;

import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter String");
String str=sc.next();
String Original=str;
String reverse=new StringBuffer(str).reverse().toString();
System.out.println(reverse);

if(Original.equalsIgnoreCase(reverse))
{
	System.out.println(Original+ "is Palindrome String");
}
else
{
	System.out.println(Original+ "is not Palindrome String");
}


	}

}
