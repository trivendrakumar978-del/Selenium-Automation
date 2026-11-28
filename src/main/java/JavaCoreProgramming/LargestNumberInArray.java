package JavaCoreProgramming;

public class LargestNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
		        int[] arr = {10, 45, 3, 99, 23};

		        int largest = arr[0];   // assume first element is largest

		        for (int i = 1; i < arr.length; i++)
		        {
		            if (arr[i] > largest) 
		            {
		            	largest=arr[i];
		               
		            }
		        }

		        System.out.println("Largest number is: " + largest);
		        
		    }
		}
	