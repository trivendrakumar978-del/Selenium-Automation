package learning;

import java.util.ArrayList;

public class Array_List {

    public static void main(String[] args) {
        ArrayList<Integer> num = new ArrayList<Integer>();
        num.add(1);
        num.add(2);
        num.add(3);
        num.add(4);
        num.add(5);
        System.out.println("Size of Array is: "+num.size());
        for (int i=0;i< num.size();i++) 
        {
        	if (i==2) {
        		//break;
        		continue;
        	}
        	
            System.out.println("Array List: "+num.get(i));
        }
    }
}