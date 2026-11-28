package learning;
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        int arm = 0, a, d, no;

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter any number: ");
        no = scanner.nextInt();

        d = no;  // keep original number
        int digits = String.valueOf(no).length();  // count digits

        while (no > 0) {
            a = no % 10;
            no = no / 10;
            arm = arm + (int)Math.pow(a, digits); // power based on digits
        }

        if (arm == d) {
            System.out.println(d + " is an Armstrong number");
        } else {
            System.out.println(d + " is not an Armstrong number");
        }

        scanner.close();
    }
}
