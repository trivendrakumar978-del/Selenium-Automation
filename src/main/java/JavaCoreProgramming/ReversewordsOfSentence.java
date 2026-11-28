package JavaCoreProgramming;

public class ReversewordsOfSentence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="Trivendra kumar automation engineer";

String arr[]=str.split(" ");

for(int i=0;i<arr.length;i++)
{
	String word=arr[i];
	StringBuilder sb=new StringBuilder(word);
	sb.reverse();
	System.out.print(sb.toString()+" ");
	
}
	}

}
