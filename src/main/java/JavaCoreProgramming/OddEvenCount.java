package JavaCoreProgramming;

public class OddEvenCount {

    public static void main(String[] args) {

        int num = 562694111;
        int even_count = 0;
        int odd_count = 0;

        while (num != 0) {
            int rem = num % 10; // extract last digit

            if (rem % 2 == 0) {
                even_count++;
            } else {
                odd_count++;
            }

            num = num / 10; // remove last digit
        }

        System.out.println("Number of Even Digits: " + even_count);
        System.out.println("Number of Odd Digits: " + odd_count);
    }
}
