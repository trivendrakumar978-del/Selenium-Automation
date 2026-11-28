package JavaCoreProgramming;

import java.util.*;

public class hackerRank1 {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter first Number");
        int i = scan.nextInt();          // read integer
        double d = scan.nextDouble();    // read double
        scan.nextLine();                 // consume leftover newline
        String s = scan.nextLine();      // read full string line

        System.out.println("String: " + s);
        System.out.println("Double: " + d);
        System.out.println("Int: " + i);

        scan.close();
    }
}
