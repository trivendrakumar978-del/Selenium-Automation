package JavaCoreProgramming;

import java.util.Arrays;

public class CheckArrayEquals {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a1[]= {1,3,5,4,9,7}, a2[]= {1,3,4,9,7};

//boolean status=Arrays.equals(a1, a2);
//if(status==true)
	//or
	if(Arrays.equals(a1, a2))
{
	System.out.println("Arrays Are Equals");
}
else
{
	System.out.println("Arrays Are not Equals");
}

	}

}
