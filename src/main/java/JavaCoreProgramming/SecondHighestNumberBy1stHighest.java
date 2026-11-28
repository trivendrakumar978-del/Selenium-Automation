package JavaCoreProgramming;

public class SecondHighestNumberBy1stHighest {
    public static void main(String[] args) {
        int[] arr = {10, 25, 12, 45,98,76,32,111, 37};

        int max1 = Integer.MIN_VALUE;   // highest
        int max2 = Integer.MIN_VALUE;   // second highest

        for (int num : arr) {
            if (num > max1) {
                max2 = max1;   // update 2nd highest
                max1 = num;    // update highest
            } else if (num > max2 && num != max1) {
                max2 = num;
            }
        }

        System.out.println("Highest : " + max1);
        System.out.println("Second Highest : " + max2);
    }
}
