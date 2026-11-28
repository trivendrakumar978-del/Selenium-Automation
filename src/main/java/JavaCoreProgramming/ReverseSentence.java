package JavaCoreProgramming;

public class ReverseSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s1="engineer automation kumar Trivendra";

String s2[]=s1.split(" ");

for(int i=s2.length-1;i>=0;i--)
{
	System.out.print(s2[i]+" ");
}
	}

}
