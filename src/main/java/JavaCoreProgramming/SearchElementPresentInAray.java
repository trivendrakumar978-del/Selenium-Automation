package JavaCoreProgramming;

public class SearchElementPresentInAray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[]= {10,20,30,50,60,40,5,1,4,3};

int searchElement=4;
boolean flag=false;
for(int i=0;i<a.length;i++)
{
	if(searchElement==a[i])
	{
		System.out.println("Element is found at index: "+i);
		flag=true;
		break;
	}
	
}
if(flag==false)
System.out.println("Element is not found");

	}

}
