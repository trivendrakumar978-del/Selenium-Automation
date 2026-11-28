package learning;

public class Reverse_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String str="ABCD EFGH";
StringBuffer sb =new StringBuffer(str);
String reverse=sb.reverse().toString();
System.out.println(reverse);
	}

}
