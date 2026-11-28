package JavaCoreProgramming;

public class EvenAndOdd {

	public static void main(String[] args) {
	int[] arr= {2,3,4,5,6,7,8,9,12};


	for(int i=0;i<arr.length;i++)
		
	{
		int factor=0;
		for(int j=1;j<=arr[i];j++)
		{
			if(arr[i]%j==0)
			{
				factor++;
			}
		
		}
			
		
		if(factor==2)
		{
			System.out.println("Number is prime:"+arr[i]);
		}
	}
	}

	}


