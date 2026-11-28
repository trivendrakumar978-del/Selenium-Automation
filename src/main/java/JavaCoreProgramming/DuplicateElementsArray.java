package JavaCoreProgramming;

public class DuplicateElementsArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
String arr[]= {"A","B","C","A","D","E"};
boolean flag=false;
for(int i=0;i<arr.length;i++) 
{
	for(int j=i+1;j<arr.length;j++)
	{
		if (arr[i]==arr[j])
		{
			System.out.println("Duplicate found : " +arr[i]);
			flag=true;
		}
	
	}
}
if(flag==false)
{
	System.out.println("Duplicate not found ");
}
	}

}
