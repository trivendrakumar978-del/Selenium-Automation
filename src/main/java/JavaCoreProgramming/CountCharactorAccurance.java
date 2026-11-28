package JavaCoreProgramming;

public class CountCharactorAccurance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String s="Java Programming Java oops";
int s_length=s.length();

int afterReplace_length=s.replace("a","").length();

int count=s_length-afterReplace_length;
System.out.println(count);

	}

}
