package JavaCoreProgramming;

public class FibonacciNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int n = 5; // number of terms
	        int a = 0, b = 1, sum=0;

	        System.out.print(a + " " + b);

	        for (int i = 2; i < n; i++) 
	        {
	        	sum = a + b;
	            System.out.print(" " + sum);
	            a = b;
	            b = sum;
	        }
	    }
	
	}


