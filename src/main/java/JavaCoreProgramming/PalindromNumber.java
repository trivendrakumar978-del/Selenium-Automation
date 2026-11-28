package JavaCoreProgramming;

import java.util.Scanner;

public class PalindromNumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       // System.out.println("Enter Number");
        
        int num = 12345;
        int original = num; // store original number
        int rev = 0;

        while (num != 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }

        System.out.println("Reverse Number:\n" + rev);

        if (original == rev) {
            System.out.println(original + " is a Palindrome number");
        } else {
            System.out.println(original + " is not a Palindrome number");
        }

        sc.close();
    }
}
