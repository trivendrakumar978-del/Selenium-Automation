package JavaCoreProgramming;

import java.util.Arrays;

public class SecondHighestNumberBySorting {

	public static void main(String[] args) {
		int[] arr = {10,2,5,75,29,108,15,69,72,33,22,66,44,77,11,14,13, 98};

        Arrays.sort(arr);
        
       // System.out.println(Arrays.toString(arr));
        
        System.out.println(arr[arr.length-2]);
    }
}